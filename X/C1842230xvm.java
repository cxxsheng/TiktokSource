package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842230xvm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int iHashCode = source.hashCode();
        if (iHashCode != 1052057849) {
            if (iHashCode != 1221040560) {
                if (iHashCode != 1259468897 || !source.equals("SearchShareListViewModel-global")) {
                    return;
                }
            } else if (!source.equals("SharePanelWidget-initViewModel")) {
                return;
            }
        } else if (!source.equals("SearchShareListViewModel-obj")) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("is_hit", "0");
        C1866710yZG.LJFF("share_panel_follow_cache_hit", c1849320y7D.builder());
    }
}
