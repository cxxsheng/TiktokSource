package com.bytedance.android.gamecp.business.comment;

import X.C0WPS;
import X.C0WTU;
import X.C19602411fv;
import X.C19608011gp;
import X.C19662011pX;
import X.C19688311tm;
import X.C2546809rj;
import X.C826900WPd;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CommentReplyListDialog extends BaseGamePromoteDialogV2 {
    public CommentReplyListView contentView;
    public final CommentDetail detail;
    public final boolean enterByReplyClick;
    public final String enterFrom;
    public final String gameName;
    public final boolean isPortrait;
    public final int prePosition;
    public final boolean showDeleteOrDislike;
    public final GamePromoteCommentViewModel vm;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        if (this.isPortrait) {
            return R.layout.__res_0x7f0d13a3;
        }
        return R.layout.__res_0x7f0d13a4;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, -1, C826900WPd.LIZIZ(393.0f), -1};
    }

    private final void initTrack() {
        CommentReplyListView commentReplyListView = this.contentView;
        if (commentReplyListView != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            Map<String, String> pageAttrs = getPageAttrs();
            String str = this.enterFrom;
            if (str == null) {
                str = "";
            }
            GamecpTracker.LJIJJLI(this, commentReplyListView, "comment_reply_detail", pageAttrs, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("previous_page", str)), true, false);
        }
    }

    private final void setPadLayout() {
        View mContentView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (C19662011pX.LIZ() && C0WPS.LIZ() && (mContentView = getMContentView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContentView, R.id.izy)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = C0WTU.LIZLLL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
        }
    }

    private final Map<String, String> getPageAttrs() {
        Long lValueOf;
        C2546809rj c2546809rj;
        HashMap map = new HashMap();
        map.put("comment_order", String.valueOf(this.prePosition));
        EvaluationInfo evaluationInfo = this.detail.h;
        if (evaluationInfo != null) {
            lValueOf = Long.valueOf(evaluationInfo.a);
        } else {
            lValueOf = null;
        }
        map.put("comment_id", String.valueOf(lValueOf));
        GamePromoteCommentViewModel gamePromoteCommentViewModel = this.vm;
        if (gamePromoteCommentViewModel != null && (c2546809rj = gamePromoteCommentViewModel.r) != null) {
            map.put("comment_keyword", String.valueOf(c2546809rj.b));
            map.put("comment_count", String.valueOf(c2546809rj.c));
        }
        return map;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        int i;
        String str;
        String prePosition;
        String str2;
        super.onStop();
        CommentReplyListView commentReplyListView = this.contentView;
        if (commentReplyListView != null) {
            commentReplyListView.a.dispose();
            String str3 = commentReplyListView.h;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            String str5 = commentReplyListView.i;
            if (str5 == null) {
                str5 = "";
            }
            GamePromoteCommentViewModel gamePromoteCommentViewModel = commentReplyListView.f;
            boolean z = false;
            if (gamePromoteCommentViewModel != null) {
                i = gamePromoteCommentViewModel.e;
                z = gamePromoteCommentViewModel.f;
            } else {
                i = 0;
            }
            if (Intrinsics.areEqual(commentReplyListView.j, "promote_detail")) {
                str = "tab_game_detail";
            } else {
                str = "tab_comment";
            }
            int i2 = commentReplyListView.k;
            if (i2 < 0) {
                prePosition = "";
            } else {
                prePosition = String.valueOf(i2);
            }
            String duration = String.valueOf((System.currentTimeMillis() - commentReplyListView.r) / 1000);
            String str6 = commentReplyListView.j;
            if (str6 == null) {
                str6 = "";
            }
            String evaluationId = commentReplyListView.g;
            Intrinsics.checkNotNullParameter(prePosition, "prePosition");
            Intrinsics.checkNotNullParameter(duration, "duration");
            Intrinsics.checkNotNullParameter(evaluationId, "evaluationId");
            String strLJFF = C19688311tm.LJFF("livesdk_game_promote_user_reply_comment_page_duration", z);
            HashMap map = new HashMap();
            map.put("game_id", str3);
            map.put("game_name", str5);
            String strLIZ = C19688311tm.LIZ();
            if (strLIZ != null) {
                str4 = strLIZ;
            }
            map.put("user_id", str4);
            if (z) {
                str2 = "anchor";
            } else {
                str2 = "user";
            }
            map.put("identity", str2);
            map.put("promote_detail_tab", str);
            map.put("comment_order", prePosition);
            map.put("duration", duration);
            map.put("enter_from", str6);
            map.put("promote_scene", C19608011gp.LIZ(Integer.valueOf(i)));
            map.put("evaluation_id", evaluationId);
            C19602411fv.LIZIZ(z, i, strLJFF, map, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5 A[PHI: r7
      0x00c5: PHI (r7v7 java.lang.String) = (r7v3 java.lang.String), (r7v8 java.lang.String) binds: [B:42:0x00c3, B:40:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016b A[PHI: r7
      0x016b: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v7 java.lang.String), (r7v7 java.lang.String) binds: [B:42:0x00c3, B:44:0x00c7, B:46:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.comment.CommentReplyListDialog.initView():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentReplyListDialog(Context mContext, boolean z, String str, CommentDetail detail, GamePromoteCommentViewModel gamePromoteCommentViewModel, String str2, int i, boolean z2, boolean z3) {
        super(mContext, null);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.isPortrait = z;
        this.gameName = str;
        this.detail = detail;
        this.vm = gamePromoteCommentViewModel;
        this.enterFrom = str2;
        this.prePosition = i;
        this.showDeleteOrDislike = z2;
        this.enterByReplyClick = z3;
    }
}
