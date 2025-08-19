package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.MultiTabScene;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Evo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C384610Evo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MultiTabScene.values().length];
        try {
            iArr[MultiTabScene.REVISIT_MULTI_TAB.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.ug.liv254.sky.tab3.SkylightTabsViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiTabScene.TOP_BAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.km.l.ug.liv254.sky.tab3.SkylightTabsViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
