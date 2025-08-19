package Y;

import X.C2243471Ckg;
import X.C781800Uet;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.popview.tracker.ErrorType;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes13.dex */
public class ACallableS4S2100000_19 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS4S2100000_19 aCallableS4S2100000_19) {
        Map mapLIZ = C781800Uet.LIZ(aCallableS4S2100000_19.s0, (C2243471Ckg) aCallableS4S2100000_19.l2, aCallableS4S2100000_19.s1);
        mapLIZ.put("type", ErrorType.BUTTON_CLICK_ERROR.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_dialog_abnormal", FormatExtensionKtKt.toJSONObject(mapLIZ), "com.ss.android.ugc.aweme.homepage.popview.tracker.DynamicPopViewTracker", "com.ss.android.ugc.aweme.homepage.popview.tracker.DynamicPopViewTracker$trackClickError$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS4S2100000_19 aCallableS4S2100000_19) {
        Map mapLIZ = C781800Uet.LIZ(aCallableS4S2100000_19.s0, (C2243471Ckg) aCallableS4S2100000_19.l2, aCallableS4S2100000_19.s1);
        mapLIZ.put("type", ErrorType.DATA_INVALID.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_dialog_abnormal", FormatExtensionKtKt.toJSONObject(mapLIZ), "com.ss.android.ugc.aweme.homepage.popview.tracker.DynamicPopViewTracker", "com.ss.android.ugc.aweme.homepage.popview.tracker.DynamicPopViewTracker$trackDataError$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS4S2100000_19 aCallableS4S2100000_19) {
        Map mapLIZ = C781800Uet.LIZ(aCallableS4S2100000_19.s0, (C2243471Ckg) aCallableS4S2100000_19.l2, aCallableS4S2100000_19.s1);
        mapLIZ.put("type", ErrorType.ICON_LOAD_ERROR.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_dialog_abnormal", FormatExtensionKtKt.toJSONObject(mapLIZ), "com.ss.android.ugc.aweme.homepage.popview.tracker.DynamicPopViewTracker", "com.ss.android.ugc.aweme.homepage.popview.tracker.DynamicPopViewTracker$trackIconLoadError$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS4S2100000_19(String str, C2243471Ckg c2243471Ckg, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.l2 = c2243471Ckg;
        this.s1 = str2;
    }
}
