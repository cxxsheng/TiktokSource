package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20582415Zb implements Comparable<C20582415Zb> {
    public final int a;
    public final int b;
    public final boolean c;
    public final String d;
    public final String e;
    public final int f;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FakeFlameInfo(state=");
        sb.append(this.a);
        sb.append(", recoverNeedDays=");
        sb.append(this.b);
        sb.append(", achieved=");
        sb.append(this.c);
        sb.append(", level=");
        sb.append(this.d);
        sb.append(", text=");
        sb.append(this.e);
        sb.append(", recoverDays=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int i;
        int i2 = ((this.a * 31) + this.b) * 31;
        if (this.c) {
            i = 1231;
        } else {
            i = 1237;
        }
        return i2 + i;
    }

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C20582415Zb other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int i = other.a - this.a;
        int i2 = other.b - this.b;
        int i3 = (this.c ? 1 : 0) - (other.c ? 1 : 0);
        if (i == 0) {
            if (i2 != 0) {
                return i2;
            }
            return i3;
        }
        return i;
    }

    public final boolean equals(Object obj) {
        C20582415Zb c20582415Zb;
        if (obj instanceof C20582415Zb) {
            c20582415Zb = (C20582415Zb) obj;
        } else {
            c20582415Zb = null;
        }
        if (c20582415Zb == null || compareTo(c20582415Zb) != 0) {
            return false;
        }
        return true;
    }

    public C20582415Zb(int i, String level, int i2, int i3, boolean z, String text) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(text, "text");
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = level;
        this.e = text;
        this.f = i3;
    }
}
