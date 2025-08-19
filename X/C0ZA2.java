package X;

import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZA2, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZA2 {
    public final String LIZ;
    public final CopyOnWriteArraySet<C0Z98> LIZIZ;

    public C0ZA2(String tabLabelName) {
        Intrinsics.checkNotNullParameter(tabLabelName, "tabLabelName");
        this.LIZ = tabLabelName;
        this.LIZIZ = new CopyOnWriteArraySet<>();
    }
}
