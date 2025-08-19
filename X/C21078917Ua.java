package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21078917Ua {
    public final String LIZ;
    public final String LIZIZ;

    public final void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C20878916gK.LIZ(this.LIZ, LJ(message));
    }

    public final void LIZIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C20878916gK.LJ(this.LIZ, LJ(message));
    }

    public final void LIZJ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C20878916gK.LIZIZ(this.LIZ, this.LIZIZ, throwable);
    }

    public final void LIZLLL(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C20878916gK.LJIIIIZZ(this.LIZ, LJ(message));
    }

    public final String LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(' ');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C21078917Ua(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(Integer.toHexString(hashCode()));
            sb.append(']');
            str = StringBuilderCache.release(sb);
        }
        this.LIZIZ = str;
    }
}
