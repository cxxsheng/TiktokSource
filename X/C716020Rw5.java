package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;

/* renamed from: X.0Rw5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C716020Rw5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InteractTrackPage.values().length];
        LIZ = iArr;
        try {
            iArr[InteractTrackPage.TRACK_PAGE_RECORD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.InteractStickerTracksContext$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[InteractTrackPage.TRACK_PAGE_EDIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.inf3.int3.InteractStickerTracksContext$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
