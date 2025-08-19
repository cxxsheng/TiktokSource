package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CuQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332790CuQ {
    public final int LIZ;
    public int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<String> LJ;

    public final String LIZ(int i) {
        String str;
        List<String> list = this.LJ;
        if (list != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(list, i - this.LIZ)) != null && str.length() > 0) {
            return str;
        }
        return this.LIZJ;
    }

    public C332790CuQ(String label, int i, int i2, String str, List list) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = label;
        this.LIZLLL = str;
        this.LJ = list;
    }
}
