package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Wg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1407905Wg extends FrameLayout {
    public final View a;
    public final ImageView b;
    public final TextView c;
    public RoomIntroLabel d;
    public boolean e;

    public final RoomIntroLabel getLabel() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1407905Wg(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d415b, this, true);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l22);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l_z_res_0x7f0a5301);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lou);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.roo8.v2.SelectLabelView", "com_bytedance_android_livesdk_interactivity_roomintro_v2_SelectLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        Object background;
        Object background2;
        this.e = z;
        GradientDrawable gradientDrawable = null;
        if (z) {
            ImageView imageView = this.b;
            if (imageView != null) {
                LayoutParamExtensionsKt.LJIILL(imageView, UtilityKotlinExtentionsKt.LJIIJ(14));
            }
            ImageView imageView2 = this.b;
            if (imageView2 != null) {
                LayoutParamExtensionsKt.LJIIJ(imageView2, UtilityKotlinExtentionsKt.LJIIJ(14));
            }
            ImageView imageView3 = this.b;
            if (imageView3 != null) {
                imageView3.setImageResource(R.drawable.__res_0x7f086623);
            }
            TextView textView = this.c;
            if (textView != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062050));
            }
            View view = this.a;
            if (view != null) {
                background2 = view.getBackground();
            } else {
                background2 = null;
            }
            if ((background2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background2) != null) {
                gradientDrawable.mutate();
                gradientDrawable.setColor(C1621630sBy.LJ(R.color.__res_0x7f06204f));
            }
            View view2 = this.a;
            if (view2 != null) {
                view2.setBackground(gradientDrawable);
                return;
            }
            return;
        }
        ImageView imageView4 = this.b;
        if (imageView4 != null) {
            LayoutParamExtensionsKt.LJIILL(imageView4, UtilityKotlinExtentionsKt.LJIIJ(12));
        }
        ImageView imageView5 = this.b;
        if (imageView5 != null) {
            LayoutParamExtensionsKt.LJIIJ(imageView5, UtilityKotlinExtentionsKt.LJIIJ(12));
        }
        ImageView imageView6 = this.b;
        if (imageView6 != null) {
            imageView6.setImageResource(R.drawable.__res_0x7f086620);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06204e));
        }
        View view3 = this.a;
        if (view3 != null) {
            background = view3.getBackground();
        } else {
            background = null;
        }
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.mutate();
            gradientDrawable.setColor(C1621630sBy.LJ(R.color.__res_0x7f06204d));
        }
        View view4 = this.a;
        if (view4 == null) {
            return;
        }
        view4.setBackground(gradientDrawable);
    }
}
