package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252630iao {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Object LIZLLL;

    public C1252630iao(Map<String, ? extends Object> field) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(field, "field");
        Object obj = field.get("$t");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.LIZ = str;
        Object obj2 = field.get("n");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        this.LIZIZ = str2;
        Object obj3 = field.get("p");
        this.LIZJ = obj3 instanceof String ? (String) obj3 : null;
        this.LIZLLL = field.get("d");
    }
}
