package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.video.plugin.feature.toolbar.VideoSpeedControlPanel;

/* renamed from: X.0hiU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1218950hiU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoSpeedControlPanel.Layout.values().length];
        try {
            iArr[VideoSpeedControlPanel.Layout.FULLSCREEN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.plu.fea.to.VideoSpeedControlPanel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
