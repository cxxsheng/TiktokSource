package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596300NKf extends C0NL6<C596290NKe> {
    public final View r;

    @Override // X.C0NL6
    public final boolean o2() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C596300NKf(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.r = view;
    }

    @Override // X.C0NL6
    public final void l2(C0NPE c0npe) {
        C596290NKe vo = (C596290NKe) c0npe;
        Intrinsics.checkNotNullParameter(vo, "vo");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, new RecyclerView.LayoutParams(-1, C357850Dtk.LIZIZ(Double.valueOf(RangesKt___RangesKt.coerceAtLeast(vo.j, 0.0d)))));
    }
}
