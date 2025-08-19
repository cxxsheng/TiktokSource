package X;

import android.os.Bundle;
import android.text.Layout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.views.MentionTextView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20280414Gx {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        if (i == NoticeConstantsHelper.LJII()) {
            return "all";
        }
        if (i == NoticeConstantsHelper.LJIIIIZZ()) {
            return "like";
        }
        if (i == NoticeConstantsHelper.LJFF()) {
            return UGCMonitor.EVENT_COMMENT;
        }
        if (i == NoticeConstantsHelper.LJ()) {
            return "at";
        }
        if (i == 421) {
            return "other";
        }
        if (i == -101) {
            return "comments_from_me";
        }
        if (i == 520) {
            return "danmaku";
        }
        if (i == -102) {
            return "danmaku_from_me";
        }
        if (i == NoticeConstantsHelper.LJIIJ()) {
            return "recommend";
        }
        return "official";
    }

    public static int LIZIZ(int i, String key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle.containsKey(key)) {
            Object obj = bundle.get(key);
            if (obj instanceof Integer) {
                return ((Number) obj).intValue();
            }
            if (!(obj instanceof String)) {
                return i;
            }
            try {
                i = Integer.parseInt((String) obj);
                return i;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.ut.not46", "gint3ordef", "java/lang/Throwable", ProfileManager.VERSION);
                return i;
            }
        }
        return i;
    }

    @JvmStatic
    public static final void LIZJ(MentionTextView mentionTextView, Comment comment, String str) {
        String str2 = str;
        if (mentionTextView == null) {
            return;
        }
        String strLJJ = CommentServiceImpl.LLLL().LJJ(comment, 10, mentionTextView, str2, UIUtils.getScreenWidth(mentionTextView.getContext()) - UnitUtils.dp2px(170.0d), Layout.getDesiredWidth("...", mentionTextView.getPaint()), 15.0f);
        if (strLJJ != null) {
            str2 = strLJJ;
        }
        mentionTextView.setText(str2);
    }
}
