package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C298130Bfc {
    public final String LIZ;
    public final Function1<C16JU, Unit> LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C298130Bfc() {
        this(null, 0 == true ? 1 : 0, 0, 0 == true ? 1 : 0, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C298130Bfc) {
            return CheckNpe.checkEqual(((C298130Bfc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiSearchBottomDialogParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C298130Bfc(String str, Function1 function1, int i, String str2, int i2) {
        LinkedHashMap linkedHashMap;
        int i3 = i;
        AFLambdaS358S0000000_6 aFLambdaS358S0000000_6 = function1;
        String str3 = (i2 & 1) != 0 ? "" : str;
        aFLambdaS358S0000000_6 = (i2 & 2) != 0 ? AFLambdaS358S0000000_6.get$arr$(286) : aFLambdaS358S0000000_6;
        i3 = (i2 & 8) != 0 ? 0 : i3;
        String str4 = (i2 & 16) == 0 ? str2 : "";
        if ((i2 & 32) != 0) {
            linkedHashMap = new LinkedHashMap();
        } else {
            linkedHashMap = null;
        }
        this(str3, aFLambdaS358S0000000_6, false, i3, str4, linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C298130Bfc(String selectPoiId, Function1<? super C16JU, Unit> selectCallBack, boolean z, int i, String locationTitle, Map<String, String> mobParams) {
        Intrinsics.checkNotNullParameter(selectPoiId, "selectPoiId");
        Intrinsics.checkNotNullParameter(selectCallBack, "selectCallBack");
        Intrinsics.checkNotNullParameter(locationTitle, "locationTitle");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = selectPoiId;
        this.LIZIZ = selectCallBack;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = locationTitle;
        this.LJFF = mobParams;
    }
}
