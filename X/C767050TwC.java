package X;

import com.ss.android.ugc.aweme.services.composer.editor.ClipCreateParams;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TwC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767050TwC implements ClipCreateParams {
    public final int A;
    public final Triple<Float, Float, Long> B;
    public final Pair<Integer, Integer> C;
    public final Boolean D;
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final Pair<Integer, Integer> e;
    public final Pair<Integer, Integer> f;
    public final int g;
    public final int h;
    public final int i;
    public final String j;
    public final int k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final CanvasBackground f2293m;
    public final Float n;
    public final Pair<Float, Float> o;
    public final Pair<Boolean, Boolean> p;
    public final Float q;
    public final String r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final float f2294t;
    public final Pair<Float, Float> u;
    public final Pair<Float, Float> v;
    public final int w;
    public final int x;
    public final Triple<Long, Boolean, String> y;
    public final int z;

    public C767050TwC() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C767050TwC)) {
            return false;
        }
        C767050TwC c767050TwC = (C767050TwC) obj;
        return Intrinsics.areEqual(this.a, c767050TwC.a) && this.b == c767050TwC.b && this.c == c767050TwC.c && this.d == c767050TwC.d && Intrinsics.areEqual(this.e, c767050TwC.e) && Intrinsics.areEqual(this.f, c767050TwC.f) && this.g == c767050TwC.g && this.h == c767050TwC.h && this.i == c767050TwC.i && Intrinsics.areEqual(this.j, c767050TwC.j) && this.k == c767050TwC.k && this.l == c767050TwC.l && Intrinsics.areEqual(this.f2293m, c767050TwC.f2293m) && Intrinsics.areEqual((Object) this.n, (Object) c767050TwC.n) && Intrinsics.areEqual(this.o, c767050TwC.o) && Intrinsics.areEqual(this.p, c767050TwC.p) && Intrinsics.areEqual((Object) this.q, (Object) c767050TwC.q) && Intrinsics.areEqual(this.r, c767050TwC.r) && Intrinsics.areEqual(this.s, c767050TwC.s) && Float.compare(this.f2294t, c767050TwC.f2294t) == 0 && Intrinsics.areEqual(this.u, c767050TwC.u) && Intrinsics.areEqual(this.v, c767050TwC.v) && this.w == c767050TwC.w && this.x == c767050TwC.x && Intrinsics.areEqual(this.y, c767050TwC.y) && this.z == c767050TwC.z && this.A == c767050TwC.A && Intrinsics.areEqual(this.B, c767050TwC.B) && Intrinsics.areEqual(this.C, c767050TwC.C) && Intrinsics.areEqual(this.D, c767050TwC.D);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + (this.l ? 1231 : 1237)) * 31;
        CanvasBackground canvasBackground = this.f2293m;
        int iHashCode2 = (iHashCode + (canvasBackground == null ? 0 : canvasBackground.hashCode())) * 31;
        Float f = this.n;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Pair<Float, Float> pair = this.o;
        int iHashCode4 = (iHashCode3 + (pair == null ? 0 : pair.hashCode())) * 31;
        Pair<Boolean, Boolean> pair2 = this.p;
        int iHashCode5 = (iHashCode4 + (pair2 == null ? 0 : pair2.hashCode())) * 31;
        Float f2 = this.q;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str = this.r;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.s;
        int iHashCode8 = (((iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31) + Float.floatToIntBits(this.f2294t)) * 31;
        Pair<Float, Float> pair3 = this.u;
        int iHashCode9 = (iHashCode8 + (pair3 == null ? 0 : pair3.hashCode())) * 31;
        Pair<Float, Float> pair4 = this.v;
        int iHashCode10 = (((((iHashCode9 + (pair4 == null ? 0 : pair4.hashCode())) * 31) + this.w) * 31) + this.x) * 31;
        Triple<Long, Boolean, String> triple = this.y;
        int iHashCode11 = (((((iHashCode10 + (triple == null ? 0 : triple.hashCode())) * 31) + this.z) * 31) + this.A) * 31;
        Triple<Float, Float, Long> triple2 = this.B;
        int iHashCode12 = (iHashCode11 + (triple2 == null ? 0 : triple2.hashCode())) * 31;
        Pair<Integer, Integer> pair5 = this.C;
        int iHashCode13 = (iHashCode12 + (pair5 == null ? 0 : pair5.hashCode())) * 31;
        Boolean bool = this.D;
        return iHashCode13 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "VideoClipCreateParams(resourcePath=" + this.a + ", duration=" + this.b + ", startTime=" + this.c + ", endTime=" + this.d + ", resourceSize=" + this.e + ", surfaceSize=" + this.f + ", bitrate=" + this.g + ", fps=" + this.h + ", codec=" + this.i + ", localFileUri=" + this.j + ", originRotation=" + this.k + ", is9to16Mode=" + this.l + ", background=" + this.f2293m + ", renderScale=" + this.n + ", renderTransform=" + this.o + ", renderMirror=" + this.p + ", renderRotate=" + this.q + ", renderAnimPath=" + this.r + ", renderAnimJsonParams=" + this.s + ", initVolume=" + this.f2294t + ", clipCropLeftTopPoint=" + this.u + ", clipCropRightBottomPoint=" + this.v + ", canvasBorderWidth=" + this.w + ", canvasBorderColor=" + this.x + ", endTransition=" + this.y + ", startTimeInTrack=" + this.z + ", endTimeInTrack=" + this.A + ", clipAnimationInfo=" + this.B + ", clipAnimationStartEndTime=" + this.C + ", enable=" + this.D + ')';
    }

    public C767050TwC(String resourcePath, int i, int i2, int i3, Pair resourceSize, Pair surfaceSize, int i4, int i5, int i6, String str, boolean z, CanvasBackground canvasBackground, Float f, Pair pair, Pair pair2, Float f2, String str2, String str3, float f3, Pair pair3, Pair pair4, int i7, int i8, Triple triple, int i9, int i10, Triple triple2, Pair pair5, Boolean bool, int i11) {
        Pair pair6 = pair;
        Float f4 = f;
        CanvasBackground canvasBackground2 = canvasBackground;
        boolean z2 = z;
        String localFileUri = str;
        Boolean bool2 = bool;
        Pair pair7 = pair5;
        Triple triple3 = triple2;
        int i12 = i10;
        int i13 = i9;
        Triple triple4 = triple;
        int i14 = i8;
        int i15 = i7;
        Pair pair8 = pair4;
        Pair pair9 = pair3;
        float f5 = f3;
        String str4 = str3;
        String str5 = str2;
        Float f6 = f2;
        Pair pair10 = pair2;
        localFileUri = (i11 & 512) != 0 ? "" : localFileUri;
        z2 = (i11 & 2048) != 0 ? false : z2;
        canvasBackground2 = (i11 & 4096) != 0 ? null : canvasBackground2;
        f4 = (i11 & 8192) != 0 ? null : f4;
        pair6 = (i11 & 16384) != 0 ? null : pair6;
        pair10 = (32768 & i11) != 0 ? null : pair10;
        f6 = (65536 & i11) != 0 ? null : f6;
        str5 = (131072 & i11) != 0 ? null : str5;
        str4 = (262144 & i11) != 0 ? null : str4;
        f5 = (524288 & i11) != 0 ? 1.0f : f5;
        pair9 = (1048576 & i11) != 0 ? null : pair9;
        pair8 = (2097152 & i11) != 0 ? null : pair8;
        i15 = (4194304 & i11) != 0 ? 0 : i15;
        i14 = (8388608 & i11) != 0 ? 0 : i14;
        triple4 = (16777216 & i11) != 0 ? null : triple4;
        i13 = (33554432 & i11) != 0 ? 0 : i13;
        i12 = (67108864 & i11) != 0 ? i3 - i2 : i12;
        triple3 = (134217728 & i11) != 0 ? null : triple3;
        pair7 = (268435456 & i11) != 0 ? null : pair7;
        bool2 = (i11 & 536870912) != 0 ? null : bool2;
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(resourceSize, "resourceSize");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        Intrinsics.checkNotNullParameter(localFileUri, "localFileUri");
        this.a = resourcePath;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = resourceSize;
        this.f = surfaceSize;
        this.g = i4;
        this.h = i5;
        this.i = i6;
        this.j = localFileUri;
        this.k = 0;
        this.l = z2;
        this.f2293m = canvasBackground2;
        this.n = f4;
        this.o = pair6;
        this.p = pair10;
        this.q = f6;
        this.r = str5;
        this.s = str4;
        this.f2294t = f5;
        this.u = pair9;
        this.v = pair8;
        this.w = i15;
        this.x = i14;
        this.y = triple4;
        this.z = i13;
        this.A = i12;
        this.B = triple3;
        this.C = pair7;
        this.D = bool2;
    }
}
