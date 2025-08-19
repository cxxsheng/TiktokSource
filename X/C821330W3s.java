package X;

import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821330W3s {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final Map<String, String> LJI;

    public C821330W3s(C821320W3r c821320W3r) {
        this.LIZ = c821320W3r.LIZ;
        this.LIZIZ = c821320W3r.LIZIZ;
        this.LIZJ = c821320W3r.LIZJ;
        this.LIZLLL = c821320W3r.LIZLLL;
        this.LJ = c821320W3r.LJ;
        this.LJFF = c821320W3r.LJFF;
        this.LJI = c821320W3r.LJI;
    }

    @JvmStatic
    public static final C821330W3s LIZ(int i, String event, String str, Function1 block) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(block, "block");
        C821320W3r c821320W3r = new C821320W3r(event, i, str);
        block.invoke(c821320W3r);
        return new C821330W3s(c821320W3r);
    }
}
