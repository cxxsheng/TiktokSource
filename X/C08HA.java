package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.input.TransformerType;

/* renamed from: X.08HA, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C08HA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TransformerType.values().length];
        try {
            iArr[TransformerType.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com66.pre.editText.TransformerFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
