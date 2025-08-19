package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1112404Gp extends LinearLayout {
    public DuxTextView a;
    public DuxImageView b;

    public final DuxImageView getIv() {
        return this.b;
    }

    public final DuxTextView getTv() {
        return this.a;
    }

    public final void LIZ() {
        Drawable drawable;
        setVisibility(0);
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            duxTextView.setText(getContext().getString(R.string.__res_0x7f1130c0));
        }
        DuxImageView duxImageView = this.b;
        if (duxImageView != null) {
            duxImageView.setImageResource(R.drawable.__res_0x7f08262a);
        }
        DuxImageView duxImageView2 = this.b;
        if (duxImageView2 != null && (drawable = duxImageView2.getDrawable()) != null) {
            drawable.setTintList(null);
        }
    }

    public final void LIZIZ() {
        Drawable drawable;
        setVisibility(0);
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            duxTextView.setText(getContext().getString(R.string.__res_0x7f1130cc));
        }
        DuxImageView duxImageView = this.b;
        if (duxImageView != null) {
            duxImageView.setImageResource(R.drawable.__res_0x7f08262b);
        }
        DuxImageView duxImageView2 = this.b;
        if (duxImageView2 != null && (drawable = duxImageView2.getDrawable()) != null) {
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        }
    }

    public final void setIv(DuxImageView duxImageView) {
        this.b = duxImageView;
    }

    public final void setTv(DuxTextView duxTextView) {
        this.a = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1112404Gp(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d02ed, this, true);
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i_6_res_0x7f0a3f57);
        this.b = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i_5_res_0x7f0a3f56);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.FlashMobCollectionView", "com_ss_android_ugc_aweme_flashmob_FlashMobCollectionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
