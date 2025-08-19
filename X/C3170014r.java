package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("local_feature_analysis_clip128")
/* renamed from: X.014r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3170014r {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "local_feature_analysis_clip128", 31744, false);
    }
}
