package X;

import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1598880rbH {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[DanmakuType.values().length];
        try {
            iArr[DanmakuType.Chat.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.zd.w.LandscapeDanmakuPresenterV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DanmakuType.Gift.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.zd.w.LandscapeDanmakuPresenterV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[BarrageSettingFont.values().length];
        try {
            iArr2[BarrageSettingFont.BIG.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.int.zd.w.LandscapeDanmakuPresenterV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[BarrageSettingFont.MID.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.int.zd.w.LandscapeDanmakuPresenterV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[BarrageSettingFont.SMALL.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.int.zd.w.LandscapeDanmakuPresenterV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
