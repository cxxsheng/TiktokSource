package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DlO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269391DlO {
    public final Context LIZ;
    public final String LIZIZ;
    public final Uri LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final Function0<Unit> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2269391DlO)) {
            return false;
        }
        C2269391DlO c2269391DlO = (C2269391DlO) obj;
        return Intrinsics.areEqual(this.LIZ, c2269391DlO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2269391DlO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2269391DlO.LIZJ) && this.LIZLLL == c2269391DlO.LIZLLL && this.LJ == c2269391DlO.LJ && Intrinsics.areEqual(this.LJFF, c2269391DlO.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31;
        Function0<Unit> function0 = this.LJFF;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaFromDolphinConfig(context=");
        sb.append(this.LIZ);
        sb.append(", jsUrl=");
        sb.append(this.LIZIZ);
        sb.append(", uri=");
        sb.append(this.LIZJ);
        sb.append(", fromDeepLink=");
        sb.append(this.LIZLLL);
        sb.append(", interceptorTime=");
        sb.append(this.LJ);
        sb.append(", callback=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2269391DlO(Context context, String jsUrl, Uri uri, boolean z, int i, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsUrl, "jsUrl");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = context;
        this.LIZIZ = jsUrl;
        this.LIZJ = uri;
        this.LIZLLL = z;
        this.LJ = i;
        this.LJFF = function0;
    }
}
