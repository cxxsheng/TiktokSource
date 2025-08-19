package androidx.compose.ui.text.input;

import X.C0FJT;
import X.C0FJU;
import X.C391850FHw;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class TextFieldValue {
    public final C391850FHw LIZ;
    public final long LIZIZ;
    public final C0FJU LIZJ;

    static {
        AFLambdaS421S0000000_8.get$arr$(71);
        AFLambdaS360S0000000_8.get$arr$(116);
    }

    public final int hashCode() {
        int i;
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i2 = C0FJU.LIZJ;
        int i3 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        C0FJU c0fju = this.LIZJ;
        if (c0fju != null) {
            long j2 = c0fju.LIZ;
            i = (int) (j2 ^ (j2 >>> 32));
        } else {
            i = 0;
        }
        return i3 + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextFieldValue(text='");
        sb.append((Object) this.LIZ);
        sb.append("', selection=");
        sb.append((Object) C0FJU.LIZIZ(this.LIZIZ));
        sb.append(", composition=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldValue)) {
            return false;
        }
        long j = this.LIZIZ;
        TextFieldValue textFieldValue = (TextFieldValue) obj;
        long j2 = textFieldValue.LIZIZ;
        int i = C0FJU.LIZJ;
        if (j == j2 && Intrinsics.areEqual(this.LIZJ, textFieldValue.LIZJ) && Intrinsics.areEqual(this.LIZ, textFieldValue.LIZ)) {
            return true;
        }
        return false;
    }

    public TextFieldValue(C391850FHw c391850FHw, long j, C0FJU c0fju) {
        C0FJU c0fju2;
        this.LIZ = c391850FHw;
        this.LIZIZ = C0FJT.LIZIZ(c391850FHw.a.length(), j);
        if (c0fju != null) {
            c0fju2 = new C0FJU(C0FJT.LIZIZ(c391850FHw.a.length(), c0fju.LIZ));
        } else {
            c0fju2 = null;
        }
        this.LIZJ = c0fju2;
    }
}
