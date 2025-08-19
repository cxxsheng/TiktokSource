package X;

import Y.AConsumerS102S0100000_15;
import com.bytedance.android.livesdk.message.linker.MessageTypeKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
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

/* renamed from: X.0Q4O, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q4O extends BaseStatefulMethod<C0Q4Q, Unit> implements C0Q46 {
    public final DataCenter a;
    public final MessageHub b;
    public OnMessageListener c;
    public final ArrayList<Integer> d = new ArrayList<>();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        onClean();
    }

    @Override // X.C0Q46
    public final void onClean() {
        MessageHub messageHub;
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
            if (onMessageListener != null && (messageHub = this.b) != null) {
                messageHub.removeMessageListener(iIntValue, onMessageListener);
            }
        }
        C0Q45.LIZ(getCallContext());
        C0Q4L.LIZIZ(getCallContext());
    }

    public C0Q4O(DataCenter dataCenter, MessageHub messageHub) {
        this.a = dataCenter;
        this.b = messageHub;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C0Q4Q c0q4q, final CallContext context) {
        List<String> listLIZ;
        C0Q4Q params = c0q4q;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        DataCenter dataCenter = this.a;
        if (dataCenter != null && dataCenter.get("data_message_manager", (String) null) != null) {
            IMessageManager iMessageManager = (IMessageManager) this.a.get("data_message_manager", (String) null);
            List<String> listLIZ2 = params.LIZ();
            if (listLIZ2 != null) {
                for (String str : listLIZ2) {
                    MessageType[] messageTypeArrValues = MessageType.values();
                    int length = messageTypeArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            MessageType messageType = messageTypeArrValues[i];
                            if (MessageTypeKt.LIZ(messageType, str)) {
                                if (this.c == null) {
                                    this.c = new OnMessageListener() { // from class: com.bytedance.android.live.liveinteract.jsbridge.method.LinkRegisterMessageMethod$registerMessage$1
                                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                                        public final void onMessage(IMessage iMessage) {
                                            Observable.just(iMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(iMessage, context, 37), 88));
                                        }
                                    };
                                }
                                if (iMessageManager != null) {
                                    iMessageManager.addMessageListener(messageType.getIntType(), this.c);
                                }
                                C0Q4L.LIZJ(context, Integer.valueOf(messageType.getIntType()), this.c);
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
        } else if (this.b != null && (listLIZ = params.LIZ()) != null) {
            for (String str2 : listLIZ) {
                MessageType[] messageTypeArrValues2 = MessageType.values();
                int length2 = messageTypeArrValues2.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length2) {
                        MessageType messageType2 = messageTypeArrValues2[i2];
                        if (MessageTypeKt.LIZ(messageType2, str2)) {
                            MessageHub messageHub = this.b;
                            if (this.c == null) {
                                this.c = new OnMessageListener() { // from class: com.bytedance.android.live.liveinteract.jsbridge.method.LinkRegisterMessageMethod$registerMessage$2
                                    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                                    public final void onMessage(IMessage iMessage) {
                                        Observable.just(iMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(iMessage, context, 38), 88));
                                    }
                                };
                            }
                            OnMessageListener onMessageListener = this.c;
                            if (onMessageListener != null) {
                                this.d.add(Integer.valueOf(messageType2.getIntType()));
                                if (messageHub != null) {
                                    messageHub.addMessageListener(messageType2.getIntType(), onMessageListener);
                                }
                            }
                            C0Q4L.LIZJ(context, Integer.valueOf(messageType2.getIntType()), this.c);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        C0Q45.LIZIZ(context, this);
        finishWithSuccess();
    }
}
