package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.api.InternalErrorCode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Q5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12Q5 {
    public final String LIZ;
    public final InternalErrorCode LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12Q5)) {
            return false;
        }
        C12Q5 c12q5 = (C12Q5) obj;
        return Intrinsics.areEqual(this.LIZ, c12q5.LIZ) && this.LIZIZ == c12q5.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrepareApkResult(data=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C12Q5(String str, InternalErrorCode code) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZ = str;
        this.LIZIZ = code;
    }
}
