package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kmv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C531980Kmv<T> {
    public final String LIZ;
    public final boolean LIZIZ;
    public final T LIZJ;
    public final Function1<String, T> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C531980Kmv(String key, boolean z, T t2, Function1<? super String, ? extends T> covertRules) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(covertRules, "covertRules");
        this.LIZ = key;
        this.LIZIZ = z;
        this.LIZJ = t2;
        this.LIZLLL = covertRules;
    }
}
