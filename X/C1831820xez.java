package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.homework.model.HomeworkDraft;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1831820xez {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HomeworkDraft.From.values().length];
        try {
            iArr[HomeworkDraft.From.READ.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HomeworkDraft.From.SAVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
