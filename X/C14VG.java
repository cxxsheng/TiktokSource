package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14VG, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14VG {

    @SerializedName("data_url")
    public final String LIZ;

    @SerializedName("mock_type")
    public final String LIZIZ;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZJ;

    @SerializedName("use_dialog")
    public final boolean LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14VG) {
            return CheckNpe.checkEqual(((C14VG) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiMockPath:%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C14VG(String testDataUrl, String mockType, String path, boolean z) {
        Intrinsics.checkNotNullParameter(testDataUrl, "testDataUrl");
        Intrinsics.checkNotNullParameter(mockType, "mockType");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = testDataUrl;
        this.LIZIZ = mockType;
        this.LIZJ = path;
        this.LIZLLL = z;
    }
}
