package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xCK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1814050xCK {
    public static final C1814060xCL LIZJ = new AbstractC1814050xCK() { // from class: X.0xCL
    };
    public final String LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZ);
        sb.append(": ");
        sb.append(this.LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1814060xCL) && (this instanceof C1814060xCL)) {
            return Intrinsics.areEqual(((AbstractC1814050xCK) obj).LIZIZ, this.LIZIZ);
        }
        if ((obj instanceof C1814070xCM) && (this instanceof C1814070xCM)) {
            return Intrinsics.areEqual(((AbstractC1814050xCK) obj).LIZIZ, this.LIZIZ);
        }
        if ((obj instanceof C1814080xCN) && (this instanceof C1814080xCN)) {
            C1814080xCN c1814080xCN = (C1814080xCN) obj;
            if (Intrinsics.areEqual(c1814080xCN.LIZIZ, this.LIZIZ) && c1814080xCN.LIZLLL == ((C1814080xCN) this).LIZLLL) {
                return true;
            }
            return false;
        }
        if ((obj instanceof C1814100xCP) && (this instanceof C1814100xCP)) {
            return Intrinsics.areEqual(((AbstractC1814050xCK) obj).LIZIZ, this.LIZIZ);
        }
        return false;
    }

    public AbstractC1814050xCK(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
