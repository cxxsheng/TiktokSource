package Y;

import X.C1EP0;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.feed.tab.FeedUrlService;
import com.bytedance.android.livesdk.model.TabRequestOptHelper;
import io.reactivex.functions.Consumer;
import java.util.List;

/* loaded from: classes46.dex */
public class AConsumerS196S0000000_49 implements Consumer {
    public final int $t;

    public static final void accept$0(AConsumerS196S0000000_49 aConsumerS196S0000000_49, Object obj) {
    }

    public static final void accept$1(AConsumerS196S0000000_49 aConsumerS196S0000000_49, Object obj) {
    }

    public static final void accept$2(AConsumerS196S0000000_49 aConsumerS196S0000000_49, Object obj) {
        FeedUrlService.lambda$requestTabApi$0((List) obj);
    }

    public static final void accept$3(AConsumerS196S0000000_49 aConsumerS196S0000000_49, Object obj) {
        ALogger.e("Drawer Tab Request", (Throwable) obj);
    }

    public static final void accept$4(AConsumerS196S0000000_49 aConsumerS196S0000000_49, Object obj) {
    }

    public static final void accept$6(AConsumerS196S0000000_49 aConsumerS196S0000000_49, Object obj) {
        TabRequestOptHelper.boostHasRequestedTabApi = true;
    }

    public static final void accept$7(AConsumerS196S0000000_49 aConsumerS196S0000000_49, Object obj) {
        ALogger.e("Tab Request", (Throwable) obj);
    }

    public static final void accept$8(AConsumerS196S0000000_49 aConsumerS196S0000000_49, Object obj) {
        TabRequestOptHelper.boostHasRequestedTabApi = true;
    }

    public static final void accept$9(AConsumerS196S0000000_49 aConsumerS196S0000000_49, Object obj) {
        ALogger.e("Drawer Tab Request", (Throwable) obj);
    }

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
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                C1EP0.g;
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
        }
    }

    public AConsumerS196S0000000_49(int i) {
        this.$t = i;
    }

    public static final void accept$10(AConsumerS196S0000000_49 aConsumerS196S0000000_49, Object obj) {
        ALogger.e("LiveFontManager", "font download succeed with exception!!", (Throwable) obj);
    }
}
