package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;

/* renamed from: X.0w71, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1772320w71 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NotesMomentTab.values().length];
        try {
            iArr[NotesMomentTab.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.not8.NotesMomentPublishComponent$initObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NotesMomentTab.AUDIO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.all1.t.now.cam1.not8.NotesMomentPublishComponent$initObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
