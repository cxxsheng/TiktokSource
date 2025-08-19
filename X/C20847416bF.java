package X;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16bF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20847416bF {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public HashMap<String, String> LJFF;

    public C20847416bF(int i, String clientKey, String authId, String schema, List scopes) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(authId, "authId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = clientKey;
        this.LIZIZ = scopes;
        this.LIZJ = authId;
        this.LIZLLL = i;
        this.LJ = schema;
    }
}
