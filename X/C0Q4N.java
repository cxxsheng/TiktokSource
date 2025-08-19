package X;

import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.jsbridge.method.DynamicRegisterMessageMethod$registerMessage$1;
import com.bytedance.android.livesdk.message.linker.MessageTypeKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q4N, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q4N extends BaseStatefulMethod<C0Q4P, Unit> implements C0Q46 {
    public static final HashMap<String, Integer> c = new HashMap<>();
    public final DataCenter a;
    public DynamicRegisterMessageMethod$registerMessage$1 b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        ALogger.i("DynamicRegisterMessageMethod", "onTerminate");
        onClean();
    }

    @Override // X.C0Q46
    public final void onClean() {
        IMessageManager iMessageManager;
        DataCenter dataCenter = this.a;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this.b);
        }
        c.clear();
        C0Q45.LIZ(getCallContext());
        C0Q4L.LIZIZ(getCallContext());
    }

    public C0Q4N(DataCenter mDataCenter) {
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.a = mDataCenter;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [com.bytedance.android.live.liveinteract.jsbridge.method.DynamicRegisterMessageMethod$registerMessage$1] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C0Q4P c0q4p, final CallContext context) {
        C0Q4P params = c0q4p;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        DataCenter dataCenter = this.a;
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        List<String> listLIZ = params.LIZ();
        if (listLIZ != null) {
            for (String str : listLIZ) {
                HashMap<String, Integer> map = c;
                if (!map.containsKey(str)) {
                    map.put(str, 1);
                    MessageType[] messageTypeArrValues = MessageType.values();
                    int length = messageTypeArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            MessageType messageType = messageTypeArrValues[i];
                            if (MessageTypeKt.LIZ(messageType, str)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("registerMessage, messageType: ");
                                sb.append(messageType.getKey());
                                ALogger.i("DynamicRegisterMessageMethod", StringBuilderCache.release(sb));
                                if (this.b == null) {
                                    this.b = new OnMessageListener() { // from class: com.bytedance.android.live.liveinteract.jsbridge.method.DynamicRegisterMessageMethod$registerMessage$1
                                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                                        public final void onMessage(IMessage iMessage) {
                                            Observable.just(iMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(iMessage, context, 36), 85));
                                        }
                                    };
                                }
                                if (iMessageManager != null) {
                                    iMessageManager.addMessageListener(messageType.getIntType(), this.b);
                                }
                                C0Q4L.LIZJ(context, Integer.valueOf(messageType.getIntType()), this.b);
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
        }
        C0Q45.LIZIZ(context, this);
        finishWithSuccess();
    }
}
