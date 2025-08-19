package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QNN, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QNN {
    public final MyMediaModel LIZ;
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QNN)) {
            return false;
        }
        C0QNN c0qnn = (C0QNN) obj;
        return Intrinsics.areEqual(this.LIZ, c0qnn.LIZ) && this.LIZIZ == c0qnn.LIZIZ;
    }

    public final int hashCode() {
        MyMediaModel myMediaModel = this.LIZ;
        int iHashCode = myMediaModel == null ? 0 : myMediaModel.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewSmartBtnMediaState(media=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0QNN(MyMediaModel myMediaModel, long j) {
        this.LIZ = myMediaModel;
        this.LIZIZ = j;
    }
}
