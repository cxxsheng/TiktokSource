package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966470b9G {
    public final boolean LIZ;
    public final IImageModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966470b9G)) {
            return false;
        }
        C966470b9G c966470b9G = (C966470b9G) obj;
        return this.LIZ == c966470b9G.LIZ && Intrinsics.areEqual(this.LIZIZ, c966470b9G.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        IImageModel iImageModel = this.LIZIZ;
        return i + (iImageModel == null ? 0 : iImageModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LightInfoData(isOn=");
        sb.append(this.LIZ);
        sb.append(", image=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C966470b9G() {
        this(false, null);
    }

    public C966470b9G(boolean z, IImageModel iImageModel) {
        this.LIZ = z;
        this.LIZIZ = iImageModel;
    }
}
