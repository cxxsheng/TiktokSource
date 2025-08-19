package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.window.base.status.StructType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03zI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC1064903zI extends LinearLayout {
    public int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1064903zI(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.03zc
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.getWidth() > 0) {
                    AbstractC1064903zI abstractC1064903zI = this.a;
                    if (abstractC1064903zI.a != abstractC1064903zI.getWidth()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
                        AbstractC1064903zI abstractC1064903zI2 = this.a;
                        int width = abstractC1064903zI2.getWidth();
                        C1066803zb c1066803zb = (C1066803zb) abstractC1064903zI2;
                        StructType structType = StructType.PRODUCT_DOUBLE_LOADING;
                        C1067003zd[][] c1067003zdArr = {new C1067003zd[]{new C1067003zd(structType, new C1067103ze(c1066803zb.b, 0, c1066803zb.c, c1066803zb.f)), new C1067003zd(structType, new C1067103ze(c1066803zb.b, 0, c1066803zb.c, c1066803zb.f)), new C1067003zd(structType, new C1067103ze(c1066803zb.b, 0, c1066803zb.c, c1066803zb.f))}, new C1067003zd[]{new C1067003zd(structType, new C1067103ze(c1066803zb.d, 0, c1066803zb.e, c1066803zb.f)), new C1067003zd(structType, new C1067103ze(c1066803zb.d, 0, c1066803zb.e, c1066803zb.f)), new C1067003zd(structType, new C1067103ze(c1066803zb.d, 0, c1066803zb.e, c1066803zb.f))}};
                        int i = width / 2;
                        int i2 = 0;
                        do {
                            C1067003zd[] c1067003zdArr2 = c1067003zdArr[i2];
                            Context context2 = abstractC1064903zI2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            LinearLayout linearLayout = new LinearLayout(context2) { // from class: X.03zH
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
                                            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sta12.ECWindowStatusStructView$StructSideView", "com_bytedance_android_ec_window_base_status_ECWindowStatusStructView$StructSideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                        return zBooleanValue;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }
                            };
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(i, -1));
                            for (C1067003zd structInfo : c1067003zdArr2) {
                                Intrinsics.checkNotNullParameter(structInfo, "structInfo");
                                ImageView imageView = new ImageView(linearLayout.getContext());
                                Drawable drawable = ResourcesCompat.getDrawable(imageView.getResources(), structInfo.LIZ.getDrawableRes(), null);
                                if (drawable != null) {
                                    imageView.setImageDrawable(drawable);
                                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                                    C1067103ze c1067103ze = structInfo.LIZIZ;
                                    int i3 = c1067103ze.LIZ + c1067103ze.LIZJ;
                                    C1067103ze c1067103ze2 = structInfo.LIZJ;
                                    int i4 = i - ((i3 + c1067103ze2.LIZ) + c1067103ze2.LIZJ);
                                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, (drawable.getIntrinsicHeight() * i4) / drawable.getIntrinsicWidth());
                                    C1067103ze c1067103ze3 = structInfo.LIZJ;
                                    layoutParams.setMargins(c1067103ze3.LIZ, c1067103ze3.LIZIZ, c1067103ze3.LIZJ, c1067103ze3.LIZLLL);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                                }
                                linearLayout.addView(imageView);
                            }
                            abstractC1064903zI2.addView(linearLayout);
                            i2++;
                        } while (i2 < 2);
                        AbstractC1064903zI abstractC1064903zI3 = this.a;
                        abstractC1064903zI3.a = abstractC1064903zI3.getWidth();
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sta12.ECWindowStatusStructView", "com_bytedance_android_ec_window_base_status_ECWindowStatusStructView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
