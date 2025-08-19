package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pf9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C654560Pf9<T> implements InterfaceC656580PiP<T> {
    public final Context LIZ;
    public final InterfaceC654660PfJ<T> LIZIZ;
    public InterfaceC654650PfI<T> LIZJ;
    public RecyclerView LIZLLL;
    public C654570PfA<T> LJ;
    public FrameLayout LJFF;
    public final LinearLayout LJI;

    public View LJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC656580PiP
    public View LIZJ() {
        int width;
        RecyclerView recyclerView = this.LIZLLL;
        if (recyclerView == null) {
            recyclerView = new RecyclerView(this.LIZ);
            this.LIZLLL = recyclerView;
            recyclerView.setNestedScrollingEnabled(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.MarginLayoutParams(-1, -2));
            if (this.LJ == null) {
                RecyclerView recyclerView2 = this.LIZLLL;
                if (recyclerView2 != null) {
                    width = recyclerView2.getWidth();
                } else {
                    width = 0;
                }
                C654570PfA<T> c654570PfA = new C654570PfA<>(width, this.LIZIZ, new InterfaceC654650PfI<T>(this) { // from class: X.0PfE
                    public final /* synthetic */ C654560Pf9<T> a;

                    {
                        this.a = this;
                    }

                    @Override // X.InterfaceC654650PfI
                    public final boolean checkVHSelected(int i, T t2) {
                        InterfaceC654650PfI<T> interfaceC654650PfI = this.a.LIZJ;
                        if (interfaceC654650PfI != null) {
                            return interfaceC654650PfI.checkVHSelected(i, t2);
                        }
                        return false;
                    }

                    @Override // X.InterfaceC654650PfI
                    public final void onMvClick(int i, T t2, AbstractC654630PfG<T> vh, Function0<Unit> unSelectedCb) {
                        Intrinsics.checkNotNullParameter(vh, "vh");
                        Intrinsics.checkNotNullParameter(unSelectedCb, "unSelectedCb");
                        InterfaceC654650PfI<T> interfaceC654650PfI = this.a.LIZJ;
                        if (interfaceC654650PfI != null) {
                            interfaceC654650PfI.onMvClick(i, t2, vh, unSelectedCb);
                        }
                    }
                });
                this.LJ = c654570PfA;
                recyclerView.setAdapter(c654570PfA);
            }
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 3, 1, false));
        }
        return recyclerView;
    }

    @Override // X.InterfaceC656580PiP
    public final void LIZ(C654690PfM cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LIZJ = cb;
    }

    @Override // X.InterfaceC656580PiP
    public void LIZIZ(List<? extends T> list) {
        C654570PfA<T> c654570PfA = this.LJ;
        if (c654570PfA != null) {
            c654570PfA.d = list;
            c654570PfA.notifyDataSetChanged();
        }
    }

    @Override // X.InterfaceC656580PiP
    public final void LIZLLL(C654680PfL p) {
        Intrinsics.checkNotNullParameter(p, "p");
        C654570PfA<T> c654570PfA = this.LJ;
        if (c654570PfA != null) {
            c654570PfA.b = p;
        }
    }

    public C654560Pf9(Context context, InterfaceC654660PfJ<T> vhProvider, InterfaceC654650PfI<T> interfaceC654650PfI) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vhProvider, "vhProvider");
        this.LIZ = context;
        this.LIZIZ = vhProvider;
        this.LIZJ = interfaceC654650PfI;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        this.LJI = linearLayout;
        if (LJ() != null) {
            linearLayout.addView(LJ());
        }
        linearLayout.addView(LIZJ());
    }
}
