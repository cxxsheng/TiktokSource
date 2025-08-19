package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.1GXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338161GXr extends C2338481GYx {
    public final String e;

    @Override // X.C2338481GYx
    public final Regex LIZLLL() {
        if (this.b == null) {
            this.b = new Regex(this.e);
        }
        Regex regex = this.b;
        if (regex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_regex");
            return null;
        }
        return regex;
    }

    @Override // X.C2338481GYx
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(": [");
        sb.append(this.e);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C2338481GYx, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(C2338481GYx c2338481GYx) {
        return compareTo(c2338481GYx);
    }

    @Override // X.C2338481GYx
    /* renamed from: LIZIZ */
    public final int compareTo(C2338481GYx other) {
        int length;
        int length2;
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof C2338161GXr) {
            length = ((C2338161GXr) other).e.length();
            length2 = this.e.length();
        } else {
            length = other.LIZJ().getPattern().length();
            length2 = LIZJ().getPattern().length();
        }
        return length - length2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2338161GXr(String bid, String regStr) {
        super(bid, null);
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(regStr, "regStr");
        this.e = regStr;
    }
}
