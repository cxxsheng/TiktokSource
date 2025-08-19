package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644440sml {
    public IImageModel LIZ;
    public String LIZIZ;
    public int LIZJ;

    public C1644440sml() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1644440sml)) {
            return false;
        }
        C1644440sml c1644440sml = (C1644440sml) obj;
        return Intrinsics.areEqual(this.LIZ, c1644440sml.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1644440sml.LIZIZ) && this.LIZJ == c1644440sml.LIZJ;
    }

    public final int hashCode() {
        IImageModel iImageModel = this.LIZ;
        int iHashCode = (iImageModel == null ? 0 : iImageModel.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftShowInfo(icon=");
        sb.append(this.LIZ);
        sb.append(", giftName=");
        sb.append(this.LIZIZ);
        sb.append(", scrollCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1644440sml(IImageModel iImageModel, String str, int i) {
        iImageModel = (i & 1) != 0 ? null : iImageModel;
        str = (i & 2) != 0 ? null : str;
        this.LIZ = iImageModel;
        this.LIZIZ = str;
        this.LIZJ = 0;
    }
}
