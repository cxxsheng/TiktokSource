package X;

import com.bytedance.android.livesdk.interactivity.comment.frequentchat.model.FrequentChatSubPanelSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIE, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FrequentChatSubPanelSource.values().length];
        try {
            iArr[FrequentChatSubPanelSource.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.fre16.v.FrequentChatSecondaryFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FrequentChatSubPanelSource.EDIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.com4.fre16.v.FrequentChatSecondaryFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
