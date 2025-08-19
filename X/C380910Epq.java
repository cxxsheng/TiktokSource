package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Epq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380910Epq {
    public static final /* synthetic */ int LJ = 0;
    public final List<String> LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final Map<String, InterfaceC375520Eh9> LIZLLL;

    static {
        new C380920Epr();
    }

    public C380910Epq(String source, List uids, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(uids, "uids");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = uids;
        this.LIZIZ = z;
        this.LIZJ = source;
        this.LIZLLL = map;
    }
}
