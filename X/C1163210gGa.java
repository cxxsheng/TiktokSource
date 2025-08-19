package X;

import android.view.View;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163210gGa extends AbstractC1163050gGK {
    public final Map<Integer, View> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1163210gGa(SearchComponentContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LinkedHashMap();
    }

    public final <T extends View> T LIZ(int i) {
        T t2;
        Object obj = ((LinkedHashMap) this.b).get(Integer.valueOf(i));
        if (!(obj instanceof View) || (t2 = (T) obj) == null) {
            T t3 = (T) this.a.LIZ.findViewById(i);
            this.b.put(Integer.valueOf(i), t3);
            return t3;
        }
        return t2;
    }
}
