package X;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.interpolator.EaseOutInterpolator;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0tJ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664510tJ8 extends ConstraintLayout implements InterfaceC1656750t6c {
    public static final /* synthetic */ int j = 0;
    public final TextView a;
    public final TextView b;
    public final C1664520tJ9 c;
    public int d;
    public boolean e;
    public boolean f;
    public Function0<Boolean> g;
    public boolean h;
    public final RunnableC1665160tKB i;

    @Override // X.InterfaceC1656750t6c
    public View getContainer() {
        return this;
    }

    @Override // X.InterfaceC1656750t6c
    public final void LJLLL() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.i);
        ViewExtensionsKt.makeGone(this);
    }

    @Override // X.InterfaceC1656750t6c
    public final void J0() {
        if (ViewExtensionsKt.isVisibile(this)) {
            return;
        }
        Function0<Boolean> function0 = this.g;
        if ((function0 != null && !function0.invoke().booleanValue()) || !this.e) {
            return;
        }
        animate().cancel();
        TimonTransmit.android_view_View_removeCallbacks(this, this.i);
        setAlpha(1.0f);
        ViewExtensionsKt.LJIIIIZZ(this);
    }

    @Override // X.InterfaceC1656750t6c
    public final void LLJJJJLIIL(long j2) {
        if (!ViewExtensionsKt.isVisibile(this) || this.h) {
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(this, this.i);
        TimonTransmit.android_view_View_postDelayed(this, this.i, j2);
    }

    @Override // X.InterfaceC1656750t6c
    public final void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i == 1) {
                this.f = true;
                J0();
                return;
            }
            return;
        }
        if (this.f) {
            LLJJJJLIIL(2500L);
        }
        this.f = false;
    }

    @Override // X.InterfaceC1656750t6c
    public final void updatePosition(int i) {
        TextView textView = this.a;
        int i2 = this.d;
        if (i2 > 0) {
            i %= i2;
        }
        textView.setText(String.valueOf(RangesKt___RangesKt.coerceAtLeast(i + 1, 1)));
    }

    public static boolean D1(Aweme aweme) {
        if (aweme == null || !C21629519e6.LJJJIL(aweme) || C21629519e6.LJJJLIIL(aweme)) {
            return false;
        }
        if ((PhotosService.LIZIZ.LJJJ().isSlides(aweme) && !C3254017x.LIZ) || C896403Vn.LIZ(aweme)) {
            return false;
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.sli.ui.PhotosIndexView", "com_bytedance_ies_ugc_aweme_photos_detail_slides_ui_PhotosIndexView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1656750t6c
    public final void LLZIL(Aweme aweme, Function0<Boolean> function0) {
        boolean z;
        Integer numValueOf;
        List<ImageUrlStruct> list;
        boolean zD1 = D1(aweme);
        this.e = zD1;
        int i = 0;
        if (zD1 && PhotosService.LIZIZ.LJJJZ(aweme)) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (!this.e) {
            LJLLL();
            return;
        }
        if (aweme != null && (list = aweme.images) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        this.d = iLJI;
        TextView textView = this.a;
        if (aweme != null) {
            i = aweme.photosCurPos;
        }
        if (iLJI > 0) {
            i %= iLJI;
        }
        textView.setText(String.valueOf(RangesKt___RangesKt.coerceAtLeast(i + 1, 1)));
        this.g = function0;
        this.b.setText(String.valueOf(this.d));
        if (this.h) {
            J0();
        } else {
            ViewExtensionsKt.makeGone(this);
        }
    }

    @Override // X.InterfaceC1656750t6c
    public final void LJLIL(ICommonHorizonView slidesPhotosView, Aweme aweme, Function0<Boolean> function0) {
        boolean z;
        Integer numValueOf;
        List<ImageUrlStruct> list;
        Intrinsics.checkNotNullParameter(slidesPhotosView, "slidesPhotosView");
        boolean zD1 = D1(aweme);
        this.e = zD1;
        if (zD1 && PhotosService.LIZIZ.LJJJZ(aweme)) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (!this.e) {
            LJLLL();
            return;
        }
        if (aweme != null && (list = aweme.images) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        this.d = C0G0D.LJI(numValueOf);
        slidesPhotosView.addOnPageChangeListener(this.c);
        this.g = function0;
        this.b.setText(String.valueOf(this.d));
        TextView textView = this.a;
        int currentPosition = slidesPhotosView.getCurrentPosition();
        int i = this.d;
        if (i > 0) {
            currentPosition %= i;
        }
        textView.setText(String.valueOf(RangesKt___RangesKt.coerceAtLeast(currentPosition + 1, 1)));
        if (this.h) {
            J0();
        } else {
            ViewExtensionsKt.makeGone(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0tJ9] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0tKB] */
    public C1664510tJ8(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 1;
        if (!C1660350tCQ.LIZ.optimizeIndexInflate) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d353b, this, true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1iv_res_0x7f0ab323);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1k9_res_0x7f0ab382);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        } else {
            setBackgroundResource(R.drawable.__res_0x7f085bfc);
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int i2 = iRoundToInt * 2;
            setPadding(i2, iRoundToInt, i2, iRoundToInt);
            AppCompatTextView appCompatTextView = new AppCompatTextView(context);
            this.a = appCompatTextView;
            appCompatTextView.setId(R.id._1iv_res_0x7f0ab323);
            SceneContextHookUtil.setViewInvokePoint(appCompatTextView, "com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.PhotosIndexView.<init>()");
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setTextColor(-1);
            appCompatTextView.setTextSize(1, 12.0f);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -1);
            layoutParams.leftToLeft = 0;
            layoutParams.rightToLeft = R.id._1ks_res_0x7f0ab371;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, layoutParams);
            addView(appCompatTextView);
            AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
            appCompatTextView2.setId(R.id._1ks_res_0x7f0ab371);
            SceneContextHookUtil.setViewInvokePoint(appCompatTextView2, "com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.PhotosIndexView.<init>()");
            appCompatTextView2.setIncludeFontPadding(false);
            appCompatTextView2.setTextColor(-1);
            appCompatTextView2.setTextSize(1, 12.0f);
            appCompatTextView2.setText(context.getResources().getString(R.string.__res_0x7f11844e));
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -1);
            layoutParams2.leftToRight = R.id._1iv_res_0x7f0ab323;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView2, layoutParams2);
            addView(appCompatTextView2);
            AppCompatTextView appCompatTextView3 = new AppCompatTextView(context);
            this.b = appCompatTextView3;
            appCompatTextView3.setId(R.id._1k9_res_0x7f0ab382);
            SceneContextHookUtil.setViewInvokePoint(appCompatTextView3, "com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.PhotosIndexView.<init>()");
            appCompatTextView3.setIncludeFontPadding(false);
            appCompatTextView3.setTextColor(-1);
            appCompatTextView3.setTextSize(1, 12.0f);
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -1);
            layoutParams3.leftToRight = R.id._1ks_res_0x7f0ab371;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView3, layoutParams3);
            addView(appCompatTextView3);
        }
        setId(R.id.h_9_res_0x7f0a391f);
        SceneContextHookUtil.setViewInvokePoint(this, "com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.PhotosIndexView.<init>()");
        this.c = new ViewPager.SimpleOnPageChangeListener() { // from class: X.0tJ9
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i3) {
                this.a.onPageScrollStateChanged(i3);
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i3) {
                this.a.updatePosition(i3);
            }
        };
        this.i = new Runnable() { // from class: X.0tKB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPropertyAnimator interpolator = this.a.animate().alpha(0.0f).setDuration(300L).setInterpolator(new EaseOutInterpolator());
                final C1664510tJ8 c1664510tJ8 = this.a;
                interpolator.withEndAction(new Runnable() { // from class: X.0tKA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewExtensionsKt.makeGone(c1664510tJ8);
                    }
                }).start();
            }
        };
    }
}
