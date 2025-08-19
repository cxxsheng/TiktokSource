package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696230RCo {
    public final Activity LIZ;
    public final C694510R5y<Pair<Integer, Boolean>> LIZIZ;
    public final MutableLiveData<Integer> LIZJ;
    public InterfaceC1386040m3z LIZLLL;
    public C1386130m48 LJ;
    public List<C696250RCq> LJFF;
    public RecyclerView LJI;
    public C1295404vN LJII;
    public C1426405bP LJIIIIZZ;
    public final View LJIIIZ;
    public Function1<? super Integer, Boolean> LJIIJ;

    public final void LIZ(int i) {
        for (C696250RCq c696250RCq : this.LJFF) {
            if (c696250RCq.LIZIZ == i) {
                this.LIZJ.setValue(Integer.valueOf(c696250RCq.LIZ));
            }
        }
    }

    public C696230RCo(FragmentActivity activity, C694510R5y curAspectRatio, MutableLiveData iconDrawable) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(curAspectRatio, "curAspectRatio");
        Intrinsics.checkNotNullParameter(iconDrawable, "iconDrawable");
        this.LIZ = activity;
        this.LIZIZ = curAspectRatio;
        this.LIZJ = iconDrawable;
        this.LJFF = new ArrayList();
        RecyclerView recyclerView = null;
        View viewInflate = View.inflate(activity, R.layout.__res_0x7f0d0268, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJIIIZ = viewInflate;
        C1386130m48 c1386130m48 = new C1386130m48();
        c1386130m48.LIZ.LIZLLL = false;
        c1386130m48.LIZLLL(viewInflate);
        C1386110m46 c1386110m46 = c1386130m48.LIZ;
        c1386110m46.LIZIZ = -1L;
        c1386110m46.LJFF = true;
        this.LJ = c1386130m48;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a5d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJI = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        List<C696250RCq> list = C696260RCr.LIZ;
        this.LJFF = list;
        C1295404vN c1295404vN = new C1295404vN(list);
        this.LJII = c1295404vN;
        c1295404vN.b = new ALambdaS900S0100000_16(this, 1228);
        RecyclerView recyclerView2 = this.LJI;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerview");
            recyclerView2 = null;
        }
        C1295404vN c1295404vN2 = this.LJII;
        if (c1295404vN2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1295404vN2 = null;
        }
        recyclerView2.setAdapter(c1295404vN2);
        this.LJIIIIZZ = new C1426405bP(activity.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070125));
        RecyclerView recyclerView3 = this.LJI;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerview");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(activity, 0, false));
    }
}
