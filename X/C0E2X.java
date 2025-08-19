package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2X, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E2X {
    public final Map<String, Object> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;

    public C0E2X(int i, int i2, String name, String icon, String eventName, Map fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = fields;
        this.LIZIZ = name;
        this.LIZJ = icon;
        this.LIZLLL = eventName;
        this.LJ = i;
        this.LJFF = i2;
    }
}
