package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.JvmStatic;

@ABKey("search_scan_entry_icon_type")
/* renamed from: X.016d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3208016d {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_scan_entry_icon_type", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }

    @JvmStatic
    public static final int LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            if (LIZ) {
                return R.drawable.__res_0x7f082b69;
            }
            if (C227300nU.LIZ) {
                return R.drawable.__res_0x7f082eaf;
            }
            return R.drawable.__res_0x7f082eab;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }
}
