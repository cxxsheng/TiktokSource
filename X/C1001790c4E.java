package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c4E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001790c4E {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String area, String module, String target, C990460blx c990460blx) {
        InterfaceC987320bgt interfaceC987320bgtLIZ;
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(target, "target");
        if (Intrinsics.areEqual(area, "diamond")) {
            return true;
        }
        if (c990460blx != null && (interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(c990460blx)) != null && interfaceC987320bgtLIZ.ab0(target)) {
            return false;
        }
        if (Intrinsics.areEqual(module, "life_util_entrance") || Intrinsics.areEqual(module, "life_diamond_entrance") || Intrinsics.areEqual(module, "life_diamond_entrance_oneness") || Intrinsics.areEqual(module, "life_tile_entrance")) {
            return true;
        }
        return false;
    }
}
