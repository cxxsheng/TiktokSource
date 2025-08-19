package X;

import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11s8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19678111s8 {
    public final ImageModel LIZ;
    public final ImageModel LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19678111s8)) {
            return false;
        }
        C19678111s8 c19678111s8 = (C19678111s8) obj;
        return Intrinsics.areEqual(this.LIZ, c19678111s8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19678111s8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19678111s8.LIZJ);
    }

    public final int hashCode() {
        ImageModel imageModel = this.LIZ;
        int iHashCode = (imageModel == null ? 0 : imageModel.hashCode()) * 31;
        ImageModel imageModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (imageModel2 == null ? 0 : imageModel2.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonGameStatusInfo(gameStatusImageWhite=");
        sb.append(this.LIZ);
        sb.append(", gameStatusImage=");
        sb.append(this.LIZIZ);
        sb.append(", gameStatusEnum=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19678111s8() {
        this(null, null, 0);
    }

    public C19678111s8(ImageModel imageModel, ImageModel imageModel2, Integer num) {
        this.LIZ = imageModel;
        this.LIZIZ = imageModel2;
        this.LIZJ = num;
    }
}
