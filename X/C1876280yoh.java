package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yoh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876280yoh {
    public final String LIZ;
    public final Creation LIZIZ;
    public final C0REL LIZJ;
    public final CreationData LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1876280yoh)) {
            return false;
        }
        C1876280yoh c1876280yoh = (C1876280yoh) obj;
        return Intrinsics.areEqual(this.LIZ, c1876280yoh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1876280yoh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1876280yoh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1876280yoh.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Creation creation = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (creation == null ? 0 : creation.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        CreationData creationData = this.LIZLLL;
        return iHashCode2 + (creationData != null ? creationData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceHandlerTaskConfig(shootWay=");
        sb.append(this.LIZ);
        sb.append(", creation=");
        sb.append(this.LIZIZ);
        sb.append(", materials=");
        sb.append(this.LIZJ);
        sb.append(", creationData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1876280yoh(C0REL materials) {
        Intrinsics.checkNotNullParameter(materials, "materials");
        this.LIZ = "";
        this.LIZIZ = null;
        this.LIZJ = materials;
        this.LIZLLL = null;
    }
}
