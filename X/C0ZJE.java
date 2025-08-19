package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiLynxAutoPlayHelper;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZJE, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJE extends KiwiBulletFragment implements InterfaceC881930Yc0, C0Y11 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2659m = 0;
    public final KiwiLynxAutoPlayHelper l = new KiwiLynxAutoPlayHelper(this);

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/commodity/kiwifruit/bullet/KiwiBulletAutoPlayFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "KiwiBulletAutoPlayFragment";
    }

    @Override // X.C0Y11
    public final void jb() {
    }

    @Override // X.InterfaceC881930Yc0
    public final View F0() {
        BulletWrapperView bulletWrapperView = this.g;
        if (bulletWrapperView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletView");
            return null;
        }
        return bulletWrapperView;
    }

    @Override // X.InterfaceC881930Yc0
    public final C0ZJF J1() {
        return uV().getKiwiAutoPlayHandler();
    }

    @Override // X.InterfaceC881930Yc0
    public final boolean l0() {
        return uV().isBehaviorExpand();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment, X.InterfaceC895150YxK
    public final void M1() {
        super.M1();
        a0 scrollStateManager = J1().getScrollStateManager();
        if (scrollStateManager != null) {
            scrollStateManager.LJFF();
        }
    }

    @Override // X.InterfaceC881930Yc0
    public final View getBulletContainer() {
        C0ZJJ viewProvider = uV().getViewProvider();
        if (viewProvider != null) {
            return viewProvider.getBulletContainer();
        }
        return null;
    }

    @Override // X.InterfaceC881930Yc0
    public final boolean LLZLLIL() {
        C1212310hXm kiwiState;
        C1212310hXm kiwiState2 = uV().getKiwiState();
        if ((kiwiState2 != null && Intrinsics.areEqual(kiwiState2.LJIIJJI, Boolean.TRUE)) || ((kiwiState = uV().getKiwiState()) != null && kiwiState.LJIILJJIL)) {
            return false;
        }
        return true;
    }

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZIZ = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment
    public final void wV(InterfaceC881840Ybr view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (J1().getScrollStateManager() != null && J1().LIZ() != null) {
            a0 scrollStateManager = J1().getScrollStateManager();
            Intrinsics.checkNotNull(scrollStateManager);
            InterfaceC872300Y3t interfaceC872300Y3tLIZ = J1().LIZ();
            Intrinsics.checkNotNull(interfaceC872300Y3tLIZ);
            ((View) view).addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1220090hkK((ViewGroup) view, interfaceC872300Y3tLIZ, this, scrollStateManager));
        }
        view.setAutoPlayHelper(this.l);
    }
}
