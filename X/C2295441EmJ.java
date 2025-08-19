package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295441EmJ {
    public final Map<Object, C2295431EmI<Object>> LIZ;

    public C2295441EmJ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = Collections.synchronizedMap(new IdentityHashMap());
    }
}
