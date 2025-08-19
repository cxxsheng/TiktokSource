package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.RoundedNativeContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.anniex.RoundedAnnieXContainerView;
import com.bytedance.locallife.aweme.groupon.struct.GesturesInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.RoundedBulletContainerView;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cRO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016150cRO extends FrameLayout implements InterfaceC1016480cRv {
    public Function0<Unit> a;
    public final Context b;
    public ViewGroup c;
    public RoundedBulletContainerView d;
    public RoundedAnnieXContainerView e;
    public RoundedNativeContainerView f;
    public AppCompatImageView g;
    public FrameLayout h;
    public ImageView i;
    public ImageView j;
    public final float k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public C1016350cRi f2802m;
    public Integer n;
    public GesturesInfo o;
    public Integer p;
    public InterfaceC1016470cRu q;

    public final void setContentUrl(String str) {
    }

    public final C1016350cRi getCloseBtnConfig() {
        return this.f2802m;
    }

    public final Integer getForceDragBarStyle() {
        return this.n;
    }

    public final GesturesInfo getGesturesInfo() {
        return this.o;
    }

    public final Function0<Unit> getInitAction() {
        return this.a;
    }

    public final AppCompatImageView getMHalfScreenCloseBtn() {
        return this.g;
    }

    @Override // android.view.View
    public final Integer getPaddingTop() {
        return this.p;
    }

    public final void setCloseBtnConfig(C1016350cRi c1016350cRi) {
        this.f2802m = c1016350cRi;
    }

    public final void setForceDragBarStyle(Integer num) {
        this.n = num;
    }

    public final void setGesturesInfo(GesturesInfo gesturesInfo) {
        this.o = gesturesInfo;
    }

    public final void setHalfScreenContext(InterfaceC1016470cRu interfaceC1016470cRu) {
        this.q = interfaceC1016470cRu;
    }

    public final void setInitAction(Function0<Unit> function0) {
        this.a = function0;
    }

    public final void setMHalfScreenCloseBtn(AppCompatImageView appCompatImageView) {
        this.g = appCompatImageView;
    }

    public final void setPaddingTop(Integer num) {
        this.p = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1016150cRO(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.k = UIUtils.dip2Px(context, 20.0f);
        this.l = UIUtils.getStatusBarHeight(context);
    }

    public final int LJFF(int i) {
        Integer num = this.n;
        if (num != null && num.intValue() == 2) {
            return 8;
        }
        Integer num2 = this.n;
        if (num2 != null && num2.intValue() == 1) {
            return 0;
        }
        return i;
    }

    public final void LJ(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.c;
        CardView cardView = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.but);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            cardView = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.ryk);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, UtilityKotlinExtentionsKt.getDpInt(i), 0, 0);
        }
        if (cardView != null) {
            cardView.setPadding(0, UtilityKotlinExtentionsKt.getDpInt(i), 0, 0);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.ui.NearbyHalfScreenBulletView", "com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_ui_NearbyHalfScreenBulletView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1016480cRv
    public final void LIZ(int i) throws IllegalAccessException, InstantiationException {
        if (i != 0) {
            if (i == 2) {
                HashMap map = new HashMap();
                map.put("action", "onDidFullScreen");
                C995490bu4.LIZLLL("nearbyHalfScreenChangeEvent", map);
                AppCompatImageView appCompatImageView = this.g;
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(8);
                }
                ImageView imageView = this.j;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                Keva keva = C1016310cRe.LIZ;
                C1016310cRe.LIZ();
                LJ(0);
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("action", "onDidOriginScreen");
        C995490bu4.LIZLLL("nearbyHalfScreenChangeEvent", map2);
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    @Override // X.InterfaceC1016480cRv
    public final void LIZJ(int i) throws IllegalAccessException, InstantiationException {
        C1016350cRi c1016350cRi;
        Integer num;
        AppCompatImageView appCompatImageView;
        Integer num2;
        Integer num3;
        C1016350cRi c1016350cRi2;
        Integer num4;
        FrameLayout frameLayout;
        Integer num5;
        if (i != 0) {
            if (i == 2) {
                C1016350cRi c1016350cRi3 = this.f2802m;
                if (c1016350cRi3 != null && (num3 = c1016350cRi3.LIZLLL) != null && num3.intValue() == 100) {
                    ImageView imageView = this.j;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    C1016350cRi c1016350cRi4 = this.f2802m;
                    if (((c1016350cRi4 != null && (num5 = c1016350cRi4.LIZ) != null && num5.intValue() == 3) || ((c1016350cRi2 = this.f2802m) != null && (num4 = c1016350cRi2.LIZ) != null && num4.intValue() == 6)) && (frameLayout = this.h) != null) {
                        frameLayout.setVisibility(0);
                    }
                    AppCompatImageView appCompatImageView2 = this.g;
                    if (appCompatImageView2 != null) {
                        appCompatImageView2.setVisibility(8);
                    }
                }
                HashMap map = new HashMap();
                map.put("action", "toMaxHeight");
                C995490bu4.LIZLLL("nearbySlidableHalfScreenChangeEvent", map);
                return;
            }
            return;
        }
        ImageView imageView2 = this.j;
        if (imageView2 != null) {
            imageView2.setVisibility(LJFF(0));
        }
        C1016350cRi c1016350cRi5 = this.f2802m;
        if (((c1016350cRi5 != null && (num2 = c1016350cRi5.LIZ) != null && num2.intValue() == 4) || ((c1016350cRi = this.f2802m) != null && (num = c1016350cRi.LIZ) != null && num.intValue() == 6)) && (appCompatImageView = this.g) != null) {
            appCompatImageView.setVisibility(0);
        }
        FrameLayout frameLayout2 = this.h;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        HashMap map2 = new HashMap();
        map2.put("action", "toOriginHeight");
        C995490bu4.LIZLLL("nearbySlidableHalfScreenChangeEvent", map2);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x02b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setContentView(int r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1016150cRO.setContentView(int):void");
    }

    @Override // X.InterfaceC1016480cRv
    public final void LIZIZ(float f, int i) throws IllegalAccessException, InstantiationException {
        HashMap map = new HashMap();
        map.put("action", "onContainerTopChanged");
        C995490bu4.LIZLLL("nearbyHalfScreenChangeEvent", map);
        if (i == 0) {
            f = 1 - f;
        }
        float f2 = 1.0f - f;
        int i2 = (int) (this.k * f2);
        RoundedBulletContainerView roundedBulletContainerView = this.d;
        if (roundedBulletContainerView != null) {
            roundedBulletContainerView.setRadius(i2, i2, 0, 0);
        }
        AppCompatImageView appCompatImageView = this.g;
        if (appCompatImageView != null) {
            appCompatImageView.setAlpha(f2);
        }
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            frameLayout.setAlpha(f);
        }
        ImageView imageView = this.j;
        if (imageView != null) {
            imageView.setAlpha(f2);
        }
    }

    @Override // X.InterfaceC1016480cRv
    public final void LIZLLL(int i, Integer num) throws IllegalAccessException, InstantiationException {
        FrameLayout frameLayout;
        AppCompatImageView appCompatImageView;
        if (i != 0) {
            if (i == 2) {
                HashMap map = new HashMap();
                map.put("action", "onBeginOriginScreen");
                C995490bu4.LIZLLL("nearbyHalfScreenChangeEvent", map);
                if (num != null && ((num.intValue() == 6 || num.intValue() == 4) && (appCompatImageView = this.g) != null)) {
                    appCompatImageView.setVisibility(0);
                }
                ImageView imageView = this.j;
                if (imageView != null) {
                    imageView.setVisibility(LJFF(0));
                    return;
                }
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("action", "onBeginFullScreen");
        C995490bu4.LIZLLL("nearbyHalfScreenChangeEvent", map2);
        if (num == null) {
            return;
        }
        if ((num.intValue() != 6 && num.intValue() != 3) || (frameLayout = this.h) == null) {
            return;
        }
        frameLayout.setVisibility(0);
    }
}
