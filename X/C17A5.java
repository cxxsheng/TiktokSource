package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.revlink.impl.behavior.IconResMode;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17A5, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17A5 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final IconResMode LIZ;
    public final IImageModel LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17A5)) {
            return false;
        }
        C17A5 c17a5 = (C17A5) obj;
        return this.LIZ == c17a5.LIZ && Intrinsics.areEqual(this.LIZIZ, c17a5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c17a5.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IImageModel iImageModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconRes(mode=");
        sb.append(this.LIZ);
        sb.append(", image=");
        sb.append(this.LIZIZ);
        sb.append(", drawable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C17A5(IconResMode mode, IImageModel iImageModel, Integer num) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.LIZ = mode;
        this.LIZIZ = iImageModel;
        this.LIZJ = num;
    }
}
