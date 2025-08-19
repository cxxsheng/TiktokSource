package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lWO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365210lWO extends FrameLayout implements InterfaceC20637115iQ {
    public View a;
    public DmtTextView b;
    public ImageView c;
    public ImageView d;
    public C1365220lWP e;
    public String f;
    public DoubleColorBallAnimationView g;

    public DoubleColorBallAnimationView getLoadingView() {
        return this.g;
    }

    public View getTitleLayout() {
        return this.a;
    }

    @Override // X.InterfaceC20637115iQ
    public final void update() throws Resources.NotFoundException {
        C1365220lWP c1365220lWP = this.e;
        if (c1365220lWP != null) {
            String str = c1365220lWP.LIZ;
            Integer num = c1365220lWP.LJIIIIZZ;
            this.f = str;
            DmtTextView dmtTextView = this.b;
            if (dmtTextView != null) {
                dmtTextView.setText(str);
            }
            if (num != null) {
                Drawable drawable = getContext().getResources().getDrawable(num.intValue());
                DmtTextView dmtTextView2 = this.b;
                if (dmtTextView2 != null) {
                    dmtTextView2.setCompoundDrawables(null, null, drawable, null);
                }
                DmtTextView dmtTextView3 = this.b;
                if (dmtTextView3 != null) {
                    dmtTextView3.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
                }
                DmtTextView dmtTextView4 = this.b;
                if (dmtTextView4 != null) {
                    dmtTextView4.setCompoundDrawablePadding((int) UIUtils.dip2Px(getContext(), 2.0f));
                }
            }
            if (c1365220lWP.LIZLLL) {
                ImageView imageView = this.c;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            } else {
                ImageView imageView2 = this.c;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
            }
            if (c1365220lWP.LJI) {
                ImageView imageView3 = this.d;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                    return;
                }
                return;
            }
            ImageView imageView4 = this.d;
            if (imageView4 == null) {
                return;
            }
            imageView4.setVisibility(8);
        }
    }

    @Override // X.InterfaceC20637115iQ
    public void setTextAlpha(float f) {
        DmtTextView dmtTextView = this.b;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(f);
        }
    }

    @Override // X.InterfaceC20637115iQ
    public void setTextColor(int i) {
        DmtTextView dmtTextView = this.b;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(i);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.mul.toptab.FamiliarTopTab", "com_ss_android_ugc_aweme_familiar_multitab_toptab_FamiliarTopTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, X.InterfaceC20637115iQ
    public void setSelected(boolean z) {
        if (z) {
            DmtTextView dmtTextView = this.b;
            if (dmtTextView != null) {
                dmtTextView.setContentDescription(getResources().getString(R.string.__res_0x7f111eef, this.f));
                return;
            }
            return;
        }
        DmtTextView dmtTextView2 = this.b;
        if (dmtTextView2 == null) {
            return;
        }
        dmtTextView2.setContentDescription(getResources().getString(R.string.__res_0x7f111ee9, this.f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1365210lWO(Context context) throws Throwable {
        TextPaint paint;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = "";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1096, this, true);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ojc);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3gw_res_0x7f0abf6c);
        this.g = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._00__res_0x7f0aafc2);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nrf);
        this.c = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(SkinResourceManager.INSTANCE.getDotBackground(context, R.drawable.__res_0x7f085c22));
        }
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nq__res_0x7f0a5c32);
        DmtTextView dmtTextView = this.b;
        if (dmtTextView != null && (paint = dmtTextView.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
    }

    @Override // X.InterfaceC20637115iQ
    public final void LIZ(float f, float f2, int i) {
        DmtTextView dmtTextView = this.b;
        if (dmtTextView != null) {
            dmtTextView.setShadowLayer(f, 0.0f, f2, i);
        }
    }
}
