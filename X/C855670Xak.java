package X;

import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewBottomTabEntranceExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855670Xak {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (((Boolean) C2PreviewBottomTabEntranceExp.LIZ.getValue()).booleanValue()) {
            if (!Intrinsics.areEqual(str, "direct_switch_c2") && !Intrinsics.areEqual(str, "preview_mode")) {
                return false;
            }
            return true;
        }
        return Intrinsics.areEqual(str, "direct_switch_c2");
    }
}
