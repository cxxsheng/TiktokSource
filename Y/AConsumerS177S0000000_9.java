package Y;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.functions.Consumer;

/* loaded from: classes2.dex */
public class AConsumerS177S0000000_9 implements Consumer {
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

    public AConsumerS177S0000000_9(int i) {
        this.$t = i;
    }

    public static final void accept$0(AConsumerS177S0000000_9 aConsumerS177S0000000_9, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$1(AConsumerS177S0000000_9 aConsumerS177S0000000_9, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mInvalidateDisposable get error: ");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
    }
}
