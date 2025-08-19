package X;

import android.app.Activity;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.experiment.CommentReportStyleSetting;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047090dFI {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Activity activity, Comment comment, String str, boolean z, String commentReportToastType) {
        String cid;
        int i;
        String str2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(commentReportToastType, "commentReportToastType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single comment report,cid=");
        String cid2 = null;
        if (comment != null) {
            cid2 = comment.getCid();
        }
        sb.append(cid2);
        sb.append(",isMultiReport:false");
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(activity, UGCMonitor.EVENT_COMMENT, "report");
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse((String) CommentReportStyleSetting.LIZ.getValue()).buildUpon();
        if (comment == null || (cid = comment.getCid()) == null) {
            cid = "";
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("object_id", cid);
        if (comment != null && comment.getEmoji() != null) {
            i = 1;
        } else {
            i = 0;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("comment_with_emoji", String.valueOf(i)).appendQueryParameter("owner_id", C1044620dBJ.LJIIIIZZ(comment));
        if (str == null) {
            str = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("video_owner_id", str).appendQueryParameter("report_type", UGCMonitor.EVENT_COMMENT);
        if (z) {
            str2 = "right";
        } else if (C1059240dYt.LIZ()) {
            str2 = "center";
        } else {
            str2 = "bottom";
        }
        SmartRouter.buildRoute(activity, builderAppendQueryParameter3.appendQueryParameter("popup_enter_type", str2).appendQueryParameter("report_hide_comment", commentReportToastType).build().toString()).open();
    }
}
