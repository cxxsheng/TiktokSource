package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonTagRender;

/* renamed from: X.0vVS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public /* synthetic */ class C1749030vVS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GroupMemberCommonTagRender.TagType.values().length];
        try {
            iArr[GroupMemberCommonTagRender.TagType.IDENTITY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.com.pic.GroupMemberCommonTagRender$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GroupMemberCommonTagRender.TagType.ACTIVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.gr.im.com.pic.GroupMemberCommonTagRender$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GroupMemberCommonTagRender.TagType.FANS_VALUE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.gr.im.com.pic.GroupMemberCommonTagRender$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GroupMemberCommonTagRender.TagType.ROLE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.gr.im.com.pic.GroupMemberCommonTagRender$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GroupMemberCommonTagRender.TagType.MEMBER_TAG.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.gr.im.com.pic.GroupMemberCommonTagRender$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
