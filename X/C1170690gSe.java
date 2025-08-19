package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("general_search_refresh_optimize_v3")
/* renamed from: X.0gSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170690gSe {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2;
        boolean z3 = true;
        String ab = ABManager.getInstance().getStringValue(true, "general_search_refresh_optimize_v3", 31744, "all");
        Intrinsics.checkNotNullExpressionValue(ab, "ab");
        if (!StringsKt__StringsKt.contains$default((CharSequence) ab, (CharSequence) "all", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) ab, (CharSequence) "common", false, 2, (Object) null)) {
            z = false;
        } else {
            z = true;
        }
        LIZ = z;
        if (!StringsKt__StringsKt.contains$default((CharSequence) ab, (CharSequence) "all", false, 2, (Object) null)) {
            StringsKt__StringsKt.contains$default((CharSequence) ab, (CharSequence) "doNotShowCoverWhenDetach", false, 2, (Object) null);
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) ab, (CharSequence) "all", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) ab, (CharSequence) "noLayoutTransitionForTab", false, 2, (Object) null)) {
            z2 = false;
        } else {
            z2 = true;
        }
        LIZIZ = z2;
        if (!StringsKt__StringsKt.contains$default((CharSequence) ab, (CharSequence) "all", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) ab, (CharSequence) "doSearchBeforeShareBackFlow", false, 2, (Object) null)) {
            z3 = false;
        }
        LIZJ = z3;
    }
}
