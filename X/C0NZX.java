package X;

import Y.AObjectS152S0100000_14;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.store.common.param.StoreAccountParam;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NZX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NZX extends ECShopBasePresenter implements View.OnClickListener {
    public ViewGroup r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public LottieAnimationView f1859t;
    public ViewGroup u;
    public ValueAnimator v;
    public final AObjectS152S0100000_14 w;

    public final void R0() {
        boolean z;
        float fFloatValue;
        C598120NRf c598120NRf = d0().W;
        if (c598120NRf != null && c598120NRf.LJII()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !f0()) {
            Float value = d0().y1.getValue();
            if (value != null) {
                fFloatValue = value.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(fFloatValue, 0.0f), 1.0f);
            if (fCoerceAtMost < 0.75f) {
                ViewGroup viewGroup = this.r;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                    return;
                }
                return;
            }
            ViewGroup viewGroup2 = this.r;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            ViewGroup viewGroup3 = this.r;
            if (viewGroup3 != null) {
                viewGroup3.setAlpha((fCoerceAtMost - 0.75f) * 4.0f);
            }
            ViewGroup viewGroup4 = this.r;
            if (viewGroup4 != null) {
                viewGroup4.requestLayout();
            }
            ViewGroup viewGroup5 = this.u;
            if (viewGroup5 != null) {
                viewGroup5.setAlpha(0.0f);
            }
            ValueAnimator valueAnimator = this.v;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (fCoerceAtMost != 1.0f) {
                return;
            }
            ViewGroup viewGroup6 = this.r;
            if (viewGroup6 != null) {
                viewGroup6.setAlpha(1.0f);
            }
            ValueAnimator valueAnimator2 = this.v;
            if (valueAnimator2 == null) {
                return;
            }
            valueAnimator2.start();
            return;
        }
        ViewGroup viewGroup7 = this.r;
        if (viewGroup7 != null) {
            viewGroup7.setVisibility(8);
        }
    }

    public C0NZX(Fragment fragment) {
        super(fragment);
        this.w = new AObjectS152S0100000_14(this, 204);
    }

    public final void Q0(boolean z) {
        LottieAnimationView lottieAnimationView;
        if (z) {
            LottieAnimationView lottieAnimationView2 = this.f1859t;
            if (lottieAnimationView2 != null && lottieAnimationView2.getVisibility() == 0 && (lottieAnimationView = this.f1859t) != null) {
                lottieAnimationView.playAnimation();
                return;
            }
            return;
        }
        ViewGroup viewGroup = this.u;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            M0(this, view);
        } else {
            OperateMonitor.onClick(view, C0NZX.class.getName());
            M0(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.r = (ViewGroup) getQuery().find(R.id.g_o).view();
        this.s = (ViewGroup) C0NMO.LIZ(getQuery().find(R.id.g9s));
        this.f1859t = (LottieAnimationView) C0NMO.LIZ(getQuery().find(R.id.g9q));
        this.u = (ViewGroup) C0NMO.LIZ(getQuery().find(R.id.g9n));
        ViewGroup viewGroup = this.r;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 203), false);
        d0().f7284J.LIZIZ(i0(), this.w, false);
    }

    public static void M0(C0NZX c0nzx, View view) {
        C0NZY c0nzy;
        C0NZY c0nzy2;
        String shopId;
        String userId;
        String storeSourceMethod;
        String storeGroupType;
        String storeSourcePage;
        Integer followStatus;
        StoreAccountParam storeAccountParam;
        String storeHomePageUrl;
        C0NXQ value;
        C599710NXi c599710NXi;
        c0nzx.getClass();
        String simpleName = null;
        if (view != null && !C362780E4b.LIZ(view.getId()) && (!c0nzx.e0() || c0nzx.getView().getAlpha() > 0.2f)) {
            int id = view.getId();
            if (id == R.id.g30) {
                ECStoreViewModel eventReporter = c0nzx.d0();
                View v = c0nzx.getView();
                ECStoreViewModel storeViewModel = c0nzx.d0();
                Context context = c0nzx.getQContext().context();
                Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("position", "fold"));
                Intrinsics.checkNotNullParameter(eventReporter, "eventReporter");
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
                Intrinsics.checkNotNullParameter(context, "context");
                C602430NdG<C0NXQ> c602430NdG = storeViewModel.f7288m;
                if (c602430NdG != null && (value = c602430NdG.getValue()) != null && (c599710NXi = value.LIZJ) != null && c599710NXi.LIZLLL) {
                    C600590NaI.LIZ(eventReporter, v, storeViewModel, context, mapMapOf);
                } else {
                    ECStoreParam eCStoreParam = storeViewModel.f;
                    if (eCStoreParam != null && (storeHomePageUrl = eCStoreParam.getStoreHomePageUrl()) != null) {
                        ECRouterService.INSTANCE.openSchema(context, storeHomePageUrl);
                    }
                    Pair<String, ? extends Object>[] pairArr = new Pair[6];
                    ECStoreParam eCStoreParam2 = storeViewModel.f;
                    if (eCStoreParam2 != null) {
                        shopId = eCStoreParam2.getShopId();
                    } else {
                        shopId = null;
                    }
                    pairArr[0] = TuplesKt.to("shop_id", shopId);
                    ECStoreParam eCStoreParam3 = storeViewModel.f;
                    if (eCStoreParam3 != null && (storeAccountParam = eCStoreParam3.getStoreAccountParam()) != null) {
                        userId = storeAccountParam.getUserId();
                    } else {
                        userId = null;
                    }
                    pairArr[1] = TuplesKt.to("author_id", userId);
                    ECStoreParam eCStoreParam4 = storeViewModel.f;
                    if (eCStoreParam4 != null) {
                        storeSourceMethod = eCStoreParam4.getStoreSourceMethod();
                    } else {
                        storeSourceMethod = null;
                    }
                    pairArr[2] = TuplesKt.to("store_source_method", storeSourceMethod);
                    ECStoreParam eCStoreParam5 = storeViewModel.f;
                    if (eCStoreParam5 != null) {
                        storeGroupType = eCStoreParam5.getStoreGroupType();
                    } else {
                        storeGroupType = null;
                    }
                    pairArr[3] = TuplesKt.to("store_group_type", storeGroupType);
                    ECStoreParam eCStoreParam6 = storeViewModel.f;
                    if (eCStoreParam6 != null) {
                        storeSourcePage = eCStoreParam6.getStoreSourcePage();
                    } else {
                        storeSourcePage = null;
                    }
                    pairArr[4] = TuplesKt.to("store_source_page", storeSourcePage);
                    ECStoreParam eCStoreParam7 = storeViewModel.f;
                    if (eCStoreParam7 != null) {
                        followStatus = eCStoreParam7.getFollowStatus();
                    } else {
                        followStatus = null;
                    }
                    pairArr[5] = TuplesKt.to("follow_status", String.valueOf(followStatus));
                    eventReporter.doAnyEventAction("store_bind_author_click", mapMapOf, pairArr);
                    C600590NaI.LIZIZ(eventReporter, storeViewModel, "103", mapMapOf);
                }
            } else if (id == R.id.g9s) {
                ECStoreViewModel eCStoreViewModelD0 = c0nzx.d0();
                if (eCStoreViewModelD0 != null && (c0nzy2 = eCStoreViewModelD0.I) != null) {
                    c0nzy2.LIZ("", "fold");
                }
            } else if (id == R.id.g9n) {
                ECStoreViewModel eCStoreViewModelD02 = c0nzx.d0();
                if (eCStoreViewModelD02 != null && (c0nzy = eCStoreViewModelD02.I) != null) {
                    c0nzy.LIZ("", "fold");
                }
            } else {
                C600590NaI.LIZ(c0nzx.d0(), c0nzx.getView(), c0nzx.d0(), c0nzx.getQContext().context(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("position", "fold")));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0nzx.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopTopBarInfoPresenter", "com_bytedance_android_shopping_store_home_presenter_ECShopTopBarInfoPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
