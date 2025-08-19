package X;

import android.util.SparseArray;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dj1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065520dj1 {
    public final SparseArray<View> LIZ;
    public final View LIZIZ;

    public C1065520dj1(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZIZ = itemView;
        this.LIZ = new SparseArray<>();
    }

    public final <V extends View> V LIZ(int i) {
        V v = (V) this.LIZ.get(i);
        if (v == null) {
            v = (V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, i);
        }
        this.LIZ.put(i, v);
        if (v instanceof View) {
            return v;
        }
        return null;
    }

    public final <V extends View> V LIZIZ(int i) {
        V v = (V) this.LIZ.get(i);
        if (v == null) {
            v = (V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, i);
        }
        this.LIZ.put(i, v);
        if (v != null) {
            return v;
        }
        throw new NullPointerException("null cannot be cast to non-null type V");
    }
}
