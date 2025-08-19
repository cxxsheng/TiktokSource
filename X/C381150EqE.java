package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EqE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381150EqE<V> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Map<String, V> LIZ;
    public final Exception LIZIZ;
    public final C381240EqN LIZJ;

    public C381150EqE(Exception exc, Map valueMap) {
        Intrinsics.checkNotNullParameter(valueMap, "valueMap");
        this.LIZ = valueMap;
        this.LIZIZ = exc;
        this.LIZJ = new C381240EqN();
    }
}
