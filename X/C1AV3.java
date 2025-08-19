package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AV3, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AV3 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RedPacketDetailPanel a;
    public final /* synthetic */ boolean b;

    public C1AV3(RedPacketDetailPanel redPacketDetailPanel, boolean z) {
        this.a = redPacketDetailPanel;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a.a.isFinishing()) {
            try {
                int[] iArr = new int[2];
                boolean z = true;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a.LJJIIZ(), this.a.LJJIIZ().getChildCount() - 1);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    RedPacketDetailPanel redPacketDetailPanel = this.a;
                    boolean z2 = this.b;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iArr);
                    if (iArr[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() < ScreenUtils.getFullScreenHeight(redPacketDetailPanel.a)) {
                        z = false;
                    }
                    if (z && !z2) {
                        redPacketDetailPanel.LJJII().setMinimumHeight((int) UIUtils.dip2Px(redPacketDetailPanel.a, redPacketDetailPanel.f10280Y));
                        ViewGroup.LayoutParams layoutParams = redPacketDetailPanel.LJJII().getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                        ((AppBarLayout.LayoutParams) layoutParams).setScrollFlags(3);
                        return;
                    }
                    redPacketDetailPanel.LJJII().setMinimumHeight(redPacketDetailPanel.LJJII().getHeight());
                    ViewGroup.LayoutParams layoutParams2 = redPacketDetailPanel.LJJII().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                    ((AppBarLayout.LayoutParams) layoutParams2).setScrollFlags(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.pa.RedPacketDetailPanel$setHeaderScrollFlags$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
