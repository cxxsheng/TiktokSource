package Y;

import X.C21607219aV;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.PoiCouponRedeemActivity;
import com.ss.android.ugc.aweme.commercialize.coupon.api.CouponRedeemApi;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleHelper;
import java.util.concurrent.ExecutionException;

/* loaded from: classes22.dex */
public class ARunnableS84S0300000_28 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS84S0300000_28 aRunnableS84S0300000_28) {
        HpSpecactDecoupleHelper hpSpecactDecoupleHelper = (HpSpecactDecoupleHelper) aRunnableS84S0300000_28.l0;
        AbsFragment absFragment = (AbsFragment) aRunnableS84S0300000_28.l1;
        FrameLayout frameLayout = (FrameLayout) aRunnableS84S0300000_28.l2;
        hpSpecactDecoupleHelper.getClass();
        HpSpecactDecoupleHelper.LIZIZ(absFragment, frameLayout);
    }

    public static final void run$3(ARunnableS84S0300000_28 aRunnableS84S0300000_28) {
        HpSpecactDecoupleHelper hpSpecactDecoupleHelper = (HpSpecactDecoupleHelper) aRunnableS84S0300000_28.l0;
        AbsFragment absFragment = (AbsFragment) aRunnableS84S0300000_28.l1;
        FrameLayout frameLayout = (FrameLayout) aRunnableS84S0300000_28.l2;
        hpSpecactDecoupleHelper.getClass();
        HpSpecactDecoupleHelper.LIZIZ(absFragment, frameLayout);
    }

    public static final void run$1(ARunnableS84S0300000_28 aRunnableS84S0300000_28) {
        C21607219aV c21607219aV = (C21607219aV) aRunnableS84S0300000_28.l0;
        Drawable drawable = (Drawable) aRunnableS84S0300000_28.l1;
        View view = (View) aRunnableS84S0300000_28.l2;
        if (drawable != null) {
            c21607219aV.b.LJIIJ(R.id.x37).LJIILL(drawable);
        } else {
            c21607219aV.getClass();
        }
        if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZLLL("enable_share_widget_anim_degrade", new AObjectS484S0100000_1(view, 2), new AObjectS487S0100000_4(view, 7));
        } else if (BizDegradeStrategy.LIZ("enable_share_widget_anim_degrade")) {
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        } else {
            view.animate().scaleX(1.02f).scaleY(1.02f).setDuration(150L).withEndAction(new ARunnableS343S0100000_4(view, 8)).start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$0(ARunnableS84S0300000_28 aRunnableS84S0300000_28) {
        PoiCouponRedeemActivity poiCouponRedeemActivity = (PoiCouponRedeemActivity) aRunnableS84S0300000_28.l0;
        View view = (View) aRunnableS84S0300000_28.l1;
        ListenableFuture listenableFuture = (ListenableFuture) aRunnableS84S0300000_28.l2;
        poiCouponRedeemActivity.getClass();
        view.setEnabled(true);
        try {
            CouponRedeemApi.CouponRedeemApiResponse couponRedeemApiResponse = (CouponRedeemApi.CouponRedeemApiResponse) listenableFuture.get();
            if (couponRedeemApiResponse != null) {
                if (couponRedeemApiResponse.statusCode == 0) {
                    if (poiCouponRedeemActivity.d.coupon.couponType != 10) {
                        DmtToast.makePositiveToast(poiCouponRedeemActivity.getApplicationContext(), R.string.__res_0x7f11b67f).show();
                    } else if (!TextUtils.isEmpty(couponRedeemApiResponse.statusMsg)) {
                        DmtToast.makePositiveToast(poiCouponRedeemActivity.getApplicationContext(), couponRedeemApiResponse.statusMsg).show();
                    }
                } else if (!TextUtils.isEmpty(couponRedeemApiResponse.statusMsg)) {
                    DmtToast.makeNegativeToast(poiCouponRedeemActivity.getApplicationContext(), couponRedeemApiResponse.statusMsg).show();
                }
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.poi112", "lam10red4", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (ExecutionException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.poi112", "lam10red4", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            DmtToast.makeNegativeToast(poiCouponRedeemActivity.getApplicationContext(), R.string.__res_0x7f116154).show();
        }
        poiCouponRedeemActivity.X3();
    }

    public ARunnableS84S0300000_28(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
