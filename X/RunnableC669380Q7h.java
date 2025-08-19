package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.liveinteract.feed.MultiLinkVoiceChatFeedView;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleStyle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC669380Q7h implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LinkmicSubtitleSettingStatus a;
    public final /* synthetic */ MultiLinkVoiceChatFeedView b;

    public RunnableC669380Q7h(LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus, MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView) {
        this.a = linkmicSubtitleSettingStatus;
        this.b = multiLinkVoiceChatFeedView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        HybridCard hybridCard;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.a.getSubtitleStyle() == LinkmicSubtitleStyle.LONG.ordinal()) {
            i = C0Q9B.w;
        } else {
            i = C0Q9B.x;
        }
        MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView = this.b;
        if (multiLinkVoiceChatFeedView.T != i) {
            multiLinkVoiceChatFeedView.T = i;
            ViewGroup.LayoutParams layoutParams = multiLinkVoiceChatFeedView.getLinkmicSubtitleRootContainer().getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView2 = this.b;
                marginLayoutParams.width = multiLinkVoiceChatFeedView2.T;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(multiLinkVoiceChatFeedView2.getLinkmicSubtitleRootContainer(), marginLayoutParams);
            }
            if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable() && (hybridCard = this.b.S) != null) {
                hybridCard.release();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.b.LJIILLIIL(R.id.oxn), this.b.S);
                MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView3 = this.b;
                Context context = multiLinkVoiceChatFeedView3.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                multiLinkVoiceChatFeedView3.S = C0Q99.LJFF(this.b.T, context);
                MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView4 = this.b;
                HybridCard hybridCard2 = multiLinkVoiceChatFeedView4.S;
                if (hybridCard2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard2, new ConstraintLayout.LayoutParams(multiLinkVoiceChatFeedView4.T, C0Q9B.u));
                    ViewGroup viewGroup = (ViewGroup) multiLinkVoiceChatFeedView4.LJIILLIIL(R.id.oxn);
                    if (viewGroup != null) {
                        viewGroup.addView(hybridCard2);
                    }
                }
            }
        }
        double x = this.a.getX() * C1621630sBy.LJJI();
        double y = this.a.getY() * this.b.getDragContainerStubHeight();
        ConstraintLayout linkmicSubtitleRootContainer = this.b.getLinkmicSubtitleRootContainer();
        linkmicSubtitleRootContainer.setTranslationX((float) x);
        linkmicSubtitleRootContainer.setTranslationY((float) y);
    }
}
