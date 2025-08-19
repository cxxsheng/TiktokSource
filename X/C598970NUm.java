package X;

import Y.AObjectS123S0300000_14;
import Y.AObjectS71S0200000_14;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import com.bytedance.android.shopping.store.home.preload.data.AIPreloadType;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreDataFutureManager;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreDataManager;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreTabKitAPIDataCacheManager;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.router.ShopHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import io.reactivex.internal.observers.FutureObserver;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598970NUm extends ECShopBasePresenter {
    public final View M0() {
        Integer numValueOf;
        int iIntValue;
        int iIntValue2;
        Integer numValueOf2 = null;
        Context contextPluginContext = PluginResourcesKt.pluginContext(getQContext().context(), true);
        Point pointScreenSize = ECUIExtensionsKt.screenSize(contextPluginContext);
        if (pointScreenSize != null) {
            numValueOf = Integer.valueOf(pointScreenSize.x);
        } else {
            numValueOf = null;
        }
        FrameLayout frameLayout = new FrameLayout(contextPluginContext);
        int iX0 = x0();
        if (numValueOf != null) {
            numValueOf2 = Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((int) ((numValueOf.intValue() * 82.0f) / 375.0f), iX0));
        }
        ImageView imageView = new ImageView(contextPluginContext);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageResource(R.drawable.__res_0x7f085cc2);
        int iIntValue3 = -1;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = -1;
        }
        if (numValueOf2 != null) {
            iIntValue2 = numValueOf2.intValue();
        } else {
            iIntValue2 = iX0;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iIntValue, iIntValue2);
        layoutParams.gravity = 48;
        frameLayout.addView(imageView, layoutParams);
        if (numValueOf != null) {
            iIntValue3 = numValueOf.intValue();
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iIntValue3, iX0);
        layoutParams2.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
        return frameLayout;
    }

    public C598970NUm(Fragment fragment) {
        super(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ColorDrawable colorDrawable;
        int iIntValue;
        FutureObserver<ECStoreHomeTabResponseTabkit> futureObserver;
        Lazy<ECStoreDataManager> lazy = ECStoreDataManager.LIZJ;
        ECStoreDataManager eCStoreDataManagerLIZ = C598980NUn.LIZ();
        ECStoreParam storeParam = d0().f;
        eCStoreDataManagerLIZ.getClass();
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        if (eCStoreDataManagerLIZ.LJFF(0L, storeParam) != null) {
            ECStoreTabKitAPIDataCacheManager eCStoreTabKitAPIDataCacheManagerLIZLLL = eCStoreDataManagerLIZ.LIZLLL();
            String uniqueId = ShopHelper.LIZLLL(storeParam);
            eCStoreTabKitAPIDataCacheManagerLIZLLL.getClass();
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Triple<ECStoreHomeTabResponseTabkit, Long, ShopAPIPreloadConfig> triple = eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZLLL.get(uniqueId);
            if (triple != null) {
                storeParam.setApiPreloadType(triple.getThird().getPreloadType());
                if (!ECStoreTabKitAPIDataCacheManager.LIZ(triple.getSecond().longValue(), triple.getThird())) {
                    ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                    if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
                        ECLocalError.i$default(ECLocalError.INSTANCE, "EC_STORE_TAB_KIT_API_DATA_CACHE_MANAGER_TOAST", "preload tab success | ai | valid", null, null, 12, null);
                    }
                    storeParam.setTabAIPreloadType(AIPreloadType.AI_PRELOAD_SUCCESS);
                    if (triple.getFirst() != null) {
                        return;
                    }
                } else {
                    ECAppInfoService eCAppInfoService2 = ECAppInfoService.INSTANCE;
                    if (eCAppInfoService2.isDebug() || eCAppInfoService2.isLocalTest()) {
                        ECLocalError.i$default(ECLocalError.INSTANCE, "EC_STORE_TAB_KIT_API_DATA_CACHE_MANAGER_TOAST", "preload tab success | ai | invalid", null, null, 12, null);
                    }
                    storeParam.setTabAIPreloadType(AIPreloadType.AI_PRELOAD_EXPIRED);
                    eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZLLL.remove(uniqueId);
                }
            }
            if (eCStoreDataManagerLIZ.LJ().LIZIZ(storeParam)) {
                ECStoreDataFutureManager eCStoreDataFutureManagerLJ = eCStoreDataManagerLIZ.LJ();
                synchronized (eCStoreDataFutureManagerLJ.LJI) {
                    futureObserver = eCStoreDataFutureManagerLJ.LJFF;
                }
                if (futureObserver != null) {
                    try {
                        if (futureObserver.get(0L, TimeUnit.MILLISECONDS) != null) {
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre1.dat.ecs110", "gsaf", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        boolean zE0 = e0();
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.g___res_0x7f0a32d4).view();
        if (zE0) {
            colorDrawable = null;
        } else {
            colorDrawable = new ColorDrawable(-1);
        }
        C363000E4x.LJ(viewGroup, colorDrawable);
        if (zE0) {
            iIntValue = ((Number) this.n.getValue()).intValue();
        } else {
            iIntValue = 0;
        }
        viewGroup.setPadding(0, iIntValue, 0, 0);
        LazyStatusView lazyStatusView = new LazyStatusView(PluginResourcesKt.pluginContext(getQContext().context(), true), null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lazyStatusView, layoutParams);
        if (zE0) {
            lazyStatusView.setBackground(new ColorDrawable(-1));
            C363000E4x.LJII(lazyStatusView, true, 12.0f, 12.0f, 0.0f, 0.0f);
        }
        viewGroup.addView(lazyStatusView);
        C0NMI c0nmi = C0NMI.LIZ;
        C0NMH c0nmh = C0NMH.LIZ;
        lazyStatusView.setCreators(MapsKt__MapsKt.mapOf(TuplesKt.to(c0nmi, new C0NLQ(4, new ALambdaS838S0100000_7(this, 1023), new ALambdaS891S0100000_7(this, 486))), TuplesKt.to(c0nmh, new C0NLQ(6, new ALambdaS532S0200000_7(this, lazyStatusView, 203), null))));
        lazyStatusView.LIZIZ(c0nmi);
        d0().k.LIZIZ(i0(), new AObjectS123S0300000_14(lazyStatusView, this, viewGroup, 0), false);
        d0().p.LIZIZ(i0(), new AObjectS71S0200000_14(this, viewGroup, 9), false);
        Context contextPluginContext = PluginResourcesKt.pluginContext(getQContext().context(), true);
        ViewGroup viewGroup2 = (ViewGroup) getQuery().find(R.id.g_h).view();
        viewGroup2.setVisibility(0);
        LazyStatusView lazyStatusView2 = new LazyStatusView(contextPluginContext, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lazyStatusView2, new FrameLayout.LayoutParams(-1, -1));
        viewGroup2.addView(lazyStatusView2);
        lazyStatusView2.setCreators(MapsKt__MapsKt.mapOf(TuplesKt.to(c0nmi, new C0NLQ(6, new ALambdaS539S0200000_14(this, contextPluginContext, 93), null)), TuplesKt.to(c0nmh, new C0NLQ(6, new ALambdaS532S0200000_7(this, lazyStatusView2, 204), null))));
        View viewM0 = M0();
        ((ViewGroup) getQuery().find(R.id.g_x_res_0x7f0a32c6).view()).addView(viewM0);
        lazyStatusView2.LIZIZ(c0nmi);
        d0().l.LIZIZ(i0(), new AObjectS71S0200000_14(viewM0, lazyStatusView2, 10), false);
    }
}
