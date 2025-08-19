package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabRevisitAreaKmpExp;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabV2RevisitOperateFrequencySetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aG0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932210aG0 {
    public static boolean LIZIZ;
    public static boolean LJIIIIZZ;
    public static String LIZ = "";
    public static final long LIZJ = LiveTabV2RevisitOperateFrequencySetting.LIZ().LJI();
    public static final boolean LIZLLL = LiveTabV2RevisitOperateFrequencySetting.LIZ().LIZLLL();
    public static String LJ = "click";
    public static final C932790aGw LJFF = new C932790aGw();
    public static final C389830FAc LJI = new C389830FAc();
    public static final String LJII = "";
    public static final C932220aG1 LJIIIZ = new C932220aG1();
    public static int LJIIJ = -1;

    public static boolean LJFF() {
        return !LIZJ();
    }

    public static boolean LIZJ() {
        return ((Boolean) LiveTabRevisitAreaKmpExp.LIZ.getValue()).booleanValue();
    }

    public static boolean LIZLLL() {
        String strCurrentShowTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String strCurrentSelectTab = null;
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_tablive")) {
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                strCurrentSelectTab = topTabAbility2.currentSelectTab(false);
            }
            if (!Intrinsics.areEqual(strCurrentSelectTab, "homepage_tablive")) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZIZ(boolean z) {
        if (!LIZLLL) {
            return true;
        }
        return !z;
    }

    public static void LJ(boolean z) {
        LJIIIIZZ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldUnFold ");
        sb.append(z);
        C932530aGW.LJ("LiveTabContext", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C950490ajU r15) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C932210aG0.LIZ(X.0ajU):void");
    }
}
