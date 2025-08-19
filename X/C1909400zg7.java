package X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcUiHelperKt;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS136S0101000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0zg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909400zg7 extends LinearLayout {
    public final FrameLayout a;
    public final PoiRepeatTextureBgView b;
    public final View c;
    public final DmtTextView d;
    public final SmartImageView e;
    public final DmtTextView f;
    public final View g;
    public final DmtTextView h;
    public final View i;
    public final LinearLayout j;
    public final DmtTextView k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public PoiBundle f3860m;
    public C2226408h9 n;
    public Function0<Unit> o;

    public final Function0<Unit> getEnterPoiExtraPage() {
        return this.o;
    }

    public final void setEnterPoiExtraPage(Function0<Unit> function0) {
        this.o = function0;
    }

    public static void LIZIZ(Paint paint) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 28 && paint != null) {
            Typeface typeface = paint.getTypeface();
            Typeface typeface2 = paint.getTypeface();
            if (typeface2 != null && typeface2.getStyle() == 2) {
                z = true;
            } else {
                z = false;
            }
            paint.setTypeface(Typeface.create(typeface, 550, z));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiUgcCommentTitle", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiUgcCommentTitle_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1909400zg7(Context context) throws Throwable {
        FrameLayout frameLayout;
        PoiRepeatTextureBgView poiRepeatTextureBgView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView;
        SmartImageView smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        LinearLayout linearLayout;
        DmtTextView dmtTextView4;
        TextPaint paint;
        TextPaint paint2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d29b9, this, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof FrameLayout) {
            frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            frameLayout = null;
        }
        this.a = frameLayout;
        if (frameLayout != null) {
            poiRepeatTextureBgView = (PoiRepeatTextureBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._0fc_res_0x7f0aac3c);
        } else {
            poiRepeatTextureBgView = null;
        }
        this.b = poiRepeatTextureBgView;
        if (frameLayout != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.container);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._3qw_res_0x7f0ac106);
        } else {
            dmtTextView = null;
        }
        this.d = dmtTextView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._3qx_res_0x7f0ac107);
        } else {
            smartImageView = null;
        }
        this.e = smartImageView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.vlx);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.d_j);
        } else {
            dmtTextView2 = null;
        }
        this.f = dmtTextView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.vmi);
        } else {
            dmtTextView3 = null;
        }
        this.h = dmtTextView3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.vk1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.rk9);
        } else {
            linearLayout = null;
        }
        this.j = linearLayout;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.rk8);
        } else {
            dmtTextView4 = null;
        }
        this.k = dmtTextView4;
        if (dmtTextView != null) {
            paint = dmtTextView.getPaint();
        } else {
            paint = null;
        }
        LIZIZ(paint);
        if (dmtTextView2 != null) {
            paint2 = dmtTextView2.getPaint();
        } else {
            paint2 = null;
        }
        LIZIZ(paint2);
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null ? (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.rjt) : null;
        addView(frameLayout);
    }

    public final void LIZ(C1909420zg9 c1909420zg9, PoiBundle poiBundle, C2226408h9 c2226408h9) {
        boolean z;
        UrlModel urlModelLJIIIIZZ;
        C1IWM c1iwm;
        int iRoundToInt;
        boolean z2;
        int iRoundToInt2;
        this.f3860m = poiBundle;
        this.n = c2226408h9;
        int[] iArrLIZ = C095L.LIZ(c1909420zg9);
        int[] iArrLIZIZ = C095L.LIZIZ(c1909420zg9);
        int iLIZJ = C095L.LIZJ(c1909420zg9);
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.POI.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            setBackground(DrawableDslKt.shapeDrawable(new ALambdaS136S0101000_37(this, iLIZJ, 10)));
        }
        View view = this.c;
        if (view != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            PoiBundle poiBundle2 = this.f3860m;
            if (poiBundle2 != null && poiBundle2.ugcSceneType == UgcSceneType.POI.getValue()) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = 0;
            }
            PoiBundle poiBundle3 = this.f3860m;
            if (poiBundle3 != null && poiBundle3.ugcSceneType == UgcSceneType.POI.getValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt2 = 0;
            }
            layoutParams.setMarginStart(iRoundToInt);
            layoutParams.setMarginEnd(iRoundToInt2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            view.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
        if (PoiUgcUiHelperKt.LJFF(c2226408h9)) {
            FrameLayout frameLayout = this.a;
            if (frameLayout != null && this.b != null) {
                Intrinsics.checkNotNull(frameLayout);
                PoiRepeatTextureBgView poiRepeatTextureBgView = this.b;
                Intrinsics.checkNotNull(poiRepeatTextureBgView);
                PoiUgcUiHelperKt.LJ(frameLayout, poiRepeatTextureBgView, c2226408h9);
            }
        } else {
            FrameLayout frameLayout2 = this.a;
            if (frameLayout2 != null) {
                frameLayout2.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS136S0101000_37(this, iLIZJ, 12)));
            }
        }
        UrlModel urlModelLJIIIIZZ2 = null;
        if (c2226408h9 != null && (c1iwm = c2226408h9.LIZLLL) != null) {
            urlModelLJIIIIZZ = c1iwm.LJIIIIZZ();
        } else {
            urlModelLJIIIIZZ = null;
        }
        if (urlModelLJIIIIZZ != null) {
            C1IWM c1iwm2 = c2226408h9.LIZLLL;
            if (c1iwm2 != null) {
                urlModelLJIIIIZZ2 = c1iwm2.LJIIIIZZ();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJIIIIZZ2));
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.into(this.l);
            lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f084d7d;
            lightenImageRequestBuilderLoad.display();
            return;
        }
        SmartImageView smartImageView = this.l;
        if (smartImageView == null) {
            return;
        }
        smartImageView.setImageDrawable(ResourcesCompat.getDrawable(getContext().getResources(), R.drawable.__res_0x7f084d7d, null));
    }
}
