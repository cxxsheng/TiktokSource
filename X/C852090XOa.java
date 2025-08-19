package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.cjpay.hostimpl.ccm.ProfileSideBarCcmComponent;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C852090XOa extends BaseSideBarCellComponent {
    public final InterfaceC852100XOb p;

    public boolean LJJJJZI() {
        return !(this instanceof C0XFT);
    }

    public boolean LJJL() {
        return this instanceof ProfileSideBarCcmComponent;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public boolean LJIJJ() {
        return this.p.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIIJZLJL() {
        this.p.onComponentHide();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIIZ() {
        this.p.onComponentShow();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIIZI() {
        this.p.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIJIIJIL() {
        this.p.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIJL() {
        this.p.onSideBarClose();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIJLIJ() {
        this.p.onSideBarOpen();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIL() {
        this.p.onViewCreated();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJJJJL() {
        this.p.LJIIZILJ();
    }

    public Map<String, String> LJJJJL() {
        this.p.LIZIZ();
        return null;
    }

    public Bundle LJJJJLI() {
        this.p.LJIILLIIL();
        return null;
    }

    public final String LJJJJZ() {
        return this.p.LJI();
    }

    public final boolean LJJJLIIL() {
        return this.p.LJIIJJI();
    }

    public final void LJJJLZIJ(boolean z) {
        this.p.updateDotTip(z);
    }

    public final void LJJJZ(String str) {
        this.p.updateSubTitle(str);
    }

    public String LJJJJLL(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return this.p.LJIIIIZZ(schema);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C852090XOa(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.p = HomeSideBarServiceProxy.INSTANCE.createBaseListSideBarProxyCompo(this, sContext, new C0XFF() { // from class: X.0XGH
            @Override // X.C0XFF
            public final boolean LIZ() {
                return this.LIZ.LJJJJZI();
            }

            @Override // X.C0XFF
            public final boolean LIZIZ() {
                return this.LIZ.d;
            }

            @Override // X.C0XFF
            public final Bundle LIZLLL() {
                return this.LIZ.LJJJJLI();
            }

            @Override // X.C0XFF
            public final boolean LJI() {
                return this.LIZ.LJJL();
            }

            @Override // X.C0XFF
            public final Map<String, String> LJII() {
                return this.LIZ.LJJJJL();
            }

            @Override // X.C0XFF
            public final InterfaceC829820Wa9 LJIIJ() {
                return this.LIZ.LJJIII();
            }

            @Override // X.C0XFF
            public final void LIZJ(Disposable disposable) {
                Intrinsics.checkNotNullParameter(disposable, "disposable");
                if (!(disposable instanceof Disposable)) {
                    return;
                }
                this.LIZ.LJJJJJ(disposable);
            }

            @Override // X.C0XFF
            public final String LJ(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                return this.LIZ.LJJJJLL(schema);
            }

            @Override // X.C0XFF
            public final void LJFF(C827060WPt<C0XF7> diffViewInfo) {
                Intrinsics.checkNotNullParameter(diffViewInfo, "diffViewInfo");
                C852090XOa c852090XOa = this.LIZ;
                c852090XOa.getClass();
                c852090XOa.p.LJFF(diffViewInfo);
            }

            @Override // X.C0XFF
            public final C827060WPt<C0XF7> LJIIIIZZ(String moduleUiType) {
                Intrinsics.checkNotNullParameter(moduleUiType, "moduleUiType");
                C852090XOa c852090XOa = this.LIZ;
                c852090XOa.getClass();
                return c852090XOa.p.LJIIIZ(moduleUiType);
            }

            @Override // X.C0XFF
            public final void LJIIIZ(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
                this.LIZ.LJJJLL(interfaceC828980WXd, c0xf7);
            }
        });
    }

    public void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        this.p.LIZ(interfaceC828980WXd, c0xf7);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return this.p.LJIILL(bundle);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJ(ViewGroup viewGroup, Bundle bundle, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return this.p.LJIIL(bundle, map);
    }
}
