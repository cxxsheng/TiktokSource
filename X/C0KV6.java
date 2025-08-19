package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KV6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KV6 {
    public final C0KV9 LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C0KV3 LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;
    public final WeakReference<C0KV7> LJII;

    public C0KV6(C0KV9 downloadContext, C0KV7 c0kv7) {
        Intrinsics.checkNotNullParameter(downloadContext, "downloadContext");
        this.LIZ = downloadContext;
        String str = downloadContext.LIZJ;
        this.LIZIZ = str == null ? "" : str;
        String str2 = downloadContext.LJII;
        this.LIZJ = str2 != null ? str2 : "";
        this.LIZLLL = downloadContext.LJIIIIZZ;
        this.LJ = downloadContext.LJFF;
        String str3 = downloadContext.LJI;
        this.LJFF = str3 == null ? C0KV4.LIZ : str3;
        this.LJI = downloadContext.LIZLLL;
        this.LJII = new WeakReference<>(c0kv7);
    }
}
