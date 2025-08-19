package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615380s1t extends AbstractC1615370s1s<BottomRightBannerWidget> {
    public static boolean LJIILLIIL;
    public final ViewGroup LJIIL;
    public final HSImageView LJIILIIL;
    public final TextView LJIILJJIL;
    public final TransitionDrawable LJIILL;

    public final void LIZLLL(int i) {
        Drawable background = this.LJIILIIL.getBackground();
        if (background instanceof ShapeDrawable) {
            Drawable background2 = this.LJIILIIL.getBackground();
            Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.ShapeDrawable");
            ((ShapeDrawable) background2).getPaint().setColor(i);
        } else if (background instanceof GradientDrawable) {
            Drawable background3 = this.LJIILIIL.getBackground();
            Intrinsics.checkNotNull(background3, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background3).setColor(i);
        } else {
            if (!(background instanceof ColorDrawable)) {
                return;
            }
            Drawable background4 = this.LJIILIIL.getBackground();
            Intrinsics.checkNotNull(background4, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
            ((ColorDrawable) background4).setColor(i);
        }
    }

    public final void LJ(BannerInRoomCollection.BannerInfo info) {
        String str;
        IImageModel iImageModel;
        IText iText;
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.height > 0) {
            int iLIZJ = C1621630sBy.LIZJ(Math.min(r1, 130));
            View view = this.LJFF;
            view.getLayoutParams().height = iLIZJ;
            view.requestLayout();
        }
        C268400AXb c268400AXb = info.collapseInfo;
        if (c268400AXb != null) {
            if (Boolean.valueOf(c268400AXb.LIZLLL).booleanValue()) {
                this.LJIIL.setVisibility(0);
            } else {
                this.LJIIL.setVisibility(8);
                LIZIZ();
            }
        }
        C268400AXb c268400AXb2 = info.collapseInfo;
        if (c268400AXb2 != null && (iText = c268400AXb2.LIZ) != null) {
            this.LJIILJJIL.setText(C1596160rWt.LJIIJJI(iText));
        }
        C268400AXb c268400AXb3 = info.collapseInfo;
        if (c268400AXb3 != null && (iImageModel = c268400AXb3.LIZJ) != null) {
            ImageLoader.LJFF(this.LJIILIIL, iImageModel);
            LIZLLL(0);
            return;
        }
        if (c268400AXb3 == null || (str = c268400AXb3.LIZIZ) == null || str.length() == 0) {
            str = null;
        }
        try {
            Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            if (numValueOf != null) {
                LIZLLL(numValueOf.intValue());
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.bot26", "usty", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.LJIILIIL.setBackgroundResource(R.drawable.__res_0x7f0864b7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1615380s1t(ViewGroup parentView, InterfaceC1615350s1q stateChangeListener) {
        super(parentView, stateChangeListener);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(stateChangeListener, "stateChangeListener");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZJ(), R.id.bpf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 631));
        this.LJIIL = viewGroup;
        this.LJIILIIL = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ao2);
        this.LJIILJJIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.title);
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0868d6), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0868d7)});
        transitionDrawable.setCrossFadeEnabled(true);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.h2s)).setImageDrawable(transitionDrawable);
        transitionDrawable.startTransition(0);
        this.LJIILL = transitionDrawable;
    }
}
