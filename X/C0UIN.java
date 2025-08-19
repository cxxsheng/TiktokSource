package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.detail.bottom.BottomBarScene;

/* renamed from: X.0UIN, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BottomBarScene.values().length];
        try {
            iArr[BottomBarScene.NEARBY_RANK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.de.bot.BottomPoiWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
