package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment;
import com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiLynxAutoPlayHelper;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZJO, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJO extends KiwiBulletFragment implements InterfaceC1181580gkD, C0Y11 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2660m = 0;
    public final KiwiLynxAutoPlayHelper l = new KiwiLynxAutoPlayHelper(this);

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/kiwifruit/bullet/KiwiBulletAutoPlayFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "KiwiBulletAutoPlayFragment";
    }

    @Override // X.C0Y11
    public final void jb() {
    }

    @Override // X.InterfaceC1181580gkD
    public final View F0() {
        C0LX6 c0lx6 = this.g;
        if (c0lx6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletView");
            return null;
        }
        return c0lx6;
    }

    @Override // X.InterfaceC1181580gkD
    public final InterfaceC1181610gkG J1() {
        return ((C383720EuN) uV()).w;
    }

    @Override // X.InterfaceC1181580gkD
    public final View getBulletContainer() {
        C0ZJQ c0zjq = uV().o;
        if (c0zjq != null) {
            return c0zjq.getBulletContainer();
        }
        return null;
    }

    @Override // X.InterfaceC1181580gkD
    public final boolean l0() {
        return uV().isBehaviorExpand();
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment, X.InterfaceC896270Yz8
    public final void M1() {
        super.M1();
        C881690Ybc c881690Ybc = ((C1184140goL) J1()).LIZIZ;
        if (c881690Ybc != null) {
            c881690Ybc.LJFF();
        }
    }

    @Override // X.InterfaceC1181580gkD
    public final boolean LLZLLIL() {
        C1212300hXl c1212300hXlYk1;
        C1212300hXl c1212300hXlYk12 = uV().Yk1();
        if ((c1212300hXlYk12 != null && Intrinsics.areEqual(c1212300hXlYk12.LJIIJJI, Boolean.TRUE)) || ((c1212300hXlYk1 = uV().Yk1()) != null && c1212300hXlYk1.LJIILJJIL)) {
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
    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment
    public final void wV(InterfaceC882480Yct view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (((C1184140goL) J1()).LIZIZ != null && ((C1184140goL) J1()).LIZJ != null) {
            C881690Ybc c881690Ybc = ((C1184140goL) J1()).LIZIZ;
            Intrinsics.checkNotNull(c881690Ybc);
            InterfaceC872300Y3t interfaceC872300Y3t = ((C1184140goL) J1()).LIZJ;
            Intrinsics.checkNotNull(interfaceC872300Y3t);
            ((View) view).addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1220090hkK((ViewGroup) view, interfaceC872300Y3t, this, c881690Ybc));
        }
        view.setAutoPlayHelper(this.l);
    }
}
