package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.internal.Intrinsics;

@ABKey("fluency_attribution")
/* renamed from: X.0j34, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270150j34 {

    @Group(isDefault = true, value = "default")
    public static final C1270140j33 LIZ = new C1270140j33();
    public static C1270140j33 LIZIZ;
    public static boolean LIZJ;

    public static C1270140j33 LIZ() {
        C1270140j33 c1270140j33 = LIZIZ;
        if (c1270140j33 != null) {
            Intrinsics.checkNotNull(c1270140j33, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fps.attribution.FluencyAttributionConfig");
            return c1270140j33;
        }
        return LIZ;
    }

    public static boolean LIZIZ(String realScene) {
        Intrinsics.checkNotNullParameter(realScene, "realScene");
        if (LIZ().LIZIZ()) {
            if (LIZJ || TextUtils.equals(realScene, LIZ().LIZLLL())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
