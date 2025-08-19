package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;

/* renamed from: X.0dCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1045420dCb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommentChangeEvent.DataFetchType.values().length];
        try {
            iArr[CommentChangeEvent.DataFetchType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com33.lis17.com33.dat.act1.CommentManagerEventHandler$handleAddFetchCmtManagerDataReply$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentChangeEvent.DataFetchType.LOAD_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.com33.lis17.com33.dat.act1.CommentManagerEventHandler$handleAddFetchCmtManagerDataReply$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
