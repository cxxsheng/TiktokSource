package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRN, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TRN {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TRN)) {
            return false;
        }
        C0TRN c0trn = (C0TRN) obj;
        return Intrinsics.areEqual(this.LIZ, c0trn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0trn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0trn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0trn.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiMaterialsFrameCheckPack(uuid=");
        sb.append(this.LIZ);
        sb.append(", videoId=");
        sb.append(this.LIZIZ);
        sb.append(", imageUri=");
        sb.append(this.LIZJ);
        sb.append(", isImageCoverItem=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TRN(String uuid, String str, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = uuid;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = bool;
    }
}
