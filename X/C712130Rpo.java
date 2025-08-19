package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;

/* renamed from: X.0Rpo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C712130Rpo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MusicBgmParams.MVType.values().length];
        try {
            iArr[MusicBgmParams.MVType.MV_NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.as.ed.nle1.ope19.au.MusicBgmUpdateOperation$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicBgmParams.MVType.MV_ALGORITHM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.as.ed.nle1.ope19.au.MusicBgmUpdateOperation$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicBgmParams.MVType.MV_MUSIC.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.as.ed.nle1.ope19.au.MusicBgmUpdateOperation$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
