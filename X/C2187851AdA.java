package X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1AdA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187851AdA extends RecyclerView.ViewHolder {
    public final RemoteImageView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final ImageView g;
    public final ImageView h;
    public final ImageView i;
    public final View j;
    public AlphaAnimation k;
    public AlphaAnimation l;

    public final void h2(boolean z) {
        int i;
        if (z) {
            i = R.drawable.__res_0x7f084573;
        } else {
            i = R.drawable.__res_0x7f084566;
        }
        this.f.setImageResource(i);
    }

    public final void j2(C2187861AdB wrapper) {
        float f;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        View view = this.j;
        if (wrapper.LIZ) {
            f = 0.34f;
        } else {
            f = 1.0f;
        }
        view.setAlpha(f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2187851AdA(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbt);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xc_res_0x7f0abbb9);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xd_res_0x7f0abbba);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xb_res_0x7f0abbb8);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2wx_res_0x7f0abba6);
        Intrinsics.checkNotNull(textView);
        C2189431Afi.LIZLLL(R.color.__res_0x7f060040, textView);
        this.e = textView;
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbs);
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbp);
        Intrinsics.checkNotNull(imageView);
        Object parent = imageView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final View view = (View) parent;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.045S
            public CallbackRunnable _d_p;
            public final /* synthetic */ int b = 30;

            @Override // java.lang.Runnable
            public final void run() {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(imageView, rect);
                int i = rect.left;
                int i2 = this.b;
                rect.left = i - i2;
                rect.top -= i2;
                rect.right += i2;
                rect.bottom += i2;
                view.setTouchDelegate(new TouchDelegate(rect, imageView));
            }
        });
        this.g = imageView;
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbr);
        imageView2.setEnabled(false);
        this.h = imageView2;
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mry);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dq__res_0x7f0a1c87);
    }

    public final void i2(final C2187861AdB wrapper, final InterfaceC2187781Ad3 interfaceC2187781Ad3) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        this.g.clearAnimation();
        this.h.clearAnimation();
        if (wrapper.LIZ) {
            this.g.setEnabled(false);
            this.g.setVisibility(4);
            this.h.setVisibility(0);
        } else {
            this.g.setEnabled(true);
            this.g.setVisibility(0);
            this.h.setVisibility(4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new DebounceOnClickListener() { // from class: X.1Ad2
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                final C2187851AdA c2187851AdA = this.a;
                ImageView imageView = c2187851AdA.g;
                Intrinsics.checkNotNullExpressionValue(imageView, "access$getMAddBtnView$p(...)");
                final ImageView imageView2 = this.a.h;
                Intrinsics.checkNotNullExpressionValue(imageView2, "access$getMChooseBtnView$p(...)");
                AlphaAnimation alphaAnimation = c2187851AdA.k;
                if (alphaAnimation != null) {
                    alphaAnimation.cancel();
                }
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                c2187851AdA.k = alphaAnimation2;
                alphaAnimation2.setDuration(100L);
                AlphaAnimation alphaAnimation3 = c2187851AdA.k;
                if (alphaAnimation3 != null) {
                    alphaAnimation3.setFillAfter(true);
                }
                AlphaAnimation alphaAnimation4 = c2187851AdA.k;
                if (alphaAnimation4 != null) {
                    alphaAnimation4.setInterpolator(new DecelerateInterpolator());
                }
                AlphaAnimation alphaAnimation5 = c2187851AdA.k;
                if (alphaAnimation5 != null) {
                    alphaAnimation5.setAnimationListener(new Animation.AnimationListener() { // from class: X.1AV4
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            C2187851AdA c2187851AdA2 = c2187851AdA;
                            View view2 = imageView2;
                            AlphaAnimation alphaAnimation6 = c2187851AdA2.l;
                            if (alphaAnimation6 != null) {
                                alphaAnimation6.cancel();
                            }
                            AlphaAnimation alphaAnimation7 = new AlphaAnimation(0.0f, 1.0f);
                            c2187851AdA2.l = alphaAnimation7;
                            alphaAnimation7.setDuration(100L);
                            AlphaAnimation alphaAnimation8 = c2187851AdA2.l;
                            if (alphaAnimation8 != null) {
                                alphaAnimation8.setFillAfter(true);
                            }
                            AlphaAnimation alphaAnimation9 = c2187851AdA2.l;
                            if (alphaAnimation9 != null) {
                                alphaAnimation9.setInterpolator(new AccelerateInterpolator());
                            }
                            view2.startAnimation(c2187851AdA2.l);
                        }
                    });
                }
                imageView.startAnimation(c2187851AdA.k);
                wrapper.LIZ = true;
                this.a.g.setEnabled(false);
                this.a.j2(wrapper);
                this.a.h2(false);
                InterfaceC2187781Ad3 interfaceC2187781Ad32 = interfaceC2187781Ad3;
                if (interfaceC2187781Ad32 != null) {
                    interfaceC2187781Ad32.Rm(wrapper);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(X.C2187821Ad7 r15, final X.InterfaceC2187781Ad3 r16) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2187851AdA.k2(X.1Ad7, X.1Ad3):void");
    }
}
