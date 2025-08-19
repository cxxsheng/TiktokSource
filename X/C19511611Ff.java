package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.11Ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19511611Ff {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Function0<Boolean> LIZLLL;

    public final boolean LIZ(Object thisRef, KProperty<?> property) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Function0<Boolean> function0 = this.LIZLLL;
        if (function0 != null) {
            zBooleanValue = function0.invoke().booleanValue();
        } else {
            zBooleanValue = false;
        }
        return C435101fu.LIZ(this.LIZIZ, this.LIZJ).getBoolean(this.LIZ, zBooleanValue);
    }

    public final void LIZIZ(Object thisRef, KProperty<?> property, boolean z) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        C435101fu.LIZ(this.LIZIZ, this.LIZJ).storeBoolean(this.LIZ, z);
    }

    public C19511611Ff(int i, String key, String repoName, boolean z) {
        repoName = (i & 2) != 0 ? "" : repoName;
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = key;
        this.LIZIZ = repoName;
        this.LIZJ = z;
        this.LIZLLL = null;
    }
}
