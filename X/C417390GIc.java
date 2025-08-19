package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417390GIc extends C0GKX {
    public final LocalAigcProcessResponse LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C417390GIc) && Intrinsics.areEqual(this.LIZ, ((C417390GIc) obj).LIZ);
    }

    public final int hashCode() {
        LocalAigcProcessResponse localAigcProcessResponse = this.LIZ;
        if (localAigcProcessResponse == null) {
            return 0;
        }
        return localAigcProcessResponse.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SUCCESS(result=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C417390GIc() {
        this(null);
    }

    public C417390GIc(LocalAigcProcessResponse localAigcProcessResponse) {
        this.LIZ = localAigcProcessResponse;
    }
}
