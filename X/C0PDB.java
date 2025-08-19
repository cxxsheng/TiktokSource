package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0PDB, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0PDB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MusicPanel.Track.values().length];
        try {
            iArr[MusicPanel.Track.ALL_SUPPORT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.mo.VoiceKtvRoomProvider$VoiceKtvRoomProviderUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicPanel.Track.ORIGIN_ONLY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ktv.ktv1.mo.VoiceKtvRoomProvider$VoiceKtvRoomProviderUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicPanel.Track.ACCOMPANIMENT_ONLY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ktv.ktv1.mo.VoiceKtvRoomProvider$VoiceKtvRoomProviderUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
