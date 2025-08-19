package Y;

import X.C04YG;
import X.InterfaceC1702406ep;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.fastgjson.FastJSONObject;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public class AOSubscribeS14S0001000_2 implements ObservableOnSubscribe {
    public final int $t;
    public int i0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Integer> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS14S0001000_2(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }

    public static final void subscribe$0(AOSubscribeS14S0001000_2 aOSubscribeS14S0001000_2, ObservableEmitter subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        subscriber.onNext(Integer.valueOf(aOSubscribeS14S0001000_2.i0));
    }

    public static final void subscribe$1(AOSubscribeS14S0001000_2 aOSubscribeS14S0001000_2, final ObservableEmitter emitter) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            final int i = aOSubscribeS14S0001000_2.i0;
            value.addMessageListener(i, new OnMessageListener() { // from class: X.04mG
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) throws JSONException {
                    JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonHelper.get(), iMessage);
                    jSONObjectAnyToJSONObject.put("intType", i);
                    emitter.onNext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAnyToJSONObject));
                }
            });
        }
    }
}
