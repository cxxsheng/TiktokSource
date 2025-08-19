package Y;

import X.AbstractC606460Njl;
import X.C0NLR;
import X.C0NLS;
import X.C0NMG;
import X.C0NMH;
import X.C0NMI;
import X.C0NNX;
import X.C606350Nja;
import X.C606500Njp;
import X.C606550Nju;
import X.C606560Njv;
import X.C606570Njw;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.ec.store.status.StoreSearchProductLoadingStatusView;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.android.ec.window.base.status.WindowLazyStatusView;
import com.bytedance.android.ec.window.base.status.WindowSearchProductLoadingStatusView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class AObjectS51S0400000_14 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS51S0400000_14 aObjectS51S0400000_14, Object obj) {
        int i;
        LoadStatus loadStatus = (LoadStatus) obj;
        ((ViewGroup) aObjectS51S0400000_14.l0).setVisibility(0);
        if (((C0NLR) aObjectS51S0400000_14.l1).b) {
            ((LazyStatusView) aObjectS51S0400000_14.l2).LIZ(new StoreSearchProductLoadingStatusView((Context) aObjectS51S0400000_14.l3).LIZ());
        }
        if (loadStatus == null) {
            i = -1;
        } else {
            i = C0NLS.LIZ[loadStatus.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        ((ViewGroup) aObjectS51S0400000_14.l0).setVisibility(8);
                    } else {
                        ((LazyStatusView) aObjectS51S0400000_14.l2).LIZIZ(C0NMG.LIZ);
                    }
                } else {
                    ((LazyStatusView) aObjectS51S0400000_14.l2).LIZIZ(C0NMH.LIZ);
                }
            } else {
                ((ViewGroup) aObjectS51S0400000_14.l0).setVisibility(8);
            }
        } else {
            ((LazyStatusView) aObjectS51S0400000_14.l2).LIZIZ(C0NMI.LIZ);
        }
        ((C0NLR) aObjectS51S0400000_14.l1).b = true;
    }

    public static final void onChanged$1(AObjectS51S0400000_14 aObjectS51S0400000_14, Object obj) {
        int i;
        WindowLoadStatus windowLoadStatus = (WindowLoadStatus) obj;
        ((ViewGroup) aObjectS51S0400000_14.l0).setVisibility(0);
        if (((C606350Nja) aObjectS51S0400000_14.l1).b) {
            WindowLazyStatusView windowLazyStatusView = (WindowLazyStatusView) aObjectS51S0400000_14.l2;
            Map<? extends AbstractC606460Njl, C606500Njp<? extends View>> viewCreators = new WindowSearchProductLoadingStatusView((Context) aObjectS51S0400000_14.l3).LIZ();
            windowLazyStatusView.getClass();
            Intrinsics.checkNotNullParameter(viewCreators, "viewCreators");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(windowLazyStatusView);
            ((LinkedHashMap) windowLazyStatusView.b).clear();
            windowLazyStatusView.a.putAll(viewCreators);
        }
        if (windowLoadStatus == null) {
            i = -1;
        } else {
            i = C0NNX.LIZ[windowLoadStatus.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        ((ViewGroup) aObjectS51S0400000_14.l0).setVisibility(8);
                    } else {
                        ((WindowLazyStatusView) aObjectS51S0400000_14.l2).LIZIZ(C606550Nju.LIZ);
                    }
                } else {
                    ((WindowLazyStatusView) aObjectS51S0400000_14.l2).LIZIZ(C606560Njv.LIZ);
                }
            } else {
                ((ViewGroup) aObjectS51S0400000_14.l0).setVisibility(8);
            }
        } else {
            ((WindowLazyStatusView) aObjectS51S0400000_14.l2).LIZIZ(C606570Njw.LIZ);
        }
        ((C606350Nja) aObjectS51S0400000_14.l1).b = true;
    }

    public AObjectS51S0400000_14(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
