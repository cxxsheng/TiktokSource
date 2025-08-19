package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.OperateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTU {
    public final Aweme LIZ;
    public final OperateType LIZIZ;
    public final boolean LIZJ;

    public C0UTU() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTU)) {
            return false;
        }
        C0UTU c0utu = (C0UTU) obj;
        return Intrinsics.areEqual(this.LIZ, c0utu.LIZ) && this.LIZIZ == c0utu.LIZIZ && this.LIZJ == c0utu.LIZJ;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeUpdateStruct(aweme=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", preload=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTU(Aweme aweme, OperateType type, int i) {
        aweme = (i & 1) != 0 ? null : aweme;
        type = (i & 2) != 0 ? OperateType.DEFAULT : type;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = aweme;
        this.LIZIZ = type;
        this.LIZJ = false;
    }
}
