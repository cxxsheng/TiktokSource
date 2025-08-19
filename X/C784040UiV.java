package X;

import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784040UiV {
    public final View LIZ;
    public final Map<Integer, View> LIZIZ;
    public Integer LIZJ;

    public C784040UiV(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = root;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZ(int i) {
        View view = (View) ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(i));
        if (view == null) {
            this.LIZ.setVisibility(8);
            return;
        }
        Integer num = this.LIZJ;
        if (num != null && i == num.intValue()) {
            this.LIZ.setVisibility(0);
            view.setVisibility(0);
            return;
        }
        this.LIZ.setVisibility(0);
        Integer num2 = this.LIZJ;
        if (num2 != null) {
            Map<Integer, View> map = this.LIZIZ;
            if (map != null) {
                if (map.containsKey(num2)) {
                    Object obj = ((LinkedHashMap) this.LIZIZ).get(this.LIZJ);
                    Intrinsics.checkNotNull(obj);
                    ((View) obj).setVisibility(8);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
            }
        }
        this.LIZJ = Integer.valueOf(i);
        view.setVisibility(0);
    }
}
