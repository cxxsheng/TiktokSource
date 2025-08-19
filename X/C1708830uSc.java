package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uSc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708830uSc {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public final C1708260uRh LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1708830uSc)) {
            return false;
        }
        C1708830uSc c1708830uSc = (C1708830uSc) obj;
        return this.LIZ == c1708830uSc.LIZ && Intrinsics.areEqual(this.LIZIZ, c1708830uSc.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1708260uRh c1708260uRh = this.LIZIZ;
        return i + (c1708260uRh == null ? 0 : c1708260uRh.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatRoomQueryRecEmojiResponse(status=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1708830uSc(int i, C1708260uRh c1708260uRh) {
        this.LIZ = i;
        this.LIZIZ = c1708260uRh;
    }
}
