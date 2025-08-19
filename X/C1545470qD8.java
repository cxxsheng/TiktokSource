package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerType;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsBottomBarContentProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.loader.BuiltPackageBundleType;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qD8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545470qD8 {
    @JvmStatic
    public static final RifleLoaderBuilder LIZ(final Bundle bundle, RifleLoaderBuilder builder, final Function1<? super IRifleContainerViewHandler, Unit> function1) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (bundle == null) {
            return builder;
        }
        ContainerType type = builder.LJJJI.getType();
        if (type != ContainerType.ACTIVITY && type != ContainerType.FRAGMENT) {
            return builder;
        }
        final String string = bundle.getString("bundle_lynx_bottom_label_template_url", "");
        final String string2 = bundle.getString("bundle_lynx_bottom_label_data", "");
        if (bundle.getBoolean("bundle_show_lynx_bottom_label") && !TextUtils.isEmpty(string)) {
            builder.LJJIIZI = new AbsBottomBarContentProvider() { // from class: X.0qD6
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsBottomBarContentProvider
                public final void addBottomBar(final Context context, final ViewGroup containerView, C1544560qBf c1544560qBf, SchemaModelUnion schemaModelUnion) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(containerView, "containerView");
                    containerView.setVisibility(0);
                    Rifle.Companion companion = Rifle.Companion;
                    String str = string;
                    Intrinsics.checkNotNull(str);
                    RifleLoaderBuilder rifleLoaderBuilderWith = companion.with(str, new ContainerViewStrategy() { // from class: X.0qDC
                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final boolean needAutoReleaseWhenDetached() {
                            return false;
                        }

                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final ViewGroup getContainerView() {
                            return containerView;
                        }

                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                        public final Context getContext() {
                            return context;
                        }

                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final ViewGroup.LayoutParams getLayoutParams() {
                            return new FrameLayout.LayoutParams(-1, -2);
                        }
                    });
                    rifleLoaderBuilderWith.dependBuiltPackageBundle(BuiltPackageBundleType.AD);
                    rifleLoaderBuilderWith.LJJIJIL = true;
                    rifleLoaderBuilderWith.params(bundle);
                    rifleLoaderBuilderWith.bridgeMethodProvider(new C1506170pBk(CollectionsKt__CollectionsKt.listOf((Object[]) new IBridgeMethodProvider[]{new C1515620pQz(), new C1508600pFf()})));
                    rifleLoaderBuilderWith.resourceLoaderDepend(C1033090csi.LIZ.LIZIZ().LJ());
                    rifleLoaderBuilderWith.LJJIIJZLJL = "playable_bottom_bar";
                    final String str2 = string2;
                    rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0kaO
                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            if (iKitViewService != null) {
                                iKitViewService.sendEvent("WebViewLynxButtonDataUpdate", new JSONObject(str2));
                            }
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadFail(Uri uri, Throwable e) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            ViewPropertyAnimator viewPropertyAnimatorAlpha = containerView.animate().alpha(0.0f);
                            final ViewGroup viewGroup = containerView;
                            viewPropertyAnimatorAlpha.setListener(new AnimatorListenerAdapter() { // from class: X.03ae
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationEnd(animation);
                                    viewGroup.setVisibility(8);
                                }
                            }).start();
                        }
                    });
                    IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
                    Intrinsics.checkNotNull(iRifleContainerHandlerLoad, "null cannot be cast to non-null type com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler");
                    Function1<IRifleContainerViewHandler, Unit> function12 = function1;
                    if (function12 != 0) {
                        function12.invoke(iRifleContainerHandlerLoad);
                    }
                }
            };
        }
        return builder;
    }
}
