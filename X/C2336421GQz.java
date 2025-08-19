package X;

import X.C2336421GQz;
import Y.AConsumerS138S0100000_51;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.answer.LiveRegisterMessageMethod$registerMessage$2;
import com.bytedance.android.live.browser.jsbridge.answer.LiveRegisterMessageMethod$registerStreamMessage$1;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS131S1200000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS74S1300000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1GQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2336421GQz extends C14WU implements StatefulMethod {
    public long e;
    public LiveRegisterMessageMethod$registerMessage$2 f;
    public LiveRegisterMessageMethod$registerStreamMessage$1 g;
    public final String d = "LiveRegisterMessageMethod";
    public final Set<String> h = new LinkedHashSet();

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        ALogger.i(this.d, "LiveRegisterMessageMethod release");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, this.e, 1);
        if (roomContextLIZLLL != null) {
            for (String str : this.h) {
                MessageStreamManager value = roomContextLIZLLL.Sm1().getValue();
                if (value != null) {
                    value.removeMessageListener(str, this.g);
                }
            }
            this.h.clear();
            IMessageManager value2 = roomContextLIZLLL.LJIIL().getValue();
            if (value2 != null) {
                value2.removeMessageListener(this.f);
            }
        }
    }

    public static void LIZ(IMessage iMessage, String str, IBDXBridgeContext iBDXBridgeContext) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sync_data", GsonProtectorUtils.toJson(GsonHelper.get(), iMessage));
        linkedHashMap.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str);
        iBDXBridgeContext.sendEvent("H5_wrds", linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.bytedance.android.live.browser.jsbridge.answer.LiveRegisterMessageMethod$registerStreamMessage$1] */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, java.lang.String] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C14WV params = (C14WV) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, Long.parseLong(params.getRoomId()), 1);
        if (roomContextLIZLLL != null) {
            this.e = Long.parseLong(params.getRoomId());
            List<String> normalMessageMethod = params.getNormalMessageMethod();
            if (normalMessageMethod != null) {
                Iterator<T> it = normalMessageMethod.iterator();
                while (it.hasNext()) {
                    roomContextLIZLLL.LJIIL().LIZ(new ALambdaS131S1200000_51((String) it.next(), this, bridgeContext, 0));
                }
            }
            List<String> streamMessageMethod = params.getStreamMessageMethod();
            if (streamMessageMethod != null) {
                Iterator<T> it2 = streamMessageMethod.iterator();
                while (it2.hasNext()) {
                    ?? r11 = (String) it2.next();
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = r11;
                    if (!StringsKt__StringsJVMKt.startsWith$default(r11, "Webcast", false, 2, null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Webcast");
                        sb.append((String) r11);
                        objectRef.element = StringBuilderCache.release(sb);
                    }
                    if (this.g == null) {
                        this.g = new IStreamMessageListener() { // from class: com.bytedance.android.live.browser.jsbridge.answer.LiveRegisterMessageMethod$registerStreamMessage$1
                            @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageListener
                            public final void onConsumeMessage(IStreamMessage iStreamMessage) {
                                if (iStreamMessage != null) {
                                    C2336421GQz c2336421GQz = this.a;
                                    Ref.ObjectRef<String> objectRef2 = objectRef;
                                    IBDXBridgeContext iBDXBridgeContext = bridgeContext;
                                    String str = c2336421GQz.d;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("receive stream Message! key: ");
                                    sb2.append(objectRef2.element);
                                    sb2.append(", msgId: ");
                                    sb2.append(iStreamMessage.getMessageId());
                                    sb2.append(", Listener: ");
                                    sb2.append(hashCode());
                                    sb2.append('}');
                                    ALogger.i(str, StringBuilderCache.release(sb2));
                                    Observable.just(iStreamMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS523S0200000_51(c2336421GQz, iBDXBridgeContext, 1), 3));
                                }
                            }
                        };
                    }
                    roomContextLIZLLL.LJIIL().LIZ(new ALambdaS74S1300000_51(objectRef, (Ref.ObjectRef<String>) this, (C2336421GQz) r11, (String) bridgeContext, (IBDXBridgeContext) 0));
                    roomContextLIZLLL.Sm1().LIZ(new ALambdaS523S0200000_51(this, (C2336421GQz) objectRef, (Ref.ObjectRef<String>) 2));
                }
            }
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C14WW.class), null, 2, null);
        }
    }
}
