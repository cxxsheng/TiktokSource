package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.format.model.TopicCardStyle;

/* renamed from: X.0uMH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public /* synthetic */ class C1704900uMH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TopicCardStyle.values().length];
        try {
            iArr[TopicCardStyle.VISUAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ch.sin.aitopic.TopicContentCellUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
