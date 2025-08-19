package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581160r8h extends C0XF0<C1579660r6H, C1581200r8l> {
    public static final C1586890rHw b;

    static {
        C1586890rHw c1586890rHw = new C1586890rHw();
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11932d, String.valueOf(C636650OrM.LJIIJJI));
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        c1586890rHw.LIZIZ(C1596190rWw.LJFF(strLJJIIJ));
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        c1587540rIzLIZ.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57ffffff");
        c1587540rIzLIZ.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57ffffff");
        c1586890rHw.LIZIZ = c1587540rIzLIZ;
        b = c1586890rHw;
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1579660r6H item) {
        C1581200r8l holder = (C1581200r8l) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.h2(b);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = C1581200r8l.d;
        return C1581190r8k.LIZ(inflater, parent);
    }
}
