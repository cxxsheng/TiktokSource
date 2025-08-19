package Y;

import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* loaded from: classes51.dex */
public class AConsumerS2S0100100_5 implements Consumer {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS2S0100100_5 aConsumerS2S0100100_5, Object obj) {
        long j = aConsumerS2S0100100_5.j1;
        Handler handler = (Handler) aConsumerS2S0100100_5.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[preEnterRoom] getEnterInfo success: ");
        sb.append(System.currentTimeMillis() - j);
        ALogger.d("EnterRoomInfo", StringBuilderCache.release(sb));
        EnterRoomInfoResult enterRoomInfoResult = (EnterRoomInfoResult) ((ExtraResponse) obj).LIZJ;
        enterRoomInfoResult.convertLinkPlayerInfo();
        Message messageObtainMessage = handler.obtainMessage(39);
        messageObtainMessage.obj = enterRoomInfoResult;
        handler.sendMessage(messageObtainMessage);
    }

    public static final void accept$1(AConsumerS2S0100100_5 aConsumerS2S0100100_5, Object obj) {
        long j = aConsumerS2S0100100_5.j1;
        Function1 function1 = (Function1) aConsumerS2S0100100_5.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[preEnterRoom] getEnterInfo with callback success: ");
        sb.append(System.currentTimeMillis() - j);
        ALogger.d("EnterRoomInfo", StringBuilderCache.release(sb));
        DATA data = ((ExtraResponse) obj).LIZJ;
        if (function1 != null) {
            function1.invoke(data);
        }
    }

    public AConsumerS2S0100100_5(long j, Object obj, int i) {
        this.$t = i;
        this.j1 = j;
        this.l0 = obj;
    }
}
