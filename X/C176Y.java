package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176Y, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C176Y extends C0XF0<C210148175j, C210165176a> {
    public final AnonymousClass1792 b;
    public final C177R c;
    public final DataCenter d;

    @Override // X.C0XF0
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        C210165176a holder = (C210165176a) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.b.setVisibility(0);
    }

    @Override // X.C0XF0
    public final void LJI(RecyclerView.ViewHolder viewHolder) {
        C210165176a holder = (C210165176a) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.l.c = 0;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ce9, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C210165176a(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x02c7  */
    @Override // X.C0XF0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r27, X.C210148175j r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C176Y.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
    }

    public C176Y(AnonymousClass1792 anonymousClass1792, C177R mListener, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = anonymousClass1792;
        this.c = mListener;
        this.d = dataCenter;
    }
}
