package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.bean.AICreationArtStyleKeywordType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421110GWk {
    public final AICreationArtStyleKeywordType LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationArtStyleKeyword(type=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return false;
        }
        return super.equals(obj);
    }

    public C421110GWk(AICreationArtStyleKeywordType type, String content) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = type;
        this.LIZIZ = content;
    }
}
