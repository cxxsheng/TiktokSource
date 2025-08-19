package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269570Aae {
    public final String LIZ;
    public final IImageModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C269570Aae)) {
            return false;
        }
        C269570Aae c269570Aae = (C269570Aae) obj;
        return Intrinsics.areEqual(this.LIZ, c269570Aae.LIZ) && Intrinsics.areEqual(this.LIZIZ, c269570Aae.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        IImageModel iImageModel = this.LIZIZ;
        return iHashCode + (iImageModel != null ? iImageModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiChorusUserInfo(userId=");
        sb.append(this.LIZ);
        sb.append(", avatar=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C269570Aae() {
        this(null, null);
    }

    public C269570Aae(IImageModel iImageModel, String str) {
        this.LIZ = str;
        this.LIZIZ = iImageModel;
    }
}
