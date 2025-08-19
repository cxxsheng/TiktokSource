package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12a8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19821312a8 extends AbstractC19823412aT {
    public final String[] LIZ;
    public final int LIZIZ;

    @Override // X.AbstractC19823412aT
    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FirstToShowCoexist ");
        sb.append(ArraysKt___ArraysKt.joinToString$default(this.LIZ, ", ", "(", ")", 0, (CharSequence) null, (Function1) null, 56, (Object) null));
        return StringBuilderCache.release(sb);
    }

    public C19821312a8(String... whitelistIds) {
        Intrinsics.checkNotNullParameter(whitelistIds, "whitelistIds");
        this.LIZ = whitelistIds;
        this.LIZIZ = 1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19821312a8)) {
            return false;
        }
        return Arrays.equals(this.LIZ, ((C19821312a8) obj).LIZ);
    }
}
