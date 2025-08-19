package Y;

import com.bytedance.services.apm.api.EnsureManager;
import io.reactivex.functions.Consumer;

/* loaded from: classes33.dex */
public class AConsumerS190S0000000_38 implements Consumer {
    public final int $t;

    public static final void accept$1(AConsumerS190S0000000_38 aConsumerS190S0000000_38, Object obj) {
    }

    public static final void accept$2(AConsumerS190S0000000_38 aConsumerS190S0000000_38, Object obj) {
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                EnsureManager.ensureNotReachHere("music_get_artist_task_error");
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public AConsumerS190S0000000_38(int i) {
        this.$t = i;
    }
}
