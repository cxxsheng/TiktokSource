package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333090kga extends RecyclerView.Adapter<C1333110kgc> {
    public final Activity a;
    public String b;
    public final boolean c;
    public IRifleContainerViewHandler d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 1;
    }

    public C1333090kga(FragmentActivity context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = null;
        this.c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final FrameLayout frameLayout = new FrameLayout(parent.getContext());
        return new RecyclerView.ViewHolder(frameLayout) { // from class: X.0kgc
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(frameLayout);
                Intrinsics.checkNotNullParameter(frameLayout, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IRifleContainerHandler iRifleContainerHandlerLoad;
        final C1333110kgc holder = (C1333110kgc) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final int fullScreenHeight = ((ScreenUtils.getFullScreenHeight(this.a) - ScreenUtils.getStatusBarHeight()) - ((int) this.a.getResources().getDimension(R.dimen.uikit_default_title_bar_height))) - UnitUtils.dp2px(40.0d);
        if (this.c) {
            fullScreenHeight -= (int) this.a.getResources().getDimension(R.dimen.__res_0x7f07070d);
        }
        Intrinsics.checkNotNull(holder.itemView, "null cannot be cast to non-null type android.view.ViewGroup");
        String str = this.b;
        if (str != null) {
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(str, new ContainerViewStrategy() { // from class: X.0kgb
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
                    return new ViewGroup.LayoutParams(ScreenUtils.getScreenWidth(this.a), fullScreenHeight);
                }
            });
            rifleLoaderBuilderWith.LIZIZ = true;
            rifleLoaderBuilderWith.loadingViewSetter(new ILoadingViewSetter() { // from class: X.0qQz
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
                    return new int[]{0, UnitUtils.dp2px(80.0d), 0, 0};
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final View getLoadingView(Context context) {
                    return ILoadingViewSetter.DefaultImpls.getLoadingView(this, context);
                }
            });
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
            this.d = iRifleContainerViewHandler;
        }
    }
}
