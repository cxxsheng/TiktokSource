package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.BaseContentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.log.ReportTool;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1038550d1W implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BaseContentComponent a;

    public RunnableC1038550d1W(BaseContentComponent baseContentComponent) {
        this.a = baseContentComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String strRelease;
        String eventType;
        String groupId;
        CommentItemViewState commentItemViewState;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        VideoCommentPageParam videoCommentPageParamLJJIIZI2;
        Float fValueOf;
        CommentTextView commentTextView;
        CommentTextView commentTextView2;
        CommentTextView commentTextView3 = this.a.LJII;
        if (commentTextView3 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(commentTextView3) == 0) {
            z = true;
        } else {
            z = false;
        }
        String strLIZ = null;
        if (z) {
            CommentTextView commentTextView4 = this.a.LJII;
            if (commentTextView4 != null) {
                fValueOf = Float.valueOf(commentTextView4.getAlpha());
            } else {
                fValueOf = null;
            }
            if (!Intrinsics.areEqual(fValueOf, 0.0f) && (commentTextView = this.a.LJII) != null && commentTextView.getPaddingTop() == 0 && (commentTextView2 = this.a.LJII) != null && commentTextView2.getPaddingBottom() == 0) {
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content info ");
        CommentTextView commentTextView5 = this.a.LJII;
        if (commentTextView5 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lineCount ");
            sb2.append(commentTextView5.getLineCount());
            sb2.append(" lineHeight ");
            sb2.append(commentTextView5.getLineHeight());
            sb2.append(" height ");
            sb2.append(commentTextView5.getMeasuredHeight());
            sb2.append(" scrollY ");
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(commentTextView5));
            sb2.append(" paddingTop ");
            sb2.append(commentTextView5.getPaddingTop());
            sb2.append(" paddingBottom ");
            sb2.append(commentTextView5.getPaddingBottom());
            sb2.append(" alpha ");
            sb2.append(commentTextView5.getAlpha());
            sb2.append(' ');
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        sb.append(strRelease);
        C1046610dEW c1046610dEW = new C1046610dEW(StringBuilderCache.release(sb), null);
        BaseContentComponent baseContentComponent = this.a;
        Map<String, String> map = c1046610dEW.LIZ;
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(baseContentComponent);
        if (vHSharedDataComponentLIZIZ != null && (videoCommentPageParamLJJIIZI2 = vHSharedDataComponentLIZIZ.LJJIIZI()) != null) {
            eventType = videoCommentPageParamLJJIIZI2.getEventType();
        } else {
            eventType = null;
        }
        map.put("enter_from", String.valueOf(eventType));
        Map<String, String> map2 = c1046610dEW.LIZ;
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(baseContentComponent);
        if (vHSharedDataComponentLIZIZ2 != null && (videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ2.LJJIIZI()) != null) {
            groupId = videoCommentPageParamLJJIIZI.getGroupId();
        } else {
            groupId = null;
        }
        map2.put("aid", String.valueOf(groupId));
        Map<String, String> map3 = c1046610dEW.LIZ;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) baseContentComponent.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            strLIZ = C1043910dAA.LIZ(commentItemViewState);
        }
        map3.put("cid", String.valueOf(strLIZ));
        c1046610dEW.LIZJ(ReportTool.CUSTOM_EXCEPTION);
        C1064290dh2 c1064290dh2 = C1064340dh7.LIZIZ;
        ReportType reportType = ReportType.NORMAL;
        c1064290dh2.getClass();
        C1064290dh2.LIZLLL("commentlogcomment_content_show_error", c1046610dEW, reportType);
    }
}
