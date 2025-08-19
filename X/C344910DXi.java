package X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0DXi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344910DXi extends LinearLayout implements InterfaceC611180NrN {
    public static final int i = Color.argb(128, 255, 59, 82);
    public final C344920DXj a;
    public final Function3<C611000Nr5, Integer, Integer, Unit> b;
    public final int c;
    public final int d;
    public final GradientDrawable e;
    public final TextView f;
    public final ECDraweeView g;
    public boolean h;

    /* renamed from: getCategory, reason: merged with bridge method [inline-methods] */
    public C344920DXj m9getCategory() {
        return this.a;
    }

    public boolean getLastChosen() {
        return this.h;
    }

    @Override // X.InterfaceC611180NrN
    public final void LJ() {
        this.f.setTextColor(this.d);
        C048J.LIZJ(this.f, 400);
        ImageHelper.LIZIZ(this.g, m9getCategory().LJI, null, null, null, null, null);
        this.e.setColor(-855310);
        this.e.setStroke(0, i);
    }

    @Override // X.InterfaceC611180NrN
    public final void LIZIZ() {
        this.f.setTextColor(this.c);
        C048J.LIZJ(this.f, Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        ImageHelper.LIZIZ(this.g, m9getCategory().LJI, null, null, null, null, null);
        Integer num = m9getCategory().LJII;
        if (num != null) {
            this.e.setColor(num.intValue());
        }
        this.e.setStroke(RangesKt___RangesKt.coerceAtLeast(C357840Dtj.LIZIZ(Double.valueOf(0.5d)), 1), i);
    }

    public void setLastChosen(boolean z) {
        this.h = z;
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.cat.TextCategoryWithIconView", "com_bytedance_android_window_shop_widget_category_TextCategoryWithIconView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C344910DXi(C344920DXj category, Context context) {
        int iIntValue;
        int iIntValue2;
        super(context);
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = category;
        this.b = null;
        Integer num = m9getCategory().LIZLLL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -15329245;
        }
        this.c = iIntValue;
        Integer num2 = m9getCategory().LJ;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = -1726605277;
        }
        this.d = iIntValue2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(DimensUtilKt.getDpFloat(14));
        setBackground(gradientDrawable);
        this.e = gradientDrawable;
        setGravity(17);
        setOrientation(0);
        setPadding(C357840Dtj.LIZIZ(16), 0, C357840Dtj.LIZIZ(16), 0);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0f1d, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_k_res_0x7f0acae9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_j_res_0x7f0acae8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ECDraweeView eCDraweeView = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.g = eCDraweeView;
        textView.setText(m9getCategory().LIZIZ);
        if (m9getCategory().LJFF != null && m9getCategory().LJI != null) {
            ExtensionsKt.visible(eCDraweeView);
            ImageHelper.LIZIZ(eCDraweeView, m9getCategory().LJI, null, null, null, null, null);
        } else {
            ExtensionsKt.gone(eCDraweeView);
        }
    }
}
