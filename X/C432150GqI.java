package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.social.composer.slabs.MusicType;

/* renamed from: X.0GqI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C432150GqI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MusicType.values().length];
        try {
            iArr[MusicType.Commercial.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.mod2.ModelMusicParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
