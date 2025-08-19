package com.bytedance.android.live.browser.jsbridge.newmethods;

import X.C0Q45;
import X.C0Q46;
import X.C0Q4L;
import X.C0QCY;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RegisterMessageMethod extends BaseStatefulMethod<C0QCY, Unit> implements C0Q46 {
    public final DataCenter a;
    public final MessageHub b;
    public OnMessageListener c;
    public final ArrayList<Integer> d = new ArrayList<>();
    public final ArrayList<String> e = new ArrayList<>();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        onClean();
    }

    @Override // X.C0Q46
    public final void onClean() {
        MessageHub messageHub;
        MessageHub messageHub2;
        IMessageManager iMessageManager;
        DataCenter dataCenter = this.a;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this.c);
        }
        Iterator<Integer> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Integer next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            int iIntValue = next.intValue();
            OnMessageListener onMessageListener = this.c;
            if (onMessageListener != null && (messageHub2 = this.b) != null) {
                messageHub2.removeMessageListener(iIntValue, onMessageListener);
            }
        }
        Iterator<String> it2 = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            String next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            String str = next2;
            OnMessageListener onMessageListener2 = this.c;
            if (onMessageListener2 != null && (messageHub = this.b) != null) {
                messageHub.removeMessageListener(str, onMessageListener2);
            }
        }
        C0Q45.LIZ(getCallContext());
        C0Q4L.LIZIZ(getCallContext());
    }

    public RegisterMessageMethod(DataCenter dataCenter, MessageHub messageHub) {
        this.a = dataCenter;
        this.b = messageHub;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C0QCY c0qcy, final CallContext context) {
        List<String> listLIZ;
        C0QCY params = c0qcy;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
            List<String> listLIZ2 = params.LIZ();
            if (listLIZ2 != null) {
                for (String str : listLIZ2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Webcast");
                    sb.append(str);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("WebcastOpen");
                    sb2.append(str);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("WebcastContentOpen");
                    sb3.append(str);
                    String strRelease3 = StringBuilderCache.release(sb3);
                    for (MessageType messageType : MessageType.values()) {
                        String wsMethod = messageType.getWsMethod();
                        Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
                        if (Intrinsics.areEqual(wsMethod, str) || Intrinsics.areEqual(wsMethod, strRelease) || Intrinsics.areEqual(wsMethod, strRelease2) || Intrinsics.areEqual(wsMethod, strRelease3)) {
                            if (this.c == null) {
                                this.c = new OnMessageListener() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.RegisterMessageMethod$registerMessage$1
                                    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                                    public final void onMessage(IMessage iMessage) {
                                        Observable.just(iMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(iMessage, context, 15), 50));
                                    }
                                };
                            }
                            if (iMessageManager != null) {
                                iMessageManager.addMessageListener(messageType.getIntType(), this.c);
                            }
                            C0Q4L.LIZJ(context, Integer.valueOf(messageType.getIntType()), this.c);
                        }
                    }
                    if (this.c == null) {
                        this.c = new OnMessageListener() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.RegisterMessageMethod$registerMessage$4
                            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                            public final void onMessage(IMessage iMessage) {
                                Observable.just(iMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(iMessage, context, 17), 50));
                            }
                        };
                    }
                    if (iMessageManager != null) {
                        iMessageManager.addMessageListener(strRelease, this.c);
                    }
                    C0Q4L.LIZJ(context, strRelease, this.c);
                }
            }
        } else if (this.b != null && (listLIZ = params.LIZ()) != null) {
            for (String str2 : listLIZ) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Webcast");
                sb4.append(str2);
                String strRelease4 = StringBuilderCache.release(sb4);
                MessageType[] messageTypeArrValues = MessageType.values();
                int length = messageTypeArrValues.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        MessageType messageType2 = messageTypeArrValues[i];
                        if (Intrinsics.areEqual(messageType2.getWsMethod(), strRelease4)) {
                            LJIIIIZZ(this.b, messageType2, context);
                            break;
                        } else {
                            if (Intrinsics.areEqual(messageType2.getWsMethod(), str2)) {
                                LJIIIIZZ(this.b, messageType2, context);
                                break;
                            }
                            i++;
                        }
                    } else {
                        MessageHub messageHub = this.b;
                        if (this.c == null) {
                            this.c = new OnMessageListener() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.RegisterMessageMethod$registerMessage$5
                                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                                public final void onMessage(IMessage iMessage) {
                                    Observable.just(iMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(iMessage, context, 18), 50));
                                }
                            };
                        }
                        OnMessageListener onMessageListener = this.c;
                        if (onMessageListener != null) {
                            this.e.add(strRelease4);
                            if (messageHub != null) {
                                messageHub.addMessageListener(strRelease4, onMessageListener);
                            }
                        }
                        C0Q4L.LIZJ(context, strRelease4, this.c);
                    }
                }
            }
        }
        C0Q45.LIZIZ(context, this);
        finishWithSuccess();
    }

    public final void LJIIIIZZ(MessageHub messageHub, MessageType messageType, final CallContext callContext) {
        if (this.c == null) {
            this.c = new OnMessageListener() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.RegisterMessageMethod$registerMessage$2
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    Observable.just(iMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(iMessage, callContext, 16), 50));
                }
            };
        }
        OnMessageListener onMessageListener = this.c;
        if (onMessageListener != null) {
            this.d.add(Integer.valueOf(messageType.getIntType()));
            if (messageHub != null) {
                messageHub.addMessageListener(messageType.getIntType(), onMessageListener);
            }
        }
        C0Q4L.LIZJ(callContext, Integer.valueOf(messageType.getIntType()), this.c);
    }
}
