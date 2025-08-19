package Y;

import X.AbstractC1654680t3H;
import X.AbstractC1654690t3I;
import X.C01BE;
import X.C10XR;
import X.C10ZV;
import X.C1301950jsM;
import X.C1654720t3L;
import X.C1666750tMk;
import X.C1666780tMn;
import X.C1668590tPi;
import X.C19853012fF;
import X.C21629519e6;
import X.InterfaceC1666790tMo;
import X.InterfaceC1668730tPw;
import X.InterfaceC1680870tjW;
import X.RunnableC1670410tSe;
import Y.ACallableS62S0300000_33;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class ARunnableS165S0200000_33 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$10(ARunnableS165S0200000_33 aRunnableS165S0200000_33) {
        super/*com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData*/.setValue(aRunnableS165S0200000_33.l1);
    }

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
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS165S0200000_33 aRunnableS165S0200000_33) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aRunnableS165S0200000_33.l0;
        videoViewHolder.H2.LLII((Aweme) aRunnableS165S0200000_33.l1);
    }

    public static final void run$1(ARunnableS165S0200000_33 aRunnableS165S0200000_33) {
        QArchLiveData qArchLiveData = (QArchLiveData) aRunnableS165S0200000_33.l0;
        Object obj = aRunnableS165S0200000_33.l1;
        TransmitHandler transmitHandler = QArchLiveData.d;
        qArchLiveData.setValue(obj);
    }

    public static final void run$2(ARunnableS165S0200000_33 aRunnableS165S0200000_33) {
        QArchLiveData qArchLiveData = (QArchLiveData) aRunnableS165S0200000_33.l0;
        Object obj = aRunnableS165S0200000_33.l1;
        TransmitHandler transmitHandler = QArchLiveData.d;
        qArchLiveData.setValue(obj);
    }

    public static final void run$5(ARunnableS165S0200000_33 aRunnableS165S0200000_33) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) aRunnableS165S0200000_33.l0;
        ((ArrayList) verticalViewPager.A4).add((InterfaceC1680870tjW) aRunnableS165S0200000_33.l1);
    }

    public static final void run$6(ARunnableS165S0200000_33 aRunnableS165S0200000_33) {
        ((AbstractC1654680t3H) aRunnableS165S0200000_33.l0).LIZ((FeedPlayBaseParam) aRunnableS165S0200000_33.l1);
    }

    public static final void run$7(ARunnableS165S0200000_33 aRunnableS165S0200000_33) {
        ((AbstractC1654690t3I) aRunnableS165S0200000_33.l0).LIZ(aRunnableS165S0200000_33.l1);
    }

    public static final void run$3(ARunnableS165S0200000_33 aRunnableS165S0200000_33) {
        QArchLiveData qArchLiveData = (QArchLiveData) aRunnableS165S0200000_33.l0;
        Object obj = aRunnableS165S0200000_33.l1;
        TransmitHandler transmitHandler = QArchLiveData.d;
        qArchLiveData.getClass();
        C19853012fF.LIZLLL(new AObjectS338S0200000_33(obj, qArchLiveData, 4), QArchLiveData.f);
    }

    public static final void run$8(ARunnableS165S0200000_33 aRunnableS165S0200000_33) {
        C1666780tMn c1666780tMn = (C1666780tMn) aRunnableS165S0200000_33.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aRunnableS165S0200000_33.l1;
        if (c1666780tMn.isViewValid()) {
            InterfaceC1668730tPw interfaceC1668730tPw = videoItemParams.commerceDelegate;
            if (interfaceC1668730tPw != null) {
                interfaceC1668730tPw.LIZJ();
            }
            InterfaceC1666790tMo interfaceC1666790tMo = videoItemParams.commonVideoDelegate;
            if (interfaceC1666790tMo != null) {
                interfaceC1666790tMo.LIZJ();
            }
        }
    }

    public static final void run$4(ARunnableS165S0200000_33 aRunnableS165S0200000_33) {
        C10ZV c10zv = (C10ZV) aRunnableS165S0200000_33.l0;
        Keva keva = (Keva) aRunnableS165S0200000_33.l1;
        if (c10zv.LJIILIIL() != null) {
            if (c10zv.k.getVisibility() == 0 && c10zv.I == null) {
                C1668590tPi c1668590tPi = new C1668590tPi(c10zv.LJIILIIL());
                c1668590tPi.LJIIL = 12.0f;
                c1668590tPi.LJIJ = 8.0f;
                c1668590tPi.LJIIJJI = R.string.__res_0x7f11b808;
                c1668590tPi.LJFF = 0;
                C10XR c10xr = new C10XR(c1668590tPi);
                c10zv.I = c10xr;
                c10xr.LJIILIIL(c10zv.k, 80, true);
                keva.storeBoolean("vs_show_need_follow_bubble", false);
                return;
            }
            C10XR c10xr2 = c10zv.I;
            if (c10xr2 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr2);
        }
    }

    public static final void run$9(ARunnableS165S0200000_33 aRunnableS165S0200000_33) {
        AwemeStatus status;
        RunnableC1670410tSe runnableC1670410tSe = (RunnableC1670410tSe) aRunnableS165S0200000_33.l0;
        VideoItemParams videoItemParams = (VideoItemParams) aRunnableS165S0200000_33.l1;
        C1666750tMk c1666750tMk = runnableC1670410tSe.b;
        final FeedItemFragmentVM feedItemFragmentVM = c1666750tMk.g;
        final View view = c1666750tMk.view;
        final Context context = c1666750tMk.qContext.context();
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && videoItemParams.LJJJJZ() && (status = aweme.getStatus()) != null && !status.isReviewStatusInReviewing() && !aweme.isStory() && !aweme.isMeteor()) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (!privacyPermissionService.LIZ(aweme) && !privacyPermissionService.LJIIJJI(aweme) && status.getExcludeStatus() == 0 && C1301950jsM.LIZ.LJFF()) {
                final String string = context.getString(R.string.__res_0x7f111a80);
                final Aweme aweme2 = videoItemParams.getAweme();
                videoItemParams.mDataCenter.bl1(null, "show_dou_pop");
                QLiveData<Boolean> qLiveData = feedItemFragmentVM.K;
                Boolean bool = Boolean.TRUE;
                qLiveData.postValue(bool);
                Worker.postMain(new Runnable() { // from class: X.07mi
                    public final /* synthetic */ boolean e = true;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final FeedItemFragmentVM feedItemFragmentVM2 = feedItemFragmentVM;
                        View view2 = view;
                        final Context context2 = context;
                        final String str = string;
                        final boolean z = this.e;
                        final Aweme aweme3 = aweme2;
                        feedItemFragmentVM2.T1.setValue(Boolean.TRUE);
                        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.share_container);
                        Runnable runnable = new Runnable() { // from class: X.0tNE
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i;
                                final View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                FeedItemFragmentVM feedItemFragmentVM3 = feedItemFragmentVM2;
                                Context context3 = context2;
                                String str2 = str;
                                final boolean z2 = z;
                                final Aweme aweme4 = aweme3;
                                if (view3 != null) {
                                    C618970O9k c618970O9k = null;
                                    feedItemFragmentVM3.V1.setValue(null);
                                    C10XR value = feedItemFragmentVM3.b2.getValue();
                                    if (value == null) {
                                        DmtTextView dmtTextView = new DmtTextView(context3);
                                        dmtTextView.setTextColor(-1);
                                        dmtTextView.setText(str2);
                                        dmtTextView.setTextSize(13.0f);
                                        C1668590tPi c1668590tPi = new C1668590tPi((Activity) context3);
                                        c1668590tPi.LJIIIIZZ = false;
                                        c1668590tPi.LJIIIZ = dmtTextView;
                                        if (str2.length() >= 18) {
                                            i = 6000;
                                        } else {
                                            i = 5000;
                                        }
                                        c1668590tPi.LJII = i;
                                        c1668590tPi.LJIJI = false;
                                        c1668590tPi.LJ = false;
                                        c1668590tPi.LJI = (int) UIUtils.dip2Px(context3, 2.0f);
                                        c1668590tPi.LJIILL = new InterfaceC1365760lXH() { // from class: X.0tNI
                                            @Override // X.InterfaceC1365760lXH
                                            public final void bubbleDismiss() {
                                                boolean z3 = z2;
                                                Aweme aweme5 = aweme4;
                                                if (z3) {
                                                    aweme5.setIsFromDouPlusBubbleGuide(false);
                                                }
                                            }
                                        };
                                        value = new C10XR(c1668590tPi);
                                        value.LJJIIJZLJL = new InterfaceC1669760tRb() { // from class: X.0tNG
                                            @Override // X.InterfaceC1669760tRb
                                            public final Object get() {
                                                int[] iArr = new int[2];
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr);
                                                return new Point(iArr[0], iArr[1]);
                                            }
                                        };
                                        feedItemFragmentVM3.b2.setValue(value);
                                    }
                                    C618970O9k c618970O9k2 = value.LJIJI;
                                    if (c618970O9k2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                                    } else {
                                        c618970O9k = c618970O9k2;
                                    }
                                    c618970O9k.setMAdjustHeight(-25);
                                    value.LJIILIIL(view3, 3, true);
                                }
                            }
                        };
                        feedItemFragmentVM2.V1.postValue(runnable);
                        Worker.postMain(runnable);
                    }
                });
                feedItemFragmentVM.f10062J.postValue(bool);
                C1301950jsM.LIZ.LJ();
                return;
            }
        }
        Aweme aweme3 = videoItemParams.getAweme();
        if (ABManager.getInstance().getIntValue(true, "guide_analyse_video_bubble", 31744, 0) != 1 || C21629519e6.LJJIJ(aweme3) || !C01BE.LIZ() || TextUtils.isEmpty(AccountProxyService.userService().getCurUserId()) || Keva.getRepo("keva_video_analyse").getBoolean("video_analyse_bubble_show", false) || !videoItemParams.isFromPostList || !videoItemParams.LJJJJZ() || aweme3 == null || !aweme3.isHaveDashboard() || aweme3.getAuthor() == null || !TextUtils.equals(aweme3.getAuthor().getUid(), AccountProxyService.userService().getCurUserId()) || C1654720t3L.LIZ(feedItemFragmentVM.T1.getValue())) {
            return;
        }
        Worker.postMain(new Runnable() { // from class: X.0tMp
            @Override // java.lang.Runnable
            public final void run() {
                Task.call(new ACallableS62S0300000_33(view, context, feedItemFragmentVM, 1), Task.UI_THREAD_EXECUTOR);
            }
        });
    }

    public ARunnableS165S0200000_33(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
