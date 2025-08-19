package X;

import Y.AObjectS152S0100000_14;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598950NUk extends ECShopBasePresenter {
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1850t;

    public final void M0() {
        boolean z;
        boolean zAreEqual;
        C600060NYr c600060NYr;
        if (!e0() && X()) {
            if (X() && !e0()) {
                z = true;
            } else {
                z = false;
            }
            C0NXQ value = d0().f7288m.getValue();
            if (value != null && (c600060NYr = value.LJ) != null) {
                zAreEqual = Intrinsics.areEqual(c600060NYr.LJIIIZ, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (this.r) {
                if (z) {
                    if (!zAreEqual && this.s) {
                        String shopId = d0().f.getShopId();
                        if (shopId != null) {
                            HashSet<String> hashSet = C598960NUl.LIZ;
                            if (!hashSet.contains(shopId)) {
                                hashSet.add(shopId);
                            }
                        }
                        d0().z.setValue(new C602170Ncq(4, ShopStatus.PREVIEW_EXPANDED, 2));
                    } else {
                        d0().z.setValue(new C602170Ncq(3, ShopStatus.PREVIEW_COLLAPSE, 2));
                        this.r = false;
                        return;
                    }
                }
                this.r = false;
            }
        }
    }

    public C598950NUk(Fragment fragment) {
        super(fragment);
        this.r = true;
        this.s = true;
        this.f1850t = true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 103), false);
        d0().p.LIZIZ(i0(), new AObjectS152S0100000_14(this, 104), false);
        d0().w.LIZIZ(i0(), new AObjectS152S0100000_14(this, 105), false);
        d0().s.LIZIZ(i0(), new AObjectS152S0100000_14(this, 106), false);
        d0().n4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 107), false);
    }
}
