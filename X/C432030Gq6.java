package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.music.MusicType;

/* renamed from: X.0Gq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C432030Gq6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MusicType.values().length];
        try {
            iArr[MusicType.COMMERCIAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.edi.EditComposerMusicParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
