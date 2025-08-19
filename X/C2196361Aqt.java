package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.user_export_api.ExportMethod;

/* renamed from: X.1Aqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2196361Aqt {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[NetMediaType.values().length];
        try {
            iArr[NetMediaType.MV.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NetMediaType.UGC_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[GuideUseLunaScene.values().length];
        try {
            iArr2[GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST_SMALL_PACKAGE_64.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST_SMALL_PACKAGE_32.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST_SMALL_PACKAGE_64_V2.ordinal()] = 4;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST_SMALL_PACKAGE_32_V2.ordinal()] = 5;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_SONG.ordinal()] = 6;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_SONG_SMALL_PACKAGE_64.ordinal()] = 7;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_SONG_SMALL_PACKAGE_32.ordinal()] = 8;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_MORE.ordinal()] = 9;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_MORE_SMALL_PACKAGE_64.ordinal()] = 10;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_MORE_SMALL_PACKAGE_32.ordinal()] = 11;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[ExportMethod.values().length];
        try {
            iArr3[ExportMethod.ZLINK.ordinal()] = 1;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[ExportMethod.DEEPLINK.ordinal()] = 2;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
    }
}
