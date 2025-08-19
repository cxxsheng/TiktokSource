package X;

import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.header.RelatedSearchCommentHeaderView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.16bH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20847616bH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RelatedSearchCommentHeaderView a;

    public RunnableC20847616bH(RelatedSearchCommentHeaderView relatedSearchCommentHeaderView) {
        this.a = relatedSearchCommentHeaderView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        if (!C1IUN.LIZJ.LLLLZI().isShowCoinIcon(UGCMonitor.EVENT_COMMENT, null, null, this.a.LIZLLL().getAid())) {
            LinearLayout linearLayoutLJJ = this.a.LJJ();
            RelatedSearchCommentHeaderView relatedSearchCommentHeaderView = this.a;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayoutLJJ, linearLayoutLJJ.getChildCount() - 1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
                if (!(tag instanceof String) || (str = (String) tag) == null) {
                    str = "";
                }
                if (StringUtils.equal(str, "coin_view")) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(relatedSearchCommentHeaderView.LJJ(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
        }
    }
}
