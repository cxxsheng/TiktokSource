package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881980yxt {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("shoot_position")
    public final ShootPositionCommon.ShootPosition LIZIZ;

    @SerializedName("enter_from")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1881980yxt)) {
            return false;
        }
        C1881980yxt c1881980yxt = (C1881980yxt) obj;
        return Intrinsics.areEqual(this.LIZ, c1881980yxt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1881980yxt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1881980yxt.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ShootPositionCommon.ShootPosition shootPosition = this.LIZIZ;
        int iHashCode2 = (iHashCode + (shootPosition == null ? 0 : shootPosition.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateCameraPositionJSResult(type=");
        sb.append(this.LIZ);
        sb.append(", shootPosition=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final ShootPositionCommon.ShootPosition LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1881980yxt() {
        this(null, null, null);
    }

    public C1881980yxt(String str, ShootPositionCommon.ShootPosition shootPosition, String str2) {
        this.LIZ = str;
        this.LIZIZ = shootPosition;
        this.LIZJ = str2;
    }
}
