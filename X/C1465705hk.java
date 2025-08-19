package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1465705hk extends C0XF0<String, C1465605hj> {
    public final InterfaceC1465805hl b;

    public C1465705hk(C1507305oS mSearchHistoryAction) {
        Intrinsics.checkNotNullParameter(mSearchHistoryAction, "mSearchHistoryAction");
        this.b = mSearchHistoryAction;
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, String str) {
        C1465605hj holder = (C1465605hj) viewHolder;
        String item = str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.a.setText(item);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fe7, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1465605hj(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
