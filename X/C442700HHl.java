package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442700HHl implements Comparable<C442700HHl> {
    public final int a;
    public final int b;

    public final int hashCode() {
        throw new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = C442710HHm.LIZ[this.b];
        sb.append(this.a / i);
        sb.append('.');
        sb.append(StringsKt__StringsKt.removePrefix(String.valueOf(i + (this.a % i)), (CharSequence) ProfileManager.VERSION));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final int LIZIZ(int i) {
        int i2 = this.b;
        if (i == i2) {
            return this.a;
        }
        int[] iArr = C442710HHm.LIZ;
        if (i > i2) {
            return iArr[i - i2] * this.a;
        }
        return this.a / iArr[i2 - i];
    }

    @Override // java.lang.Comparable
    public final int compareTo(C442700HHl c442700HHl) {
        C442700HHl other = c442700HHl;
        Intrinsics.checkNotNullParameter(other, "other");
        int iMax = Math.max(this.b, other.b);
        return Intrinsics.compare(LIZIZ(iMax), other.LIZIZ(iMax));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C442700HHl) {
            C442700HHl other = (C442700HHl) obj;
            Intrinsics.checkNotNullParameter(other, "other");
            int iMax = Math.max(this.b, other.b);
            if (Intrinsics.compare(LIZIZ(iMax), other.LIZIZ(iMax)) == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C442700HHl(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i2 >= 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Digits must be non-negative, but was ");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
