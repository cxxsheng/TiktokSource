package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.ui.EnterpriseTabFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332610kfo extends RecyclerView.Adapter<C1332510kfe> {
    public final Fragment a;
    public String b;
    public final boolean c;
    public final FragmentActivity d;
    public IRifleContainerViewHandler e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 1;
    }

    public final String LLLLIL() {
        IRifleContainerViewHandler iRifleContainerViewHandler = this.e;
        if (iRifleContainerViewHandler != null) {
            return iRifleContainerViewHandler.getContainerId();
        }
        return null;
    }

    public C1332610kfo(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = null;
        this.c = false;
        FragmentActivity activity = fragment.getActivity();
        Intrinsics.checkNotNull(activity);
        this.d = activity;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final FrameLayout frameLayout = new FrameLayout(this.d);
        return new RecyclerView.ViewHolder(frameLayout) { // from class: X.0kfe
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(frameLayout);
                Intrinsics.checkNotNullParameter(frameLayout, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Bundle bundle;
        IRifleContainerHandler iRifleContainerHandlerLoad;
        final C1332510kfe holder = (C1332510kfe) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final int fullScreenHeight = ((ScreenUtils.getFullScreenHeight(this.d) - ScreenUtils.getStatusBarHeight()) - ((int) this.d.getResources().getDimension(R.dimen.uikit_default_title_bar_height))) - UnitUtils.dp2px(40.0d);
        if (this.c) {
            fullScreenHeight -= (int) this.d.getResources().getDimension(R.dimen.__res_0x7f07070d);
        }
        Intrinsics.checkNotNull(holder.itemView, "null cannot be cast to non-null type android.view.ViewGroup");
        String str = this.b;
        if (str != null) {
            Fragment fragment = this.a;
            if (fragment instanceof EnterpriseTabFragment) {
                EnterpriseTabFragment enterpriseTabFragment = (EnterpriseTabFragment) fragment;
                enterpriseTabFragment.getClass();
                bundle = new Bundle();
                C0O4D.LIZ.getClass();
                Aweme aweme = enterpriseTabFragment.n;
                if (aweme != null && aweme.isAd()) {
                    Aweme aweme2 = enterpriseTabFragment.n;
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
            } else {
                bundle = new Bundle();
            }
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(str, new ContainerViewStrategy() { // from class: X.0kfd
                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final boolean needAutoReleaseWhenDetached() {
                    return false;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup getContainerView() {
                    View view = holder.itemView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    return (ViewGroup) view;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                public final Context getContext() {
                    Context context = holder.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return context;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup.LayoutParams getLayoutParams() {
                    return new ViewGroup.LayoutParams(ScreenUtils.getScreenWidth(this.d), fullScreenHeight);
                }
            });
            rifleLoaderBuilderWith.LIZIZ = true;
            rifleLoaderBuilderWith.loadingViewSetter(new ILoadingViewSetter() { // from class: X.0qQy
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final int getGravity() {
                    return 1;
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
                    return new int[]{0, UnitUtils.dp2px(80.0d), 0, 0};
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final View getLoadingView(Context context) {
                    return ILoadingViewSetter.DefaultImpls.getLoadingView(this, context);
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final void onWebProgressUpdate(WebView webView, int i2) {
                    ILoadingViewSetter.DefaultImpls.onWebProgressUpdate(this, webView, i2);
                }
            });
            rifleLoaderBuilderWith.params(bundle);
            IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
            IRifleContainerViewHandler iRifleContainerViewHandler = null;
            if (iAdHybridServiceLIZ != null) {
                iAdHybridServiceLIZ.LIZ(rifleLoaderBuilderWith);
                iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
            } else {
                iRifleContainerHandlerLoad = null;
            }
            if (iRifleContainerHandlerLoad instanceof IRifleContainerViewHandler) {
                iRifleContainerViewHandler = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
            }
            this.e = iRifleContainerViewHandler;
        }
    }
}
