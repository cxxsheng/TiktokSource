package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel;

/* renamed from: X.0Ehj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C375880Ehj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GroupAtMemberListViewModel.GroupAtType.values().length];
        try {
            iArr[GroupAtMemberListViewModel.GroupAtType.AI_DOUBLE_MANGO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.gr.ada.NewAtMemberAdapterHorizontal$mActionListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GroupAtMemberListViewModel.GroupAtType.AI_SATISFY_ROLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.gr.ada.NewAtMemberAdapterHorizontal$mActionListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
