package Y;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;

/* loaded from: classes22.dex */
public class AConsumerS2S0001100_28 implements Consumer {
    public final int $t;
    public int i0;
    public long j1;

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

    public static final void accept$0(AConsumerS2S0001100_28 aConsumerS2S0001100_28, Object obj) {
        int i = aConsumerS2S0001100_28.i0;
        long j = aConsumerS2S0001100_28.j1;
        if (obj != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportEvent response success, itemType: ");
            sb.append(i);
            sb.append("stickerId: ");
            sb.append(j);
            ALogger.d("StickerStatusReportUtil", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reportEvent response null, itemType: ");
        sb2.append(i);
        sb2.append("stickerId: ");
        sb2.append(j);
        ALogger.e("StickerStatusReportUtil", StringBuilderCache.release(sb2));
    }

    public static final void accept$1(AConsumerS2S0001100_28 aConsumerS2S0001100_28, Object obj) {
        int i = aConsumerS2S0001100_28.i0;
        long j = aConsumerS2S0001100_28.j1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportEvent response error, itemType: ");
        sb.append(i);
        sb.append("stickerId: ");
        sb.append(j);
        ALogger.e("StickerStatusReportUtil", StringBuilderCache.release(sb), (Throwable) obj);
    }

    public AConsumerS2S0001100_28(int i, long j, int i2) {
        this.$t = i2;
        this.i0 = i;
        this.j1 = j;
    }
}
