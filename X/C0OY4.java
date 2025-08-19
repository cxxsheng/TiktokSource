package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OY4, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OY4 {
    public final C0OV4 LIZ;
    public final InterfaceC2346371GmG LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OY4)) {
            return false;
        }
        C0OY4 c0oy4 = (C0OY4) obj;
        return Intrinsics.areEqual(this.LIZ, c0oy4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0oy4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0oy4.LIZJ) && this.LIZLLL == c0oy4.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveListUpdateMessageInterceptorInfo(msgInterceptor=");
        sb.append(this.LIZ);
        sb.append(", optMsgInterceptor=");
        sb.append(this.LIZIZ);
        sb.append(", targetRoomId=");
        sb.append(this.LIZJ);
        sb.append(", isContainerRoom=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0OY4(C0OV4 msgInterceptor, InterfaceC2346371GmG optMsgInterceptor, String str, boolean z) {
        Intrinsics.checkNotNullParameter(msgInterceptor, "msgInterceptor");
        Intrinsics.checkNotNullParameter(optMsgInterceptor, "optMsgInterceptor");
        this.LIZ = msgInterceptor;
        this.LIZIZ = optMsgInterceptor;
        this.LIZJ = str;
        this.LIZLLL = z;
    }
}
