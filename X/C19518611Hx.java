package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19518611Hx {
    public final String LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19518611Hx)) {
            return false;
        }
        C19518611Hx c19518611Hx = (C19518611Hx) obj;
        return Intrinsics.areEqual(this.LIZ, c19518611Hx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19518611Hx.LIZIZ) && this.LIZJ == c19518611Hx.LIZJ && this.LIZLLL == c19518611Hx.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        int i = this.LIZJ ? 1231 : 1237;
        long j = this.LIZLLL;
        return ((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameShareCardRoomReqHistory(conversationId=");
        sb.append(this.LIZ);
        sb.append(", msgUuid=");
        sb.append(this.LIZIZ);
        sb.append(", requesting=");
        sb.append(this.LIZJ);
        sb.append(", lastTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19518611Hx(String str, String msgUuid) {
        Intrinsics.checkNotNullParameter(msgUuid, "msgUuid");
        this.LIZ = str;
        this.LIZIZ = msgUuid;
        this.LIZJ = true;
        this.LIZLLL = 0L;
    }
}
