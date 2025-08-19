package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Buj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307500Buj {
    public static final String LIZ(C307460Buf c307460Buf) {
        Intrinsics.checkNotNullParameter(c307460Buf, "<this>");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{tag: ");
        sb2.append(c307460Buf.LIZ);
        sb2.append(' ');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("key: ");
        sb3.append(c307460Buf.LIZIZ);
        sb3.append(' ');
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("result: ");
        sb4.append(c307460Buf.LIZJ);
        sb4.append(' ');
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("reason: ");
        sb5.append(c307460Buf.LIZLLL);
        sb5.append(' ');
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("toast: ");
        sb6.append(c307460Buf.LJ);
        sb6.append('}');
        sb.append(StringBuilderCache.release(sb6));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
