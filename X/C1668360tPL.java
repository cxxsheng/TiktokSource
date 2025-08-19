package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0tPL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1668360tPL extends C1348700l5l {
    public C10XR u;
    public RunnableC1666990tN8 v;
    public boolean w;

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        EventBusWrapper.unregister(this);
        RunnableC1666990tN8 runnableC1666990tN8 = this.v;
        if (runnableC1666990tN8 != null) {
            Worker.cancelMain(runnableC1666990tN8);
            this.v = null;
        }
        C10XR c10xr = this.u;
        if (c10xr != null) {
            Intrinsics.checkNotNull(c10xr);
            c10xr.LJIIJ();
            this.u = null;
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).V0.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.0t34
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    C1668360tPL c1668360tPL = this.a;
                    RunnableC1666990tN8 runnableC1666990tN8 = c1668360tPL.v;
                    if (runnableC1666990tN8 != null) {
                        Worker.cancelMain(runnableC1666990tN8);
                        c1668360tPL.v = null;
                        return;
                    }
                    C10XR c10xr = c1668360tPL.u;
                    if (c10xr == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(c10xr);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
                    c1668360tPL.u = null;
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0tN8, java.lang.Runnable] */
    @Subscribe
    public final void onFollowStatusEvent(FollowStatus followStatus) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        C1025120cfr c1025120cfr = this.g.feedItemFragment;
        QContext qContext = getQContext();
        Intrinsics.checkNotNull(c1025120cfr);
        qContext.vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        if (TextUtils.equals(followStatus.getUserId(), this.h.getAuthorUid()) && followStatus.getFollowFrom() == 13 && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.h)) != null && awemeRawAdLIZIZ.isHardAd() && followStatus.isFollowSuccess()) {
            if ((awemeRawAdLIZIZ.getFollowLibraId() == 2 || awemeRawAdLIZIZ.getFollowLibraId() == 4) && !TextUtils.isEmpty(awemeRawAdLIZIZ.getFollowNotice())) {
                if (followStatus.getFollowStatus() == 1 || followStatus.getFollowStatus() == 2) {
                    final String followNotice = awemeRawAdLIZIZ.getFollowNotice();
                    final Context context = getQContext().context();
                    final View viewLJJIJIL = getQuery().LJJIJIL();
                    ?? r0 = new Runnable() { // from class: X.0tN8
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v5, types: [X.0tRa, android.view.View$OnLayoutChangeListener] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJIJIL, R.id._3zu_res_0x7f0ac26f);
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                            if (iArr[0] >= 0 && iArr[1] >= 0) {
                                DmtTextView dmtTextView = new DmtTextView(context);
                                dmtTextView.setTextColor(-1);
                                dmtTextView.setText(followNotice);
                                dmtTextView.setTextSize(13.0f);
                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                                layoutParams.setMargins(0, -5, 0, 0);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
                                C10XR c10xr = this.u;
                                if (c10xr != null) {
                                    c10xr.LJIIJ();
                                }
                                Activity activity = (Activity) context;
                                Intrinsics.checkNotNull(activity);
                                C1668590tPi c1668590tPi = new C1668590tPi(activity);
                                c1668590tPi.LJIIIIZZ = false;
                                c1668590tPi.LJIIIZ = dmtTextView;
                                c1668590tPi.LIZIZ = UIUtils.dip2Px(context, 2.0f);
                                c1668590tPi.LJI = (int) UIUtils.dip2Px(context, -1.5f);
                                c1668590tPi.LJII = PageSessionHandleDelay.DEFAULT;
                                c1668590tPi.LJIJI = false;
                                c1668590tPi.LJ = false;
                                c1668590tPi.LJJ = false;
                                c1668590tPi.LJJIFFI = UnitUtils.dp2px(8.0d);
                                final C10XR c10xr2 = new C10XR(c1668590tPi);
                                c10xr2.LJJIIJZLJL = new InterfaceC1669760tRb() { // from class: X.0tMw
                                    @Override // X.InterfaceC1669760tRb
                                    public final Object get() {
                                        int[] iArr2 = new int[2];
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr2);
                                        return new Point(iArr2[0], iArr2[1]);
                                    }
                                };
                                final ?? r1 = new View.OnLayoutChangeListener() { // from class: X.0tRa
                                    @Override // android.view.View.OnLayoutChangeListener
                                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                        Rect rect = new Rect();
                                        C10XR c10xr3 = c10xr2;
                                        View parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                        Intrinsics.checkNotNull(parent);
                                        c10xr3.getClass();
                                        Intrinsics.checkNotNullParameter(parent, "parent");
                                        int[] iArr2 = new int[2];
                                        InterfaceC1669760tRb<Point> interfaceC1669760tRb = c10xr3.LJJIIJZLJL;
                                        if (interfaceC1669760tRb != null && Build.VERSION.SDK_INT >= 24) {
                                            Point point = interfaceC1669760tRb.get();
                                            Intrinsics.checkNotNull(point);
                                            iArr2[0] = point.x;
                                            iArr2[1] = point.y;
                                        } else {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(parent, iArr2);
                                        }
                                        int measuredHeight = (parent.getMeasuredHeight() - c10xr3.LJFF()) / 2;
                                        rect.left = (iArr2[0] + c10xr3.LJIIIIZZ) - c10xr3.LJI();
                                        rect.right = iArr2[0] + c10xr3.LJIIIIZZ;
                                        rect.top = iArr2[1] + c10xr3.LJIIIZ + measuredHeight + ((int) UIUtils.dip2Px(c10xr3.LJJI, 1.3f));
                                        rect.bottom = (((iArr2[1] + c10xr3.LJIIIZ) + parent.getHeight()) - measuredHeight) - ((int) UIUtils.dip2Px(c10xr3.LJJI, 1.3f));
                                        c10xr2.update(rect.left, rect.top, rect.width(), rect.height());
                                    }
                                };
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(r1);
                                c10xr2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0tN9
                                    @Override // android.widget.PopupWindow.OnDismissListener
                                    public final void onDismiss() {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.removeOnLayoutChangeListener(r1);
                                    }
                                });
                                this.u = c10xr2;
                                c10xr2.LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 3, true);
                            }
                        }
                    };
                    this.v = r0;
                    Worker.postMain(r0);
                }
            }
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        EventBusWrapper.register(this);
        if (view != null) {
            if (SplashAdServices.LIZIZ().LIZIZ(view, this.h)) {
                this.w = true;
            } else {
                if (!this.w) {
                    return;
                }
                SplashAdServices.LIZIZ().LIZLLL(view);
            }
        }
    }
}
