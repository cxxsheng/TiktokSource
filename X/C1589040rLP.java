package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.ui.DispatchCallbackLinearLayout;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0rLP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589040rLP {
    public static C1588850rL6 LIZ(Context context) {
        float f;
        NoMoreSpaceTextView noMoreSpaceTextView = new NoMoreSpaceTextView(context);
        noMoreSpaceTextView.setMinimumHeight((int) C1621630sBy.LIZIZ(24.0f));
        float lineSpacingMultiplier = noMoreSpaceTextView.getLineSpacingMultiplier();
        if (PublicScreenStyleHelper.LJIILJJIL) {
            f = PublicScreenStyleHelper.LJI;
        } else {
            f = PublicScreenStyleHelper.LJFF;
        }
        noMoreSpaceTextView.setLineSpacing(f, lineSpacingMultiplier);
        noMoreSpaceTextView.setPadding(C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(3.0f), C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(3.0f));
        noMoreSpaceTextView.setTextIsSelectable(false);
        noMoreSpaceTextView.setTextAlignment(5);
        noMoreSpaceTextView.setGravity(16);
        noMoreSpaceTextView.setTextSize(C1621630sBy.LIZIZ(15.0f));
        noMoreSpaceTextView.setTypeface(Typeface.DEFAULT_BOLD);
        noMoreSpaceTextView.setId(R.id.text);
        SceneContextHookUtil.setViewInvokePoint(noMoreSpaceTextView, "com.bytedance.android.livesdk.interactivity.publicscreen.utils.MessageViewCreateUtil.createReplyTextView()");
        DispatchCallbackLinearLayout dispatchCallbackLinearLayout = new DispatchCallbackLinearLayout(context, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dispatchCallbackLinearLayout, new ViewGroup.LayoutParams(-2, -2));
        dispatchCallbackLinearLayout.setId(R.id.cg);
        SceneContextHookUtil.setViewInvokePoint(dispatchCallbackLinearLayout, "com.bytedance.android.livesdk.interactivity.publicscreen.utils.MessageViewCreateUtil.createReplyTextView()");
        dispatchCallbackLinearLayout.setOrientation(1);
        dispatchCallbackLinearLayout.addView(noMoreSpaceTextView);
        dispatchCallbackLinearLayout.setFocusable(true);
        dispatchCallbackLinearLayout.setFocusableInTouchMode(true);
        dispatchCallbackLinearLayout.setImportantForAccessibility(2);
        if (dispatchCallbackLinearLayout.getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dispatchCallbackLinearLayout, new RecyclerView.LayoutParams(-2, -2));
        }
        RelativeLayout relativeLayout = new RelativeLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(-1, -2));
        relativeLayout.addView(dispatchCallbackLinearLayout);
        relativeLayout.setFocusable(true);
        relativeLayout.setFocusableInTouchMode(true);
        relativeLayout.setImportantForAccessibility(2);
        if (InteractivityOpt.LIZIZ) {
            dispatchCallbackLinearLayout.setLayerType(2, null);
        }
        if (relativeLayout.getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new RecyclerView.LayoutParams(-1, -2));
        }
        if (dispatchCallbackLinearLayout.getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dispatchCallbackLinearLayout, new RecyclerView.LayoutParams(-2, -2));
        }
        return new C1588850rL6(relativeLayout, noMoreSpaceTextView, dispatchCallbackLinearLayout, dispatchCallbackLinearLayout);
    }
}
