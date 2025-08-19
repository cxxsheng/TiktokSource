package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15T5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15T5 implements C0DU7 {
    public final boolean a;
    public final C20565815Sr b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15T5)) {
            return false;
        }
        C15T5 c15t5 = (C15T5) obj;
        return this.a == c15t5.a && Intrinsics.areEqual(this.b, c15t5.b);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        C20565815Sr c20565815Sr = this.b;
        return i + (c20565815Sr == null ? 0 : c20565815Sr.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEmptyVO(withMeanless=");
        sb.append(this.a);
        sb.append(", commentMeanlessVo=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C15T5(C20565815Sr c20565815Sr, boolean z) {
        this.a = z;
        this.b = c20565815Sr;
    }
}
