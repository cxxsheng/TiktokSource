package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.TriggerKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774850UKy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TriggerKey.values().length];
        try {
            iArr[TriggerKey.TopicWithoutClickThenDismiss.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.highlight.comp.PSHighlightCommonComp$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
