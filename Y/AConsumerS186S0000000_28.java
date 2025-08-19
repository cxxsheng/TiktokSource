package Y;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.utility.Logger;
import io.reactivex.functions.Consumer;

/* loaded from: classes22.dex */
public class AConsumerS186S0000000_28 implements Consumer {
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
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public AConsumerS186S0000000_28(int i) {
        this.$t = i;
    }

    public static final void accept$0(AConsumerS186S0000000_28 aConsumerS186S0000000_28, Object obj) {
        ALogger.e("StickerStatusReportUtil", (Throwable) obj);
    }

    public static final void accept$1(AConsumerS186S0000000_28 aConsumerS186S0000000_28, Object obj) {
        ALogger.e("CustomFontTextView", (Throwable) obj);
    }

    public static final void accept$2(AConsumerS186S0000000_28 aConsumerS186S0000000_28, Object obj) {
        Logger.throwException((Throwable) obj);
    }
}
