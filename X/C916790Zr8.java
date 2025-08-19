package X;

import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916790Zr8 implements InterfaceC942420aWT {
    public final long a;
    public final long b;
    public final Float c;
    public final Float d;
    public final Float e;
    public final Function1<View, Unit> f;
    public final Function1<View, Unit> g;
    public final Function1<View, AnimatorListenerAdapter> h;

    public C916790Zr8() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C916790Zr8)) {
            return false;
        }
        C916790Zr8 c916790Zr8 = (C916790Zr8) obj;
        return this.a == c916790Zr8.a && this.b == c916790Zr8.b && Intrinsics.areEqual((Object) this.c, (Object) c916790Zr8.c) && Intrinsics.areEqual((Object) this.d, (Object) c916790Zr8.d) && Intrinsics.areEqual((Object) this.e, (Object) c916790Zr8.e) && Intrinsics.areEqual(this.f, c916790Zr8.f) && Intrinsics.areEqual(this.g, c916790Zr8.g) && Intrinsics.areEqual(this.h, c916790Zr8.h);
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.b;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        Float f = this.c;
        int iHashCode = (i2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.d;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.e;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Function1<View, Unit> function1 = this.f;
        int iHashCode4 = (iHashCode3 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<View, Unit> function12 = this.g;
        int iHashCode5 = (iHashCode4 + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<View, AnimatorListenerAdapter> function13 = this.h;
        return iHashCode5 + (function13 != null ? function13.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimplePriorityAnim(startDelay=");
        sb.append(this.a);
        sb.append(", duration=");
        sb.append(this.b);
        sb.append(", toAplha=");
        sb.append(this.c);
        sb.append(", translationY=");
        sb.append(this.d);
        sb.append(", translationX=");
        sb.append(this.e);
        sb.append(", beforeAnimAction=");
        sb.append(this.f);
        sb.append(", animEndAction=");
        sb.append(this.g);
        sb.append(", listener=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // kotlin.jvm.functions.Function1
    public final AnimatorSet invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new AnimatorSet();
    }

    public C916790Zr8(long j, long j2, Float f, Float f2, Float f3, Function1 function1, int i) {
        j = (i & 1) != 0 ? 0L : j;
        f = (i & 4) != 0 ? null : f;
        f2 = (i & 8) != 0 ? null : f2;
        f3 = (i & 16) != 0 ? null : f3;
        function1 = (i & 128) != 0 ? null : function1;
        this.a = j;
        this.b = j2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = null;
        this.g = null;
        this.h = function1;
    }
}
