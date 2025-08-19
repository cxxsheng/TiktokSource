package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14VH, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14VH {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("data_url")
    public final String LIZIZ;

    @SerializedName("test_data")
    public final String LIZJ;

    @SerializedName("effect_immediately")
    public final boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14VH) {
            return CheckNpe.checkEqual(((C14VH) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SchemaMessageBean:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C14VH(String messageName, String messageDataUrl, String testData, boolean z) {
        Intrinsics.checkNotNullParameter(messageName, "messageName");
        Intrinsics.checkNotNullParameter(messageDataUrl, "messageDataUrl");
        Intrinsics.checkNotNullParameter(testData, "testData");
        this.LIZ = messageName;
        this.LIZIZ = messageDataUrl;
        this.LIZJ = testData;
        this.LIZLLL = z;
    }
}
