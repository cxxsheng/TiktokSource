package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagHelper;

/* renamed from: X.0FbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C397300FbB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GroupMemberTagHelper.TagType.values().length];
        try {
            iArr[GroupMemberTagHelper.TagType.IDENTITY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.tag.GroupMemberTagHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GroupMemberTagHelper.TagType.MEMBER_TAG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.gr.tag.GroupMemberTagHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
