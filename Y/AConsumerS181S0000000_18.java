package Y;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaHelper;
import io.reactivex.functions.Consumer;

/* loaded from: classes11.dex */
public class AConsumerS181S0000000_18 implements Consumer {
    public final int $t;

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

    public AConsumerS181S0000000_18(int i) {
        this.$t = i;
    }

    public static final void accept$1(AConsumerS181S0000000_18 aConsumerS181S0000000_18, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$0(AConsumerS181S0000000_18 aConsumerS181S0000000_18, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pitayaPredictObserver ");
        sb.append(obj);
        PublishPitayaHelper.LIZ(StringBuilderCache.release(sb));
    }
}
