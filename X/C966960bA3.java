package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bA3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966960bA3 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("allow_list")
    public final ArrayList<String> LIZIZ;

    @SerializedName("block_list")
    public final ArrayList<String> LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C966960bA3) {
            return CheckNpe.checkEqual(((C966960bA3) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BdpWebGLUserTransferConfig$WebGLUserTransferConfig:%s,%s,%s", LIZLLL());
    }

    public final ArrayList<String> LIZ() {
        return this.LIZIZ;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C966960bA3() {
        this(false, new ArrayList(), new ArrayList());
    }

    public C966960bA3(boolean z, ArrayList<String> allowList, ArrayList<String> blockList) {
        Intrinsics.checkNotNullParameter(allowList, "allowList");
        Intrinsics.checkNotNullParameter(blockList, "blockList");
        this.LIZ = z;
        this.LIZIZ = allowList;
        this.LIZJ = blockList;
    }
}
