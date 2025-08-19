package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208621BPl {
    public static boolean LIZIZ(int i) {
        String tabId;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (tabId = topTabAbility.getTabId(i, false)) == null || tabId.length() == 0) {
            return false;
        }
        String strLJIJJLI = C1BTA.LIZIZ.LJIJJLI(tabId);
        if (!Intrinsics.areEqual(strLJIJJLI, "homepage_home") && !Intrinsics.areEqual(strLJIJJLI, "homepage_hot_container")) {
            return false;
        }
        return LIZ(tabId);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r5) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2208621BPl.LIZ(java.lang.String):boolean");
    }
}
