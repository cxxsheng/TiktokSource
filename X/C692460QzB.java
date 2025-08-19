package X;

import Y.AObjectS280S0100000_4;
import android.animation.AnimatorSet;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QzB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692460QzB extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C692300Qyv<Integer> b;
    public C692470QzC c;
    public RecyclerView d;
    public AnimatorSet e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final List<InterfaceC692490QzE> LLJJIJIIJIL() {
        ArrayList arrayList = new ArrayList();
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerView2 = this.d;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(i);
            if (viewHolderFindViewHolderForAdapterPosition instanceof InterfaceC692490QzE) {
                arrayList.add(viewHolderFindViewHolderForAdapterPosition);
            }
        }
        return arrayList;
    }

    public C692460QzB(ObjectContainer diContainer, C692300Qyv<Integer> sceneVisibility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(sceneVisibility, "sceneVisibility");
        this.a = diContainer;
        this.b = sceneVisibility;
    }

    public final void LLJJIJIL(int i, boolean z) {
        boolean z2;
        Iterator it = ((ArrayList) LLJJIJIIJIL()).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC692490QzE interfaceC692490QzE = (InterfaceC692490QzE) next;
            boolean z3 = true;
            if (i2 == i && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i3 != i || !z) {
                z3 = false;
            }
            interfaceC692490QzE.n1(z2, z3);
            i2 = i3;
        }
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d200e, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wcm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C692470QzC c692470QzC = new C692470QzC();
        this.c = c692470QzC;
        List<C692500QzF> models = CollectionsKt__CollectionsKt.mutableListOf(new C692500QzF(0, 3.0f));
        Intrinsics.checkNotNullParameter(models, "models");
        c692470QzC.a = models;
        RecyclerView recyclerView = this.d;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        C692470QzC c692470QzC2 = this.c;
        if (c692470QzC2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c692470QzC2 = null;
        }
        recyclerView.setAdapter(c692470QzC2);
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        RecyclerView recyclerView4 = this.d;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TP
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int dimensionPixelOffset = view.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07085b) / 2;
                outRect.left = dimensionPixelOffset;
                outRect.right = dimensionPixelOffset;
            }
        });
        this.b.observe(this, new AObjectS280S0100000_4(viewGroup, 5));
        return viewGroup;
    }
}
