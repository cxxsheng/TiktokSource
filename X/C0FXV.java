package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXV, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FXV {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FXV)) {
            return false;
        }
        C0FXV c0fxv = (C0FXV) obj;
        return this.LIZ == c0fxv.LIZ && Intrinsics.areEqual(this.LIZIZ, c0fxv.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrgeReplyClickEvent(urgeCommitType=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FXV(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
