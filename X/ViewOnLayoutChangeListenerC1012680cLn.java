package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.discover.helper.ViewPagerSwitchHelper;
import com.ss.android.ugc.aweme.discover.widget.BannerViewPager;
import com.ss.android.ugc.aweme.discover.widget.IndicatorView;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import defpackage.v2;

/* renamed from: X.0cLn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class ViewOnLayoutChangeListenerC1012680cLn extends FrameLayout implements InterfaceC290920BLr, InterfaceC993950bra, IAccountService.ILoginOrLogoutListener, View.OnLayoutChangeListener {
    public C1012690cLo a;
    public C782210UfY b;
    public final ViewPagerSwitchHelper c;
    public C993940brZ d;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public String getListenerTag() {
        return "NearByHeadView";
    }

    @Override // X.InterfaceC993950bra
    public final void i20(Exception exc) {
    }

    @Override // X.InterfaceC993950bra
    public final void nQ(NearbySettingResponse nearbySettingResponse, C993750brG c993750brG) {
    }

    public void setSwitchCityBackground(UrlModel urlModel) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1012690cLo c1012690cLo = this.a;
        c1012690cLo.LJI = true;
        c1012690cLo.LIZIZ(true);
        LIZIZ(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1012690cLo c1012690cLo = this.a;
        c1012690cLo.LJI = false;
        c1012690cLo.LIZIZ(false);
        LIZIZ(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0066 A[PHI: r6 r7
      0x0066: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:20:0x0063, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:20:0x0063, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r21 = this;
            r2 = r21
            X.0brZ r0 = r2.d
            if (r0 != 0) goto L1a
            X.0brZ r0 = new X.0brZ
            r0.<init>()
            r2.d = r0
            r0.LJJ(r2)
            X.0brZ r1 = r2.d
            X.0G1p r0 = new X.0G1p
            r0.<init>()
            r1.bindModel(r0)
        L1a:
            java.lang.String r0 = X.C1006140cBF.LJIIJJI()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L70
            java.lang.String r4 = X.C1006140cBF.LIZJ()
        L28:
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LJIIIZ()
            r9 = 0
            if (r0 == 0) goto L6e
            r5 = 1
        L30:
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r1 = X.C1006140cBF.LJIIIZ()
            java.lang.String r0 = ""
            if (r1 != 0) goto L5d
            r6 = r0
        L39:
            r7 = r0
            if (r1 != 0) goto L66
            r8 = 0
        L3d:
            X.0brG r3 = new X.0brG
            r10 = 0
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r19 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_NEARBY
            java.lang.String r20 = ""
            r11 = r9
            r12 = r10
            r13 = r10
            r14 = r9
            r15 = r9
            r16 = r10
            r17 = r9
            r18 = r9
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            X.0brZ r1 = r2.d
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r9] = r3
            r1.sendRequest(r0)
            return
        L5d:
            java.lang.String r6 = r1.getName()
            java.lang.String r7 = r1.roamCityCode
            if (r7 != 0) goto L66
            goto L39
        L66:
            boolean r0 = r1.isL3
            if (r0 == 0) goto L6c
            r8 = 3
            goto L3d
        L6c:
            r8 = 2
            goto L3d
        L6e:
            r5 = 0
            goto L30
        L70:
            java.lang.String r4 = X.C1006140cBF.LJIIJJI()
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnLayoutChangeListenerC1012680cLn.LIZ():void");
    }

    public final void LIZIZ(boolean z) {
        C1012690cLo c1012690cLo = this.a;
        if (c1012690cLo != null) {
            c1012690cLo.LIZIZ(z);
        }
        if (this.c == null) {
            return;
        }
        if (z && !CollectionUtils.isEmpty(null)) {
            throw null;
        }
        this.c.stopAutoSwitch();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.hea5.NearByHeadView", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_head_NearByHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ViewOnLayoutChangeListenerC1012680cLn(Context context) throws Throwable {
        FragmentActivity fragmentActivity;
        super(context);
        C782210UfY c782210UfY = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d26c3, null, false);
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (MainPageExperimentServiceImpl.LJI().LJFF()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.space).getLayoutParams().height = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748) + StatusBarUtils.getStatusBarHeight(getContext());
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.space).getLayoutParams().height = 1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.space).getLayoutParams().height = 1;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.requestLayout();
        this.a = new C1012690cLo((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.od_), context);
        AccountProxyService.get().addLoginOrLogoutListener(this);
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            c782210UfY = (C782210UfY) ViewModelProviders.of(fragmentActivity).get(C782210UfY.class);
        }
        this.b = c782210UfY;
        addOnLayoutChangeListener(this);
    }

    public void setNearbyBannerData(C2003607mJ c2003607mJ) throws Resources.NotFoundException {
        final C1012690cLo c1012690cLo = this.a;
        if (c1012690cLo != null) {
            if (c2003607mJ != null && c2003607mJ.LIZ() != null && !c2003607mJ.LIZ().isEmpty()) {
                if (c1012690cLo.LIZIZ == null) {
                    View viewInflate = c1012690cLo.LIZ.inflate();
                    c1012690cLo.LIZIZ = viewInflate;
                    c1012690cLo.LIZJ = (BannerViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.viewpager);
                    IndicatorView indicatorView = (IndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1012690cLo.LIZIZ, R.id.gag);
                    c1012690cLo.LIZLLL = indicatorView;
                    ViewCompat.setLayoutDirection(indicatorView, 0);
                    c1012690cLo.LJ = new ViewPagerSwitchHelper(c1012690cLo.LIZJ);
                }
                c1012690cLo.LJFF = c2003607mJ.LIZ();
                c1012690cLo.LIZIZ.setVisibility(0);
                Context context = c1012690cLo.LJII;
                C1012840cM3 c1012840cM3 = new C1012840cM3(context, LayoutInflater.from(context));
                IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
                c1012690cLo.LJFF.size();
                C1ASF c1asfLJJIJIIJIL = iPoiCreateInstanceServiceLJJJJIZL.LJJIJIIJIL(c1012840cM3);
                if (c1asfLJJIJIIJIL != null) {
                    c1012690cLo.LIZJ.setAdapter(c1asfLJJIJIIJIL);
                    c1012690cLo.LJ.setRealCount(c1012690cLo.LJFF.size());
                    c1012840cM3.a = c1012690cLo.LJFF;
                    c1012840cM3.notifyDataSetChanged();
                    c1012690cLo.LIZLLL.setUpViewPager(c1012690cLo.LIZJ);
                    if (c1012690cLo.LJFF.size() > 1) {
                        c1012690cLo.LIZLLL.setVisibility(0);
                        c1012690cLo.LJ.startAutoSwitch();
                    } else {
                        c1012690cLo.LIZLLL.setVisibility(8);
                        c1012690cLo.LJ.stopAutoSwitch();
                    }
                    C1012690cLo.LIZ(c1012690cLo.LJFF.get(0));
                    c1012690cLo.LIZJ.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0cLq
                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrollStateChanged(int i) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrolled(int i, float f, int i2) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageSelected(int i) {
                            C1012690cLo.LIZ(c1012690cLo.LJFF.get(i % c1012690cLo.LJFF.size()));
                        }
                    });
                }
            } else {
                View view = c1012690cLo.LIZIZ;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
            View view2 = this.a.LIZIZ;
            if (view2 != null) {
                view2.getVisibility();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                LIZ();
                Keva.getRepo("nearby_collection").storeBoolean("is_entered_collection_at_this_start", false);
                return;
            }
            return;
        }
        Keva.getRepo("nearby_collection").storeBoolean("need_force_show_dot", true);
        LIZ();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C782210UfY c782210UfY = this.b;
        if (c782210UfY != null) {
            c782210UfY.a.setValue(Integer.valueOf(i4 - i2));
        }
    }
}
