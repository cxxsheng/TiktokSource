package X;

import com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777230UUc {
    public final String LIZ;
    public final Long LIZIZ;
    public final boolean LIZJ;
    public final IASRModelManager$ModelStatus LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777230UUc)) {
            return false;
        }
        C777230UUc c777230UUc = (C777230UUc) obj;
        return Intrinsics.areEqual(this.LIZ, c777230UUc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777230UUc.LIZIZ) && this.LIZJ == c777230UUc.LIZJ && this.LIZLLL == c777230UUc.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return ((((iHashCode + (l != null ? l.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModelInfo(modelPath=");
        sb.append(this.LIZ);
        sb.append(", modelVersion=");
        sb.append(this.LIZIZ);
        sb.append(", isValid=");
        sb.append(this.LIZJ);
        sb.append(", status=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777230UUc(String str, Long l, boolean z, IASRModelManager$ModelStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = z;
        this.LIZLLL = status;
    }
}
