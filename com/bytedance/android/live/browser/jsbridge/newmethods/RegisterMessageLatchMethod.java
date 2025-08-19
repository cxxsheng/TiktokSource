package com.bytedance.android.live.browser.jsbridge.newmethods;

import X.AbstractC672000QHj;
import X.C0Q45;
import X.C0Q46;
import X.C0Q4L;
import X.C1480100oVh;
import X.C1480110oVi;
import X.C672010QHk;
import X.InterfaceC672020QHl;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder;
import com.bytedance.android.live.browser.jsbridge.base.RegisterMessageLatchResultModel$Code;
import com.bytedance.android.live.browser.webview.config.LiveHybridSettingKeys;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.message.model.LynxDynamicMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.ExternalMessageInject;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS97S1200000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public final class RegisterMessageLatchMethod extends AbstractC672000QHj<C672010QHk, Object> implements C0Q46 {
    public final MessageHub a;
    public final IMessageManager b;
    public final List<OnMessageListener> c;
    public final HashMap<OnMessageListener, Object> d;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        onClean();
    }

    @Override // X.C0Q46
    public final void onClean() {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            OnMessageListener onMessageListener = (OnMessageListener) it.next();
            IMessageManager iMessageManager = this.b;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(onMessageListener);
            }
        }
        Iterator it2 = ((ArrayList) this.c).iterator();
        while (it2.hasNext()) {
            OnMessageListener onMessageListener2 = (OnMessageListener) it2.next();
            Object obj = this.d.get(onMessageListener2);
            if (obj instanceof Integer) {
                MessageHub messageHub = this.a;
                if (messageHub != null) {
                    messageHub.removeMessageListener(((Number) obj).intValue(), onMessageListener2);
                }
            } else {
                MessageHub messageHub2 = this.a;
                if (messageHub2 != null) {
                    messageHub2.removeMessageListener(String.valueOf(obj), onMessageListener2);
                }
            }
        }
        this.d.clear();
        C0Q45.LIZ(getCallContext());
        C0Q4L.LIZIZ(getCallContext());
    }

    public RegisterMessageLatchMethod(DataCenter dataCenter, MessageHub messageHub) {
        this.a = messageHub;
        this.b = dataCenter != null ? (IMessageManager) dataCenter.get("data_message_manager", (String) null) : null;
        this.c = new ArrayList();
        this.d = new HashMap<>();
    }

    public final void LJIIIIZZ(RegisterMessageLatchResultModel$Code code, String msg) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        finishWithRawResult(UtilityKotlinExtentionsKt.LJIILL(TuplesKt.to("code", code), TuplesKt.to("msg", msg)));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String strRelease;
        boolean zEndsWith$default;
        C672010QHk params = (C672010QHk) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = params.LIZJ();
        if (strLIZJ == null) {
            LJIIIIZZ(RegisterMessageLatchResultModel$Code.Failed, "message name not provided");
            return;
        }
        String strLIZ = params.LIZ();
        if (strLIZ == null) {
            LJIIIIZZ(RegisterMessageLatchResultModel$Code.Failed, "definition not provided");
            return;
        }
        for (MessageType messageType : MessageType.values()) {
            String wsMethod = messageType.getWsMethod();
            Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
            String strRemovePrefix = StringsKt__StringsKt.removePrefix(StringsKt__StringsKt.removePrefix(wsMethod, (CharSequence) "WebcastContentOpen"), (CharSequence) "Webcast");
            if (LiveHybridSettingKeys.LIVE_LYNX_DYNAMIC_MESSAGE_NEW_JUDGE.getValue().booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('.');
                sb.append(strRemovePrefix);
                zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(strLIZJ, StringBuilderCache.release(sb), false, 2, null);
            } else {
                zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(strLIZJ, strRemovePrefix, false, 2, null);
            }
            if (zEndsWith$default) {
                LJIIIZ(strLIZJ, strLIZ, context, strRemovePrefix, Integer.valueOf(messageType.getIntType()));
                return;
            }
        }
        if (LiveHybridSettingKeys.LIVE_LYNX_DYNAMIC_MESSAGE.getValue().booleanValue()) {
            String strLIZIZ = params.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() > 0) {
                strRelease = params.LIZIZ();
                if (strRelease == null) {
                    strRelease = "";
                }
            } else {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZJ, new char[]{'.'}, false, 0, 6, (Object) null);
                if (!listSplit$default.isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Webcast");
                    sb2.append((String) listSplit$default.get(listSplit$default.size() - 1));
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    LJIIIIZZ(RegisterMessageLatchResultModel$Code.Failed, "message method not found");
                    return;
                }
            }
            ExternalMessageInject externalMessageInjectLIZIZ = ExternalMessageInject.LIZIZ();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C1480100oVh(strRelease, LynxDynamicMessage.class));
            externalMessageInjectLIZIZ.LIZJ(arrayList);
            LJIIIZ(strLIZJ, strLIZ, context, strRelease, null);
        } else {
            LJIIIIZZ(RegisterMessageLatchResultModel$Code.Failed, "message not found in client");
        }
        C0Q45.LIZIZ(context, this);
        finishWithSuccess();
    }

    public final void LJIIIZ(final String messageName, String definition, final CallContext context, String messageMethod, Integer num) {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(messageName, "messageName");
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        InterfaceC672020QHl interfaceC672020QHl = (InterfaceC672020QHl) AnnieEnv.LIZIZ(InterfaceC672020QHl.class);
        JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), definition);
        if ((jsonElement instanceof JsonObject) && (jsonObject = (JsonObject) jsonElement) != null) {
            final IExternalProtobufDecoder iExternalProtobufDecoderLJJJJLI = interfaceC672020QHl.LJJJJLI(jsonObject);
            if (iExternalProtobufDecoderLJJJJLI == null) {
                LJIIIIZZ(RegisterMessageLatchResultModel$Code.Failed, "failed to obtain decoder");
                return;
            }
            if (!iExternalProtobufDecoderLJJJJLI.LIZ(messageName, null)) {
                RegisterMessageLatchResultModel$Code registerMessageLatchResultModel$Code = RegisterMessageLatchResultModel$Code.Failed;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cannot decode ");
                sb.append(messageName);
                sb.append(" with specified definition");
                LJIIIIZZ(registerMessageLatchResultModel$Code, StringBuilderCache.release(sb));
                return;
            }
            C1480110oVi.LIZLLL(messageMethod);
            OnMessageListener onMessageListener = new OnMessageListener() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.RegisterMessageLatchMethod$register$listener$1
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    Observable.just(iMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS97S1200000_15(iExternalProtobufDecoderLJJJJLI, messageName, context, 1), 49));
                }
            };
            ((ArrayList) this.c).add(onMessageListener);
            IMessageManager iMessageManager = this.b;
            if (iMessageManager != null) {
                if (num != null) {
                    iMessageManager.addMessageListener(num.intValue(), onMessageListener);
                    C0Q4L.LIZJ(context, num, onMessageListener);
                } else {
                    iMessageManager.addMessageListener(messageMethod, onMessageListener);
                    C0Q4L.LIZJ(context, messageMethod, onMessageListener);
                }
            } else if (num != null) {
                MessageHub messageHub = this.a;
                if (messageHub != null) {
                    messageHub.addMessageListener(num.intValue(), onMessageListener);
                }
                this.d.put(onMessageListener, num);
                C0Q4L.LIZJ(context, num, onMessageListener);
            } else {
                MessageHub messageHub2 = this.a;
                if (messageHub2 != null) {
                    messageHub2.addMessageListener(messageMethod, onMessageListener);
                }
                this.d.put(onMessageListener, messageMethod);
                C0Q4L.LIZJ(context, messageMethod, onMessageListener);
            }
            finishWithSuccess();
            return;
        }
        LJIIIIZZ(RegisterMessageLatchResultModel$Code.Failed, "definition not a json-string");
    }
}
