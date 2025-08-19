package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843520xxr extends C1107004En {
    public final InterfaceC1838040xp1 d;
    public final Lazy e;

    public final InterfaceC1838040xp1 getPickerContext() {
        return this.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    private final InterfaceC1082820eAv getActiveStatusViewHolder() {
        return (InterfaceC1082820eAv) this.e.getValue();
    }

    @Override // X.C1107004En, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.par2.provided.v.DefaultActiveStatusView", "com_ss_android_ugc_aweme_im_picker_params_provided_view_DefaultActiveStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C1842120xvb model) {
        boolean z;
        LayerDrawable layerDrawable;
        IMContact iMContact;
        InterfaceC1082820eAv activeStatusViewHolder;
        Intrinsics.checkNotNullParameter(model, "model");
        Object obj = model.LIZJ;
        if ((obj instanceof IMContact) && (iMContact = (IMContact) obj) != null && (activeStatusViewHolder = getActiveStatusViewHolder()) != null) {
            activeStatusViewHolder.LIZ(iMContact, null);
        }
        C1838600xpv c1838600xpvLIZIZ = model.LIZLLL.LIZIZ();
        if (c1838600xpvLIZIZ != null && c1838600xpvLIZIZ.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060004));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060040));
            layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
        } else {
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(1);
            gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060004));
            layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable3});
        }
        setBackground(layerDrawable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1843520xxr(Context context, InterfaceC1838040xp1 interfaceC1838040xp1, boolean z, int i) {
        interfaceC1838040xp1 = (i & 4) != 0 ? null : interfaceC1838040xp1;
        z = (i & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, Integer.valueOf(R.drawable.im_ic_user_active_dark), null, z);
        this.d = interfaceC1838040xp1;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS561S0200000_36(this, context, 92));
    }
}
