package com.bytedance.android.ec.hybrid.anniex;

import X.C0NB5;
import com.bytedance.android.anniex.assemble.AnnieX;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECLynxAnnieXExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(33));

    public static C0NB5 LJ() {
        return (C0NB5) LIZ.getValue();
    }

    public static boolean LIZIZ() {
        if (LJ().LIZ && LJ().LJFF) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LJ().LIZ && LJ().LJII) {
            return true;
        }
        return false;
    }

    public static C0NB5 LIZLLL(C0NB5 c0nb5) {
        Lazy lazy = ECLynxAnnieXCompat.LIZ;
        AnnieX.INSTANCE.getClass();
        if (!AnnieX.LIZLLL()) {
            return c0nb5;
        }
        List allowTemplate = CollectionsKt__CollectionsKt.emptyList();
        List disallowTemplate = CollectionsKt__CollectionsKt.emptyList();
        boolean z = c0nb5.LJFF;
        boolean z2 = c0nb5.LJI;
        boolean z3 = c0nb5.LJII;
        boolean z4 = c0nb5.LJIIIIZZ;
        boolean z5 = c0nb5.LJIIIZ;
        Set<Integer> allowOptItemType = c0nb5.LJIIJ;
        Intrinsics.checkNotNullParameter(allowTemplate, "allowTemplate");
        Intrinsics.checkNotNullParameter(disallowTemplate, "disallowTemplate");
        Intrinsics.checkNotNullParameter(allowOptItemType, "allowOptItemType");
        return new C0NB5(true, true, allowTemplate, disallowTemplate, true, z, z2, z3, z4, z5, allowOptItemType, true, true, true);
    }

    public static boolean LIZ(String str) {
        if (!LJ().LIZ) {
            return false;
        }
        if (LJ().LIZIZ) {
            for (String str2 : LJ().LIZJ) {
                if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        for (String str3 : LJ().LIZLLL) {
            if (str == null || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str3, false, 2, (Object) null)) {
                return false;
            }
        }
        return LJ().LJ;
    }
}
