package X;

import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086X, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C086X {
    public final boolean LIZ;
    public final Bundle LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final MutableLiveData<Map<String, String>> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C086X)) {
            return false;
        }
        C086X c086x = (C086X) obj;
        return this.LIZ == c086x.LIZ && Intrinsics.areEqual(this.LIZIZ, c086x.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c086x.LIZJ) && this.LIZLLL == c086x.LIZLLL && Intrinsics.areEqual(this.LJ, c086x.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Bundle bundle = this.LIZIZ;
        int iHashCode = (i + (bundle == null ? 0 : bundle.hashCode())) * 31;
        String str = this.LIZJ;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaLandingModel(isLoaded=");
        sb.append(this.LIZ);
        sb.append(", bundle=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", needRefreshMallPage=");
        sb.append(this.LIZLLL);
        sb.append(", schemaLandingParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C086X(Bundle bundle, String str, boolean z, MutableLiveData schemaLandingParams) {
        Intrinsics.checkNotNullParameter(schemaLandingParams, "schemaLandingParams");
        this.LIZ = true;
        this.LIZIZ = bundle;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = schemaLandingParams;
    }
}
