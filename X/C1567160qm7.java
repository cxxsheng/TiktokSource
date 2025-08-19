package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bullet.BulletHostProxy;
import com.ss.android.ugc.aweme.bullet.api.IBulletHostProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseTabFragment;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qm7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567160qm7 extends AbstractC19292410Sx<C1567220qmD> {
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

    public C1567160qm7(EnterpriseTabFragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = fragment;
        this.d = z;
    }

    @Override // X.AbstractC19292410Sx
    public final void LLLLLIL(String str, JSONObject jSONObject) {
        IRifleContainerViewHandler iRifleContainerViewHandler = this.e;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.onEvent("clickEnterpriseAppointmentServiceButton", null);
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
        float currentFontScale;
        C1509990pHu c1509990pHu;
        final C1567220qmD holder = (C1567220qmD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ApplicationUtil applicationUtil = ApplicationUtil.INSTANCE;
        final int fullScreenHeight = ((ScreenUtils.getFullScreenHeight(applicationUtil.getApplication()) - ScreenUtils.getStatusBarHeight()) - ((int) applicationUtil.getApplication().getResources().getDimension(R.dimen.uikit_default_title_bar_height))) - UnitUtils.dp2px(40.0d);
        if (this.d) {
            fullScreenHeight -= (int) applicationUtil.getApplication().getResources().getDimension(R.dimen.__res_0x7f07070d);
        }
        String str2 = this.a;
        if (str2 != null) {
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(str2, new ContainerViewStrategy() { // from class: X.0qm9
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
                    Context context = holder.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return context;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup.LayoutParams getLayoutParams() {
                    return new FrameLayout.LayoutParams(ScreenUtils.getScreenWidth(holder.a.getContext()), fullScreenHeight);
                }
            });
            rifleLoaderBuilderWith.LIZIZ = true;
            EnterpriseTabFragment enterpriseTabFragment = this.c;
            enterpriseTabFragment.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("extra_ad_type", C1084570eDk.LIZ(enterpriseTabFragment.o));
            AbstractC19292410Sx<? extends RecyclerView.ViewHolder> abstractC19292410Sx = enterpriseTabFragment.f11888m;
            if (abstractC19292410Sx == null || (str = abstractC19292410Sx.a) == null) {
                str = "";
            }
            bundle.putString("url", str);
            Aweme aweme = enterpriseTabFragment.o;
            if (aweme != null && aweme.isAd()) {
                Aweme aweme2 = enterpriseTabFragment.o;
                Intrinsics.checkNotNull(aweme2);
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                Intrinsics.checkNotNull(awemeRawAdLIZIZ);
                Long creativeId = awemeRawAdLIZIZ.getCreativeId();
                if (creativeId == null || creativeId.longValue() != 0) {
                    bundle.putLong("ad_id", C0G0D.LJII(awemeRawAdLIZIZ.getCreativeId()));
                    bundle.putString("ad_type", awemeRawAdLIZIZ.getType());
                    bundle.putInt("ad_system_origin", awemeRawAdLIZIZ.getSystemOrigin());
                    bundle.putString("aweme_creative_id", String.valueOf(awemeRawAdLIZIZ.getCreativeId()));
                    bundle.putString("bundle_download_app_log_extra", awemeRawAdLIZIZ.getLogExtra());
                }
                if (!TextUtils.isEmpty(awemeRawAdLIZIZ.getDownloadUrl())) {
                    bundle.putString("bundle_download_url", awemeRawAdLIZIZ.getDownloadUrl());
                }
            }
            rifleLoaderBuilderWith.params(bundle);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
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
            rifleLoaderBuilderWith.loadingViewSetter(new ILoadingViewSetter() { // from class: X.0qR2
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final int getGravity() {
                    return 1;
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final void onWebProgressUpdate(WebView webView, int i2) {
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
            rifleLoaderBuilderWith.uriLoadDelegate(new IBulletLifeCycle.Base() { // from class: X.0qmC
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    this.a.f = iKitViewService;
                }
            });
            IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
            if (iRifleContainerHandlerLoad instanceof IRifleContainerViewHandler) {
                iRifleContainerViewHandler = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
            }
            this.e = iRifleContainerViewHandler;
        }
    }
}
