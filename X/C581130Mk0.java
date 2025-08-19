package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mk0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581130Mk0 {
    public final C581230MkA LIZ;
    public final SystemContent LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C581130Mk0)) {
            return false;
        }
        C581130Mk0 c581130Mk0 = (C581130Mk0) obj;
        return Intrinsics.areEqual(this.LIZ, c581130Mk0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c581130Mk0.LIZIZ) && this.LIZJ == c581130Mk0.LIZJ;
    }

    public final int hashCode() {
        C581230MkA c581230MkA = this.LIZ;
        int iHashCode = (c581230MkA == null ? 0 : c581230MkA.hashCode()) * 31;
        SystemContent systemContent = this.LIZIZ;
        return ((iHashCode + (systemContent != null ? systemContent.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeInfo(tipsInfo=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C581130Mk0(C581230MkA c581230MkA) {
        this(c581230MkA, null, 0);
    }

    public C581130Mk0(C581230MkA c581230MkA, SystemContent systemContent, int i) {
        this.LIZ = c581230MkA;
        this.LIZIZ = systemContent;
        this.LIZJ = i;
    }
}
