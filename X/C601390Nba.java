package X;

import Y.AObjectS152S0100000_14;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601390Nba extends ECShopBasePresenter implements ECTabLayout.OnTabSelectedListener, C0BG7, ByteXGenericLifecycleObserver {
    public final InterfaceC603750NfO r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public ECTabLayout f1867t;
    public boolean u;
    public C598120NRf v;
    public Drawable w;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(ECTabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(ECTabLayout.Tab tab) {
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(ECTabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        d0().Z = SystemClock.elapsedRealtime();
    }

    public final boolean M0() {
        return Intrinsics.areEqual(d0().n.getValue(), Boolean.TRUE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (d0().W != null) {
            this.s += SystemClock.elapsedRealtime() - d0().Z;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        String strLIZIZ;
        C598120NRf c598120NRf = this.v;
        if (c598120NRf != null) {
            ECStoreViewModel eCStoreViewModelD0 = d0();
            String strLIZ = c598120NRf.LIZ(getView());
            PageFinder pageFinderVia = PageFinder.via(getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, String> mapEmptyMap = c598120NRf.LJIILIIL;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C598120NRf c598120NRf2 = d0().W;
            if (c598120NRf2 != null) {
                strLIZIZ = c598120NRf2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            eCStoreViewModelD0.doAnyEventActionWithBtm(strLIZ, pageFinderVia, "stay_store_page_tab", MapsKt__MapsKt.plus(mapEmptyMap, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", strLIZIZ))), new Pair[0]);
        }
        this.s = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0126 A[PHI: r19
      0x0126: PHI (r19v3 com.bytedance.android.ec.model.ECUrlModel) = 
      (r19v2 com.bytedance.android.ec.model.ECUrlModel)
      (r19v2 com.bytedance.android.ec.model.ECUrlModel)
      (r19v2 com.bytedance.android.ec.model.ECUrlModel)
      (r19v4 com.bytedance.android.ec.model.ECUrlModel)
     binds: [B:72:0x010c, B:74:0x0110, B:75:0x0112, B:81:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q0() {
        /*
            Method dump skipped, instructions count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C601390Nba.Q0():void");
    }

    @Override // X.C0BG7
    public final void LJJLJ(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // X.C0BG7
    public final void LJLLL(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // X.C0BG7
    public final void LLLZIL(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C601390Nba(InterfaceC603750NfO interfaceC603750NfO) {
        Fragment fragment;
        if (interfaceC603750NfO instanceof Fragment) {
            fragment = (Fragment) interfaceC603750NfO;
        } else {
            fragment = null;
        }
        super(fragment);
        this.r = interfaceC603750NfO;
    }

    @Override // X.C0BG7
    public final void LLLLLILLIL(ECTabLayout tabLayout) {
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Q0();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 108), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ea, code lost:
    
        if (r8 != false) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0160  */
    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTabSelected(com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.Tab r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C601390Nba.onTabSelected(com.bytedance.android.ui.base.widget.tablayout.ECTabLayout$Tab, boolean):void");
    }
}
