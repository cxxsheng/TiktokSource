package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WH2, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0WH2 extends LinearLayout {
    public int a;

    public abstract C0WO9[][] LIZ();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WH2(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WO8
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.getWidth() > 0) {
                    C0WH2 c0wh2 = this.a;
                    if (c0wh2.a != c0wh2.getWidth()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
                        C0WH2 c0wh22 = this.a;
                        int width = c0wh22.getWidth();
                        C0WO9[][] c0wo9ArrLIZ = c0wh22.LIZ();
                        if (c0wo9ArrLIZ != null && c0wo9ArrLIZ.length != 0) {
                            int length = width / c0wo9ArrLIZ.length;
                            for (C0WO9[] c0wo9Arr : c0wo9ArrLIZ) {
                                Context context2 = c0wh22.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                LinearLayout linearLayout = new LinearLayout(context2) { // from class: X.03zr
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(context2);
                                        Intrinsics.checkNotNullParameter(context2, "context");
                                        setOrientation(1);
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
                                                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.sta12.ECStatusStructView$StructSideView", "com_bytedance_android_ec_store_status_ECStatusStructView$StructSideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                            return zBooleanValue;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                    }
                                };
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(length, -1));
                                for (C0WO9 structInfo : c0wo9Arr) {
                                    Intrinsics.checkNotNullParameter(structInfo, "structInfo");
                                    ImageView imageView = new ImageView(linearLayout.getContext());
                                    Drawable drawable = ResourcesCompat.getDrawable(imageView.getResources(), structInfo.LIZ.getDrawableRes(), null);
                                    if (drawable != null) {
                                        imageView.setImageDrawable(drawable);
                                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                                        C0WOA c0woa = structInfo.LIZIZ;
                                        int i = c0woa.LIZ + c0woa.LIZJ;
                                        C0WOA c0woa2 = structInfo.LIZJ;
                                        int i2 = length - ((i + c0woa2.LIZ) + c0woa2.LIZJ);
                                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, (drawable.getIntrinsicHeight() * i2) / drawable.getIntrinsicWidth());
                                        C0WOA c0woa3 = structInfo.LIZJ;
                                        layoutParams.setMargins(c0woa3.LIZ, c0woa3.LIZIZ, c0woa3.LIZJ, c0woa3.LIZLLL);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                                    }
                                    linearLayout.addView(imageView);
                                }
                                c0wh22.addView(linearLayout);
                            }
                        }
                        C0WH2 c0wh23 = this.a;
                        c0wh23.a = c0wh23.getWidth();
                    }
                }
            }
        });
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (getVisibility() == 0) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.sta12.ECStatusStructView", "com_bytedance_android_ec_store_status_ECStatusStructView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
