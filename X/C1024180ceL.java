package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0ceL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024180ceL {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Function0<String> LIZLLL;

    public final String LIZ(Object thisRef, KProperty<?> property) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Function0<String> function0 = this.LIZLLL;
        if (function0 == null || (strInvoke = function0.invoke()) == null) {
            strInvoke = "";
        }
        String string = C435101fu.LIZ(this.LIZIZ, this.LIZJ).getString(this.LIZ, strInvoke);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public C1024180ceL(int i, String key, boolean z) {
        String repoName;
        if ((i & 2) != 0) {
            repoName = "";
        } else {
            repoName = null;
        }
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = key;
        this.LIZIZ = repoName;
        this.LIZJ = z;
        this.LIZLLL = null;
    }

    public final void LIZIZ(Object thisRef, KProperty<?> property, String value) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.length() == 0) {
            C435101fu.LIZ(this.LIZIZ, this.LIZJ).erase(this.LIZ);
        } else {
            C435101fu.LIZ(this.LIZIZ, this.LIZJ).storeString(this.LIZ, value);
        }
    }
}
