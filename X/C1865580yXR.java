package X;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865580yXR implements Comparable<C1865580yXR> {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final String g;
    public final String h;
    public final int i;
    public final String j;
    public final boolean k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3843m;
    public final boolean n;

    public final String toString() {
        return O.C("CoopConversation(conversationId=", this.a, ", title=", this.b, ", tag=", this.c, ", description=", this.d, ", timestamp=", this.e, ", unreadCount=", Integer.valueOf(this.f), ", iconUrl=", this.g, ", schema=", this.h, ", sourceType=", Integer.valueOf(this.i), ", highLightContent=", this.j, ", isMute=", Boolean.valueOf(this.k), ", coopTime=", Long.valueOf(this.l), ", demotion=", Boolean.valueOf(this.f3843m), ", isCircle=", Boolean.valueOf(this.n), ')');
    }

    public final int hashCode() {
        String str = this.a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public C1865580yXR() {
        this(null, null, null, null, null, 0, null, null, 0, null, false, 0L, false, true);
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append('_');
        sb.append(this.c);
        sb.append('_');
        sb.append(this.g);
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1865580yXR c1865580yXR) {
        C1865580yXR other = c1865580yXR;
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(other.l, this.l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1865580yXR) {
            return Intrinsics.areEqual(this.a, ((C1865580yXR) obj).a);
        }
        return false;
    }

    public C1865580yXR(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, int i2, String str8, boolean z, long j, boolean z2, boolean z3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i;
        this.g = str6;
        this.h = str7;
        this.i = i2;
        this.j = str8;
        this.k = z;
        this.l = j;
        this.f3843m = z2;
        this.n = z3;
    }
}
