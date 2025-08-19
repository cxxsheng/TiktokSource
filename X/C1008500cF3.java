package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;

/* renamed from: X.0cF3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008500cF3 extends RecyclerView.Adapter implements C0XMP {
    public NearbyCities a;
    public final InterfaceC851510XLu b;
    public Boolean c = Boolean.TRUE;
    public Boolean d = Boolean.FALSE;
    public boolean e = false;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        NearbyCities nearbyCities = this.a;
        if (nearbyCities != null && nearbyCities.getAll() != null) {
            return this.a.getAll().size() + 1;
        }
        return 0;
    }

    public C1008500cF3(InterfaceC851510XLu interfaceC851510XLu) {
        this.b = interfaceC851510XLu;
    }

    @Override // X.C0XMP
    public final long LJIIJJI(int i) {
        if (i == 0) {
            return -1L;
        }
        return this.a.getAll().get(i - 1).getCnPinyin().charAt(0);
    }

    @Override // X.C0XMP
    public final RecyclerView.ViewHolder LLJLLL(ViewGroup viewGroup) {
        return new C1008580cFB(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d26be, viewGroup, false));
    }

    @Override // X.C0XMP
    public final void LJIJJ(int i, RecyclerView.ViewHolder viewHolder) {
        if (i <= 0) {
            return;
        }
        ((C1008580cFB) viewHolder).a.setText(String.valueOf(this.a.getAll().get(i - 1).getCnPinyin().charAt(0)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C1008510cF4(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d26c0, viewGroup, false), this.b, this.d.booleanValue(), this.e);
        }
        return new C1008540cF7(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d26bf, viewGroup, false), this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022b  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r18, int r19) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1008500cF3.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
