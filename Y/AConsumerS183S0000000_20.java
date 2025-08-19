package Y;

import X.C826310WMw;
import android.webkit.CookieManager;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public class AConsumerS183S0000000_20 implements Consumer {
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

    public AConsumerS183S0000000_20(int i) {
        this.$t = i;
    }

    public static final void accept$0(AConsumerS183S0000000_20 aConsumerS183S0000000_20, Object obj) {
        ALogger.e("StartLivePreviewFragmentV2", (Throwable) obj);
    }

    public static final void accept$1(AConsumerS183S0000000_20 aConsumerS183S0000000_20, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        synchronized (Reflection.getOrCreateKotlinClass(LocationStateHelper.class)) {
            LocationStateHelper.LIZ = zBooleanValue;
        }
    }

    public static final void accept$2(AConsumerS183S0000000_20 aConsumerS183S0000000_20, Object obj) {
        String cookie;
        if (((Boolean) obj).booleanValue() && (cookie = CookieManager.getInstance().getCookie(C826310WMw.LIZ)) != null && !cookie.equals(C826310WMw.LIZ())) {
            C826310WMw.LIZIZ(cookie);
        }
    }
}
