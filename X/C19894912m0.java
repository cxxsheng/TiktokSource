package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.model.PlayerConfig;

/* renamed from: X.12m0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C19894912m0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayerConfig.Type.values().length];
        LIZ = iArr;
        try {
            iArr[PlayerConfig.Type.Ijk.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.con2.re.im.FeedUIPlayListener$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
