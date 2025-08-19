package X;

import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0anR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C952940anR extends C0BF6 {
    public final SparseArray<View> c;
    public final Map<String, Object> d;

    @Override // X.C0BF6
    public final void bind(Object obj, int i) {
    }

    public C952940anR(View view) {
        super(view);
        this.d = new HashMap();
        this.c = new SparseArray<>();
        this.itemView.setTag(this);
    }

    public final <V extends View> V getView(int i) {
        V v = (V) this.c.get(i);
        if (v == null) {
            V v2 = (V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, i);
            this.c.put(i, v2);
            return v2;
        }
        return v;
    }

    public final void j2(int i, String str) {
        ((TextView) getView(i)).setText(str);
    }
}
