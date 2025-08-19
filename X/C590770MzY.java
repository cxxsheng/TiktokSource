package X;

import Y.ACListenerS51S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MzY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590770MzY extends C0N07 {
    public final View d;
    public final String e;
    public final ECHybridListEngine f;
    public final String g;
    public final List<String> h;
    public final List<C590790Mza> i;
    public final List<C590790Mza> j;
    public final C590780MzZ k;
    public final ACListenerS51S0100000_14 l;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.e;
    }

    public static C590790Mza LJI(String str, List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C590790Mza) next).LIZLLL, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C590790Mza) next;
    }

    public static void LJII(List list, C590790Mza c590790Mza) {
        ViewParent parent = c590790Mza.LIZ.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c590790Mza.LIZ);
        }
        ((ArrayList) list).remove(c590790Mza);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0MzZ] */
    public C590770MzY(C584940Mq9 mallJsbContext, View view) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.d = view;
        this.e = "ec.lottieMount";
        ECMallFeed eCMallFeed = mallJsbContext.LIZIZ;
        this.f = eCMallFeed.LJJIL;
        this.g = eCMallFeed.LJIILLIIL();
        this.h = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"margin_left", "margin_top", "margin_right", "margin_bottom"});
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0MzZ
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view2) {
                ECHybridRecyclerView recyclerView;
                Object childViewHolder;
                LottieAnimationView lottieAnimationView;
                Intrinsics.checkNotNullParameter(view2, "view");
                ECHybridListEngine eCHybridListEngine = this.a.f;
                if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null && (childViewHolder = recyclerView.getChildViewHolder(view2)) != null && (childViewHolder instanceof InterfaceC590800Mzb)) {
                    View viewLLLJL = ((InterfaceC590800Mzb) childViewHolder).LLLJL();
                    if ((viewLLLJL instanceof LottieAnimationView) && (lottieAnimationView = (LottieAnimationView) viewLLLJL) != null) {
                        lottieAnimationView.cancelAnimation();
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view2) {
                ECHybridRecyclerView recyclerView;
                RecyclerView.ViewHolder childViewHolder;
                Object next;
                Intrinsics.checkNotNullParameter(view2, "view");
                ECHybridListEngine eCHybridListEngine = this.a.f;
                if (eCHybridListEngine == null || (recyclerView = eCHybridListEngine.getRecyclerView()) == null || (childViewHolder = recyclerView.getChildViewHolder(view2)) == 0) {
                    return;
                }
                List<C590790Mza> list = this.a.j;
                int adapterPosition = childViewHolder.getAdapterPosition();
                Iterator it = ((ArrayList) list).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C590790Mza) next).LJFF == adapterPosition) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C590790Mza c590790Mza = (C590790Mza) next;
                if (c590790Mza != null && (childViewHolder instanceof InterfaceC590800Mzb)) {
                    ((InterfaceC590800Mzb) childViewHolder).c(c590790Mza.LIZ, c590790Mza.LIZIZ);
                    c590790Mza.LIZ.setAnimationFromUrl(c590790Mza.LIZJ);
                    c590790Mza.LIZ.playAnimation();
                }
            }
        };
        this.l = new ACListenerS51S0100000_14(this, 48);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    @Override // X.C0N07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.String> LJ(X.C584940Mq9 r21, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r22, java.util.Map<java.lang.String, ? extends java.lang.Object> r23, java.util.Map<java.lang.String, java.lang.Object> r24) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C590770MzY.LJ(X.0Mq9, com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, java.util.Map):kotlin.Pair");
    }
}
