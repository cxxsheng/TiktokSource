package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.UpdateSeekBarType;

/* renamed from: X.1ACv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2179861ACv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UpdateSeekBarType.values().length];
        try {
            iArr[UpdateSeekBarType.PLAYBACK_TIME_CHANGED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.see4.SeekBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UpdateSeekBarType.SECONDARY_PROGRESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min7.vie3.see4.SeekBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UpdateSeekBarType.LOAD_STATE_CHANGED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min7.vie3.see4.SeekBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
