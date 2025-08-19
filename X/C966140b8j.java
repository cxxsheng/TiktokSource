package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966140b8j {
    public final IImageModel LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C966140b8j) && Intrinsics.areEqual(this.LIZ, ((C966140b8j) obj).LIZ);
    }

    public final int hashCode() {
        IImageModel iImageModel = this.LIZ;
        if (iImageModel == null) {
            return 0;
        }
        return iImageModel.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftBottomLabelInfo(bottomLabel=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C966140b8j() {
        this(null);
    }

    public C966140b8j(IImageModel iImageModel) {
        this.LIZ = iImageModel;
    }
}
