package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0h2K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1192810h2K {
    public final RecyclerView LIZ;
    public final WeakReference<Fragment> LIZIZ;
    public RecyclerView.ViewHolder LIZJ;
    public View LIZLLL;
    public List<Integer> LJ;
    public boolean LJFF;
    public InterfaceC1192850h2O LJII;
    public int LJI = -1;
    public final ViewTreeObserverOnGlobalLayoutListenerC1192820h2L LJIIIIZZ = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0h2L
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            int visibility = this.a.LIZ.getVisibility();
            View view = this.a.LIZLLL;
            if (view != null) {
                view.setVisibility(visibility);
            }
        }
    };

    public final void LIZ() {
        if (this.LIZLLL != null) {
            ViewGroup viewGroupLIZIZ = LIZIZ();
            if (viewGroupLIZIZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLIZIZ, this.LIZLLL);
                InterfaceC1192850h2O interfaceC1192850h2O = this.LJII;
                if (interfaceC1192850h2O != null) {
                    interfaceC1192850h2O.onDetach();
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.LIZ.getViewTreeObserver(), this.LJIIIIZZ);
            this.LIZLLL = null;
            this.LIZJ = null;
        }
    }

    public final ViewGroup LIZIZ() {
        WeakReference<Fragment> weakReference;
        EcommerceService orNull = EcommerceService.CC.getOrNull();
        if (orNull != null && (weakReference = this.LIZIZ) != null && orNull.LJFF(weakReference.get())) {
            return LIZLLL(this.LIZIZ.get());
        }
        return LIZJ(this.LIZ);
    }

    public static ViewGroup LIZJ(RecyclerView recyclerView) {
        WeakReference<ViewGroup> weakReference;
        Context context = recyclerView.getContext();
        if (!(context instanceof FragmentActivity) || (weakReference = ((C1182870gmI) ViewModelProviders.of((FragmentActivity) context).get(C1182870gmI.class)).a) == null) {
            return null;
        }
        return weakReference.get();
    }

    public static ViewGroup LIZLLL(Fragment fragment) {
        WeakReference<ViewGroup> weakReference;
        if (fragment == null || fragment.isDetached() || fragment.getActivity() == null || (weakReference = ((C1182870gmI) ViewModelProviders.of(fragment).get(C1182870gmI.class)).a) == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0h2L] */
    public C1192810h2K(Fragment fragment, RecyclerView recyclerView) {
        this.LIZ = recyclerView;
        this.LIZIZ = new WeakReference<>(fragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(int i, Map<Integer, View> map, C1192840h2N c1192840h2N, boolean z) {
        int iIntValue;
        int iIndexOf;
        InterfaceC1184310goc interfaceC1184310goc;
        if (z) {
            iIntValue = -1;
        } else {
            View view = (View) ((LinkedHashMap) map).get(Integer.valueOf(i));
            if (view != null && view.getY() > 0.0f && (iIndexOf = this.LJ.indexOf(Integer.valueOf(i))) > 0) {
                iIntValue = this.LJ.get(iIndexOf - 1).intValue();
            } else {
                iIntValue = -1;
                for (Integer num : this.LJ) {
                    if (num.intValue() > i) {
                        break;
                    } else {
                        iIntValue = num.intValue();
                    }
                }
            }
        }
        int i2 = this.LJI;
        if (iIntValue != i2) {
            if (iIntValue == -1) {
                this.LJFF = true;
                ViewGroup viewGroupLIZIZ = LIZIZ();
                if (viewGroupLIZIZ != null) {
                    TimonTransmit.android_view_View_post(viewGroupLIZIZ, new RunnableC1192830h2M(this, i2));
                }
                this.LJI = -1;
                return;
            }
            this.LJI = iIntValue;
            int i3 = c1192840h2N.LIZJ;
            RecyclerView.Adapter adapter = c1192840h2N.LIZ.getAdapter();
            Intrinsics.checkNotNull(adapter);
            if (i3 != adapter.getItemViewType(iIntValue)) {
                RecyclerView.Adapter adapter2 = c1192840h2N.LIZ.getAdapter();
                Intrinsics.checkNotNull(adapter2);
                c1192840h2N.LIZJ = adapter2.getItemViewType(iIntValue);
                RecyclerView.Adapter adapter3 = c1192840h2N.LIZ.getAdapter();
                Intrinsics.checkNotNull(adapter3);
                ViewParent parent = c1192840h2N.LIZ.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                RecyclerView.ViewHolder viewHolderCreateViewHolder = adapter3.createViewHolder((ViewGroup) parent, c1192840h2N.LIZJ);
                c1192840h2N.LIZIZ = viewHolderCreateViewHolder;
                if ((viewHolderCreateViewHolder instanceof InterfaceC1184310goc) && (interfaceC1184310goc = (InterfaceC1184310goc) viewHolderCreateViewHolder) != null) {
                    interfaceC1184310goc.o0(c1192840h2N.LIZ);
                }
            }
            RecyclerView.ViewHolder viewHolder = c1192840h2N.LIZIZ;
            RecyclerView.ViewHolder viewHolder2 = this.LIZJ;
            if (viewHolder2 != null && viewHolder2 == viewHolder) {
                this.LIZ.getAdapter().onBindViewHolder(this.LIZJ, iIntValue);
                this.LJFF = false;
                return;
            }
            LIZ();
            this.LIZJ = viewHolder;
            this.LIZ.getAdapter().onBindViewHolder(this.LIZJ, iIntValue);
            View view2 = this.LIZJ.itemView;
            this.LIZLLL = view2;
            view2.setVisibility(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.LIZ.getViewTreeObserver(), this.LJIIIIZZ);
            ViewGroup viewGroupLIZIZ2 = LIZIZ();
            if (viewGroupLIZIZ2 != null) {
                ViewParent parent2 = this.LIZLLL.getParent();
                if (parent2 instanceof ViewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent2, this.LIZLLL);
                }
                viewGroupLIZIZ2.addView(this.LIZLLL);
                InterfaceC1192850h2O interfaceC1192850h2O = this.LJII;
                if (interfaceC1192850h2O != null) {
                    interfaceC1192850h2O.onAttach();
                }
            }
            this.LJFF = false;
        }
    }
}
