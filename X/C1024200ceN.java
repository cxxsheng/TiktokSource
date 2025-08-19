package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0ceN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024200ceN {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Function0<Long> LIZLLL;

    public final long LIZ(Object thisRef, KProperty<?> property) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Function0<Long> function0 = this.LIZLLL;
        if (function0 != null) {
            jLongValue = function0.invoke().longValue();
        } else {
            jLongValue = 0;
        }
        return C435101fu.LIZ(this.LIZIZ, this.LIZJ).getLong(this.LIZ, jLongValue);
    }

    public final void LIZIZ(Object thisRef, KProperty<?> property, long j) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        C435101fu.LIZ(this.LIZIZ, this.LIZJ).storeLong(this.LIZ, j);
    }

    public /* synthetic */ C1024200ceN(int i, String str, String str2, boolean z) {
        this(str, (i & 2) != 0 ? "" : str2, (Function0) null, (i & 4) != 0 ? false : z);
    }

    public C1024200ceN(String key, String repoName, Function0 function0, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = key;
        this.LIZIZ = repoName;
        this.LIZJ = z;
        this.LIZLLL = function0;
    }
}
