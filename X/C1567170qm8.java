package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bullet.BulletHostProxy;
import com.ss.android.ugc.aweme.bullet.api.IBulletHostProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseTabFragment;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qm8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567170qm8 extends AbstractC19292410Sx<C1567220qmD> {
    public final EnterpriseTabFragment c;
    public final boolean d;
    public IRifleContainerViewHandler e;
    public IKitViewService f;

    @Override // X.AbstractC19292410Sx
    public final void LLLLL() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 1;
    }

    @Override // X.AbstractC19292410Sx
    public final void LLLLJI() {
        IRifleContainerViewHandler iRifleContainerViewHandler = this.e;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.release();
        }
    }

    @Override // X.AbstractC19292410Sx
    public final String LLLLIL() {
        IRifleContainerViewHandler iRifleContainerViewHandler = this.e;
        if (iRifleContainerViewHandler != null) {
            return iRifleContainerViewHandler.getContainerId();
        }
        return null;
    }

    @Override // X.AbstractC19292410Sx
    public final void onPause() {
        IRifleContainerViewHandler iRifleContainerViewHandler = this.e;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.onEvent("viewDisappeared", null);
        }
    }

    @Override // X.AbstractC19292410Sx
    public final void onResume() {
        IRifleContainerViewHandler iRifleContainerViewHandler = this.e;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.onEvent("viewAppeared", null);
        }
    }

    public C1567170qm8(EnterpriseTabFragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = fragment;
        this.d = z;
    }

    @Override // X.AbstractC19292410Sx
    public final void LLLLLIL(String str, JSONObject jSONObject) throws JSONException {
        IRifleContainerViewHandler iRifleContainerViewHandler = this.e;
        if (iRifleContainerViewHandler != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("eventName", "clickEnterpriseAppointmentServiceButton");
            jSONObject2.put("data", (Object) null);
            iRifleContainerViewHandler.onEvent("notification", jSONObject2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1567220qmD(new FrameLayout(parent.getContext()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        int dimension;
        float currentFontScale;
        C1509990pHu c1509990pHu;
        C1542540q8P c1542540q8P;
        FragmentActivity activity;
        LiveData<C0XZ2> liveDataLJJI;
        C0XZ2 value;
        int i2;
        AwemeRawAd awemeRawAdLIZIZ;
        String downloadUrl;
        Object creativeId;
        String string;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        final C1567220qmD holder = (C1567220qmD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ApplicationUtil applicationUtil = ApplicationUtil.INSTANCE;
        final int fullScreenHeight = ((ScreenUtils.getFullScreenHeight(applicationUtil.getApplication()) - ScreenUtils.getStatusBarHeight()) - ((int) applicationUtil.getApplication().getResources().getDimension(R.dimen.uikit_default_title_bar_height))) - UnitUtils.dp2px(40.0d);
        if (this.d) {
            fullScreenHeight -= (int) applicationUtil.getApplication().getResources().getDimension(R.dimen.__res_0x7f07070d);
        }
        String str2 = this.a;
        if (str2 != null) {
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(str2, new ContainerViewStrategy() { // from class: X.0qmA
                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final boolean needAutoReleaseWhenDetached() {
                    return false;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup getContainerView() {
                    return holder.a;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                public final Context getContext() {
                    return holder.a.getContext();
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup.LayoutParams getLayoutParams() {
                    return new FrameLayout.LayoutParams(ScreenUtils.getScreenWidth(holder.a.getContext()), fullScreenHeight);
                }
            });
            rifleLoaderBuilderWith.LIZIZ = true;
            EnterpriseTabFragment enterpriseTabFragment = this.c;
            enterpriseTabFragment.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("extra_ad_type", C1084570eDk.LIZ(enterpriseTabFragment.o));
            AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx = enterpriseTabFragment.f11888m;
            String str3 = "";
            if (abstractC19292410Sx == null || (str = abstractC19292410Sx.a) == null) {
                str = "";
            }
            linkedHashMap.put("url", str);
            Aweme aweme = enterpriseTabFragment.o;
            int i3 = 0;
            if (aweme != null && aweme.isAd()) {
                Aweme aweme2 = enterpriseTabFragment.o;
                if (aweme2 == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (creativeId = awemeRawAdLIZIZ4.getCreativeId()) == null) {
                    creativeId = "";
                }
                linkedHashMap.put("cid", creativeId);
                Aweme aweme3 = enterpriseTabFragment.o;
                if (aweme3 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || (string = Integer.valueOf(awemeRawAdLIZIZ3.getSystemOrigin()).toString()) == null) {
                    string = "";
                }
                linkedHashMap.put("ad_type", string);
                Aweme aweme4 = enterpriseTabFragment.o;
                if (aweme4 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || (logExtra = awemeRawAdLIZIZ2.getLogExtra()) == null) {
                    logExtra = "";
                }
                linkedHashMap.put("log_extra", logExtra);
            }
            Aweme aweme5 = enterpriseTabFragment.o;
            if (aweme5 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && (downloadUrl = awemeRawAdLIZIZ.getDownloadUrl()) != null) {
                str3 = downloadUrl;
            }
            linkedHashMap.put("download_url", str3);
            int fullScreenHeight2 = ((ScreenUtils.getFullScreenHeight(applicationUtil.getApplication()) - ScreenUtils.getStatusBarHeight()) - ((int) applicationUtil.getApplication().getResources().getDimension(R.dimen.uikit_default_title_bar_height))) - UnitUtils.dp2px(40.0d);
            if (enterpriseTabFragment.p) {
                dimension = (int) applicationUtil.getApplication().getResources().getDimension(R.dimen.__res_0x7f07070d);
            } else {
                dimension = 0;
            }
            linkedHashMap.put("mpStickyHeight", Integer.valueOf(UIUtils.px2dip(enterpriseTabFragment.getActivity(), (fullScreenHeight2 - dimension) - ScreenUtils.getNavigationBarHeight(enterpriseTabFragment.getActivity()))));
            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
            if (iLargeFontModeServiceLIZ != null) {
                currentFontScale = iLargeFontModeServiceLIZ.getCurrentFontScale();
            } else {
                currentFontScale = 1.0f;
            }
            linkedHashMap.put("font_scale", String.valueOf(currentFontScale));
            rifleLoaderBuilderWith.lynxGlobalPropsMap(linkedHashMap);
            IBulletHostProxy iBulletHostProxyLIZ = BulletHostProxy.LIZ();
            IRifleContainerViewHandler iRifleContainerViewHandler = null;
            if (iBulletHostProxyLIZ == null) {
                c1509990pHu = null;
            } else {
                c1509990pHu = new C1509990pHu(iBulletHostProxyLIZ);
            }
            rifleLoaderBuilderWith.bridgeMethodProvider(c1509990pHu);
            rifleLoaderBuilderWith.loadingViewSetter(new ILoadingViewSetter() { // from class: X.0qR1
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final int getGravity() {
                    return 1;
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final void onWebProgressUpdate(WebView webView, int i4) {
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final void onLoadStart() {
                    ILoadingViewSetter.DefaultImpls.onLoadStart(this);
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final FrameLayout.LayoutParams getLayoutParams() {
                    return ILoadingViewSetter.DefaultImpls.getLayoutParams(this);
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final int[] getMargin() {
                    return new int[]{DimensUtilKt.getDp(0), DimensUtilKt.getDp(80), DimensUtilKt.getDp(0), DimensUtilKt.getDp(0)};
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final View getLoadingView(Context context) {
                    return ILoadingViewSetter.DefaultImpls.getLoadingView(this, context);
                }
            });
            IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
            if (iAdHybridServiceLIZ != null && iAdHybridServiceLIZ.getDepend() != null) {
                c1542540q8P = new C1542540q8P();
            } else {
                c1542540q8P = null;
            }
            rifleLoaderBuilderWith.resourceLoaderDepend(c1542540q8P);
            rifleLoaderBuilderWith.LJJIJL = Intrinsics.areEqual(Uri.parse(str2).getQueryParameter("show_loading"), ProfileManager.VERSION);
            rifleLoaderBuilderWith.uriLoadDelegate(new IBulletLifeCycle.Base() { // from class: X.0qmB
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    this.a.f = iKitViewService;
                }
            });
            Bundle bundle = new Bundle();
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate.LJI(this.c) && (activity = this.c.getActivity()) != null && (liveDataLJJI = iPadMultiScreenDelegate.LJJI(activity)) != null && (value = liveDataLJJI.getValue()) != null && (i2 = value.LIZ) > 0 && i2 < value.LIZIZ) {
                i3 = i2;
            }
            bundle.putInt("split_width", i3);
            rifleLoaderBuilderWith.params(bundle);
            IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
            if (iRifleContainerHandlerLoad instanceof IRifleContainerViewHandler) {
                iRifleContainerViewHandler = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
            }
            this.e = iRifleContainerViewHandler;
        }
    }
}
