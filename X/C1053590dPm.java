package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053590dPm {
    public final Context LIZ;
    public final int LIZIZ;
    public volatile boolean LIZJ;
    public final Map<C1053760dQ3, Drawable> LIZLLL;

    public final int hashCode() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CtxCache {");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(((ConcurrentHashMap) this.LIZLLL).size());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1053590dPm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = context.hashCode();
        this.LIZLLL = new ConcurrentHashMap();
        this.LIZJ = true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1053590dPm)) {
            return false;
        }
        return Intrinsics.areEqual(((C1053590dPm) obj).LIZ, this.LIZ);
    }

    public final boolean LIZ(final int i, final int i2, final CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        if (!this.LIZJ) {
            return false;
        }
        Object obj = new Object(colorMode, i, i2) { // from class: X.0dQ3
            public final CommentColorMode LIZ;
            public final int LIZIZ;
            public final int LIZJ;
            public final int LIZLLL;

            public final int hashCode() {
                return this.LIZLLL;
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CacheKey {");
                sb.append(this.LIZLLL);
                sb.append(", ");
                sb.append(this.LIZ);
                sb.append(", ");
                sb.append(this.LIZIZ);
                sb.append(", ");
                sb.append(this.LIZJ);
                sb.append('}');
                return StringBuilderCache.release(sb);
            }

            public final boolean equals(Object obj2) {
                if (!(obj2 instanceof C1053760dQ3)) {
                    return false;
                }
                C1053760dQ3 c1053760dQ3 = (C1053760dQ3) obj2;
                if (c1053760dQ3.LIZ != this.LIZ || c1053760dQ3.LIZIZ != this.LIZIZ || c1053760dQ3.LIZJ != this.LIZJ) {
                    return false;
                }
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(colorMode, "colorMode");
                this.LIZ = colorMode;
                this.LIZIZ = i;
                this.LIZJ = i2;
                this.LIZLLL = colorMode.hashCode() + i + i2;
            }
        };
        ((ConcurrentHashMap) this.LIZLLL).put(obj, CommentColorUtil.tintDrawable(this.LIZ, i, i2, colorMode));
        return true;
    }
}
