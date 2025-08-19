package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponentGroup;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHContentFragmentComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHDataEngineComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHStatusViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MallHomeFragment;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N9C, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N9C extends MallHomeFragment implements C0N8G {
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MallHomeFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/categotytab/channel/industry/MallFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MallHomeFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MallFeedFragment";
    }

    @Override // X.C0N8G
    public final void E6() {
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_ATTACH_CONTENT, null, null);
        }
    }

    @Override // X.C0N8G
    public final void wP() {
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_DETACH_CONTENT, null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MallHomeFragment
    public final void vV() {
        final MHFMiddleware mHFMiddlewareUV = uV();
        this.d = new C0O4F(CollectionsKt__CollectionsKt.mutableListOf(new MallBaseComponentGroup<ViewModel, MHFMiddleware>(this, mHFMiddlewareUV) { // from class: X.0N9G
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, mHFMiddlewareUV);
                Intrinsics.checkNotNullParameter(this, "fragment");
                Intrinsics.checkNotNullParameter(mHFMiddlewareUV, "middleware");
                LIZ(new MHDataEngineComponent());
                LIZ(new MHContentFragmentComponent());
                LIZ(new MHStatusViewComponent());
            }
        }));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MallHomeFragment
    public final String getLogTag() {
        String title;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallFeedFragment@");
        sb.append(hashCode());
        sb.append('_');
        MallCategoryTab value = uV().LJII.getValue();
        if (value != null) {
            title = value.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        return StringBuilderCache.release(sb);
    }

    @Override // androidx.fragment.app.Fragment
    public final String toString() {
        String title;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("-title=");
        MallCategoryTab value = uV().LJII.getValue();
        if (value != null) {
            title = value.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        return StringBuilderCache.release(sb);
    }
}
