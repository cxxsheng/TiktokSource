package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.Deque;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176X, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C176X extends C0XF0<C210148175j, C176Z> {
    public final AnonymousClass1792 b;
    public final InterfaceC210188176x c;
    public final DataCenter d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    @Override // X.C0XF0
    public final void LJI(RecyclerView.ViewHolder viewHolder) {
        C176Z holder = (C176Z) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.p.c = 0;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Deque<View> deque;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.f) {
            C210166176b.s.getClass();
            C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
            if (c210166176bLIZIZ != null && (deque = c210166176bLIZIZ.e) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = (View) ((LinkedList) deque).poll()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new RecyclerView.LayoutParams(-1, UtilityKotlinExtentionsKt.LJIIJ(66)));
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cc2, parent, false);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cc2, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C176Z(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.d, this.e, this.g);
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0290  */
    @Override // X.C0XF0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r25, X.C210148175j r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C176X.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
    }

    public /* synthetic */ C176X(AnonymousClass1792 anonymousClass1792, InterfaceC210188176x interfaceC210188176x, DataCenter dataCenter, boolean z, int i) {
        this(anonymousClass1792, interfaceC210188176x, dataCenter, false, false, (i & 32) != 0 ? false : z);
    }

    public C176X(AnonymousClass1792 anonymousClass1792, InterfaceC210188176x mListener, DataCenter dataCenter, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.b = anonymousClass1792;
        this.c = mListener;
        this.d = dataCenter;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }
}
