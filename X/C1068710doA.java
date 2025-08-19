package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.widget.BubbleLayout;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0doA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068710doA {
    public static final C1068710doA LIZ = new C1068710doA();

    @JvmStatic
    public static final boolean LIZIZ() {
        if (!XrtcProxyServiceImpl.LJJIJ().LJIIJJI() && !XrtcProxyServiceImpl.LJJIJ().isInAvCall()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, int i) {
        Aweme awemeLIZIZ;
        String aid;
        if (commentRoot == null || !C1052020dNF.LJIILJJIL(commentRoot) || (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) == null || (aid = awemeLIZIZ.getAid()) == null || aid.length() == 0 || videoCommentPageParam == null || !awemeLIZIZ.isAwemeFromXiGua()) {
            return false;
        }
        if (videoCommentPageParam.getOpenFromType() == 3) {
            if (5 == i) {
                return false;
            }
            String aid2 = awemeLIZIZ.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            EventBusWrapper.post(new C2265508nS(aid2, i));
            return true;
        }
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJL() && 5 == i) {
            return false;
        }
        EventBusWrapper.post(new C863940Xo5(videoCommentPageParam.getEventType(), videoCommentPageParam.getOpenFromType(), i, awemeLIZIZ));
        return true;
    }

    @JvmStatic
    public static final void LIZJ(View view, final C644350P9a c644350P9a, final Comment comment) {
        Activity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Context context = view.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            final BubblePopupWindow bubblePopupWindow = new BubblePopupWindow(activity, true);
            bubblePopupWindow.LJIILJJIL = 0L;
            bubblePopupWindow.LJIIZILJ = 200L;
            bubblePopupWindow.LJIJ = 200L;
            bubblePopupWindow.setOutsideTouchable(true);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060181);
            bubblePopupWindow.LJIIJJI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            BubbleLayout bubbleLayout = bubblePopupWindow.LIZ;
            if (bubbleLayout != null) {
                bubbleLayout.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            bubblePopupWindow.setFocusable(true);
            int iDip2Px = (int) UIUtils.dip2Px(activity, 4.0f);
            bubblePopupWindow.LJIIJ = -iDip2Px;
            bubblePopupWindow.LJI = iDip2Px;
            bubblePopupWindow.LIZJ.setTextSize(2, 13);
            bubblePopupWindow.LJFF = false;
            bubblePopupWindow.setBackgroundDrawable(new BitmapDrawable());
            bubblePopupWindow.LJIIJJI(R.string.__res_0x7f112ab3);
            bubblePopupWindow.LJIJI = new InterfaceC1254304ok() { // from class: X.0dLd
                @Override // X.InterfaceC1254304ok
                public final void clickBubble() {
                    List listLIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                    C644350P9a c644350P9a2 = c644350P9a;
                    Comment comment2 = comment;
                    if (c644350P9a2 != null && (listLIZ = c644350P9a2.LIZ(InterfaceC1051010dLc.class)) != null && !listLIZ.isEmpty()) {
                        Iterator it = listLIZ.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1051010dLc) it.next()).LIZJ(comment2);
                        }
                    }
                }
            };
            bubblePopupWindow.LJIILL(0.0f, 48, view, true);
        }
    }
}
