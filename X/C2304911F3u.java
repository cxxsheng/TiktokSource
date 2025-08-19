package X;

import Y.AObjectS527S0100000_50;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304911F3u<Output> implements InterfaceC2304871F3q<Output> {
    public final String LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\'');
        sb.append(this.LIZ);
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }

    public C2304911F3u(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.LIZ = string;
        if (string.length() > 0) {
            if (!C2304921F3v.LIZ(string.charAt(0))) {
                if (!C2304921F3v.LIZ(string.charAt(string.length() - 1))) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("String '");
                sb.append(string);
                sb.append("' ends with a digit");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("String '");
            sb2.append(string);
            sb2.append("' starts with a digit");
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        "Empty string is not allowed".toString();
        throw new IllegalArgumentException("Empty string is not allowed");
    }

    @Override // X.InterfaceC2304871F3q
    public final Object LIZ(CharSequence input, C1F45 c1f45, final int i) {
        Intrinsics.checkNotNullParameter(input, "input");
        final String str = (String) input;
        if (this.LIZ.length() + i > str.length()) {
            return C2304881F3r.LIZ(i, new AObjectS527S0100000_50(this, 2));
        }
        int length = this.LIZ.length();
        for (final int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i + i2) != this.LIZ.charAt(i2)) {
                return C2304881F3r.LIZ(i, new Function0() { // from class: X.1F3t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        C2304911F3u this$0 = this.a;
                        CharSequence input2 = str;
                        int i3 = i;
                        int i4 = i2;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(input2, "$input");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Expected ");
                        sb.append(this$0.LIZ);
                        sb.append(" but got ");
                        sb.append(input2.subSequence(i3, i4 + i3 + 1).toString());
                        return StringBuilderCache.release(sb);
                    }
                });
            }
        }
        return Integer.valueOf(i + this.LIZ.length());
    }
}
