package X;

import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.CommentCarnivalFeatureLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rtW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1610190rtW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommentCarnivalFeatureLevel.values().length];
        try {
            iArr[CommentCarnivalFeatureLevel.LEVEL_ONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.v3.str.CommentCarnivalDegradeStrategyV3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
