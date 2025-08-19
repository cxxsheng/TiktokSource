package X;

import com.bytedance.creationkit.jni.NPError;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771300U7h extends AbstractC771380U7p {
    public final NPError LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C771300U7h) && Intrinsics.areEqual(this.LIZ, ((C771300U7h) obj).LIZ);
    }

    public final int hashCode() {
        NPError nPError = this.LIZ;
        if (nPError == null) {
            return 0;
        }
        return nPError.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateApplyFail(error=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C771300U7h(NPError nPError) {
        this.LIZ = nPError;
    }
}
