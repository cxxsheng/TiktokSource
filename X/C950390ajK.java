package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ajK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950390ajK {
    public final Boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Object LIZLLL;
    public final Object LJ;
    public final Object LJFF;
    public final Boolean LJI;
    public final Boolean LJII;
    public final Boolean LJIIIIZZ;
    public final Integer LJIIIZ;
    public final String LJIIJ;
    public final Double LJIIJJI;

    public /* synthetic */ C950390ajK(Boolean bool, String str, String str2, Object obj, Object obj2, Object obj3, int i) {
        this((i & 1) != 0 ? null : bool, str, str2, (i & 8) != 0 ? null : obj, (i & 16) != 0 ? null : obj2, (i & 32) != 0 ? null : obj3, null, null, null, null, null, null);
    }

    public C950390ajK(Boolean bool, String url, String method, Object obj, Object obj2, Object obj3, Boolean bool2, Boolean bool3, Boolean bool4, Integer num, String str, Double d) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = bool;
        this.LIZIZ = url;
        this.LIZJ = method;
        this.LIZLLL = obj;
        this.LJ = obj2;
        this.LJFF = obj3;
        this.LJI = bool2;
        this.LJII = bool3;
        this.LJIIIIZZ = bool4;
        this.LJIIIZ = num;
        this.LJIIJ = str;
        this.LJIIJJI = d;
    }
}
