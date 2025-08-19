package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2Y, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E2Y {
    public final Map<String, Object> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public C0E2Y(String name, int i, int i2, String eventName, Map fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = fields;
        this.LIZIZ = name;
        this.LIZJ = eventName;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
