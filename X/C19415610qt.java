package X;

import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19415610qt {
    public final Activity LIZ;
    public DuxPopover LIZIZ;
    public RunnableC19415710qu LIZJ;

    public final void LIZ() {
        RunnableC19415710qu runnableC19415710qu = this.LIZJ;
        if (runnableC19415710qu != null) {
            runnableC19415710qu.run();
        }
        this.LIZJ = null;
        DuxPopover duxPopover = this.LIZIZ;
        if (duxPopover != null) {
            duxPopover.LJFF();
        }
    }

    public C19415610qt(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0cxX, java.lang.Runnable] */
    public final boolean LIZIZ(String bubbleText, final IProfileCardEntryView anchorView, final Runnable runnable, final Runnable runnable2, final CardEntriesScrollView cardEntriesScrollView, long j) {
        Object obj;
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        if (anchorView instanceof AbstractC19412610qP) {
            obj = anchorView;
        } else {
            obj = null;
        }
        boolean z = false;
        if (obj == null) {
            return false;
        }
        LIZ();
        DuxPopover.Builder builder = new DuxPopover.Builder(this.LIZ);
        builder.setBubbleText(bubbleText);
        builder.setBgColor(-449234108);
        ProfileLargeFontModeUtil.LIZ.getClass();
        float fontScale = FontMode.StandardFont100.getFontScale();
        float fontScale2 = FontMode.LargeFont130.getFontScale();
        float fLJIJJ = ProfileLargeFontModeUtil.LJIJJ();
        if (fontScale <= fLJIJJ && fLJIJJ <= fontScale2) {
            z = true;
        }
        float fLJIJJ2 = 12.0f;
        if (z) {
            fLJIJJ2 = 12.0f * ProfileLargeFontModeUtil.LJIJJ();
        }
        builder.setTextSize(fLJIJJ2);
        builder.getClass();
        builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.ConstTextInverse);
        builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
        builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.10qv
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
            public final void bubbleDismiss() {
                this.LIZ.LIZJ = null;
                Runnable runnable3 = runnable2;
                if (runnable3 != null) {
                    runnable3.run();
                }
            }
        });
        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.10qw
            @Override // X.InterfaceC1036180cxh
            public final void bubbleShow() {
                this.LIZ.LIZJ = null;
                Runnable runnable3 = runnable;
                if (runnable3 != null) {
                    runnable3.run();
                }
            }
        };
        builder.getClass();
        builder.LJIJJLI = interfaceC1036180cxh;
        final DuxPopover duxPopoverBuild = builder.build();
        this.LIZIZ = duxPopoverBuild;
        ?? r1 = new Runnable() { // from class: X.0cxX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final SmartImageView iconView = ((AbstractC19412610qP) anchorView).getIconView();
                if (iconView == null) {
                    return;
                }
                CardEntriesScrollView cardEntriesScrollView2 = cardEntriesScrollView;
                if (cardEntriesScrollView2 != null) {
                    Object obj2 = anchorView;
                    final DuxPopover duxPopover = duxPopoverBuild;
                    C1222390ho2.LIZ((View) obj2, cardEntriesScrollView2, true, new int[]{0, 0}, new Runnable() { // from class: X.0cxW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DuxPopover duxPopover2 = duxPopover;
                            duxPopover2.LJIILLIIL = true;
                            C1222390ho2.LIZJ(duxPopover2, iconView, UnitUtils.px2dp(duxPopover2.getBubbledWidth()));
                        }
                    });
                    return;
                }
                C1222390ho2.LIZJ(duxPopoverBuild, iconView, UnitUtils.px2dp(r2.getBubbledWidth()));
            }
        };
        TimonTransmit.android_view_View_postDelayed((View) anchorView, r1, j);
        this.LIZJ = new RunnableC19415710qu(anchorView, r1);
        return true;
    }
}
