package X;

import com.ss.android.ugc.aweme.services.composer.editor.ClipCreateParams;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767060TwD implements ClipCreateParams {
    public final Triple<Float, Float, Long> A;
    public final Pair<Integer, Integer> B;
    public final Boolean C;
    public final String a;
    public final String b;
    public final int c;
    public final Pair<Integer, Integer> d;
    public final Pair<Integer, Integer> e;
    public final int f;
    public final int g;
    public final int h;
    public final String i;
    public final boolean j;
    public final int k;
    public final CanvasBackground l;

    /* renamed from: m, reason: collision with root package name */
    public final Float f2295m;
    public final Pair<Float, Float> n;
    public final Pair<Boolean, Boolean> o;
    public final Float p;
    public final String q;
    public final String r;
    public final Pair<Float, Float> s;

    /* renamed from: t, reason: collision with root package name */
    public final Pair<Float, Float> f2296t;
    public final boolean u;
    public final int v;
    public final int w;
    public final Triple<Long, Boolean, String> x;
    public final int y;
    public final int z;

    public C767060TwD() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C767060TwD)) {
            return false;
        }
        C767060TwD c767060TwD = (C767060TwD) obj;
        return Intrinsics.areEqual(this.a, c767060TwD.a) && Intrinsics.areEqual(this.b, c767060TwD.b) && this.c == c767060TwD.c && Intrinsics.areEqual(this.d, c767060TwD.d) && Intrinsics.areEqual(this.e, c767060TwD.e) && this.f == c767060TwD.f && this.g == c767060TwD.g && this.h == c767060TwD.h && Intrinsics.areEqual(this.i, c767060TwD.i) && this.j == c767060TwD.j && this.k == c767060TwD.k && Intrinsics.areEqual(this.l, c767060TwD.l) && Intrinsics.areEqual((Object) this.f2295m, (Object) c767060TwD.f2295m) && Intrinsics.areEqual(this.n, c767060TwD.n) && Intrinsics.areEqual(this.o, c767060TwD.o) && Intrinsics.areEqual((Object) this.p, (Object) c767060TwD.p) && Intrinsics.areEqual(this.q, c767060TwD.q) && Intrinsics.areEqual(this.r, c767060TwD.r) && Intrinsics.areEqual(this.s, c767060TwD.s) && Intrinsics.areEqual(this.f2296t, c767060TwD.f2296t) && this.u == c767060TwD.u && this.v == c767060TwD.v && this.w == c767060TwD.w && Intrinsics.areEqual(this.x, c767060TwD.x) && this.y == c767060TwD.y && this.z == c767060TwD.z && Intrinsics.areEqual(this.A, c767060TwD.A) && Intrinsics.areEqual(this.B, c767060TwD.B) && Intrinsics.areEqual(this.C, c767060TwD.C);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i.hashCode()) * 31) + (this.j ? 1231 : 1237)) * 31) + this.k) * 31;
        CanvasBackground canvasBackground = this.l;
        int iHashCode2 = (iHashCode + (canvasBackground == null ? 0 : canvasBackground.hashCode())) * 31;
        Float f = this.f2295m;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Pair<Float, Float> pair = this.n;
        int iHashCode4 = (iHashCode3 + (pair == null ? 0 : pair.hashCode())) * 31;
        Pair<Boolean, Boolean> pair2 = this.o;
        int iHashCode5 = (iHashCode4 + (pair2 == null ? 0 : pair2.hashCode())) * 31;
        Float f2 = this.p;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str = this.q;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.r;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Pair<Float, Float> pair3 = this.s;
        int iHashCode9 = (iHashCode8 + (pair3 == null ? 0 : pair3.hashCode())) * 31;
        Pair<Float, Float> pair4 = this.f2296t;
        int iHashCode10 = (((((((iHashCode9 + (pair4 == null ? 0 : pair4.hashCode())) * 31) + (this.u ? 1231 : 1237)) * 31) + this.v) * 31) + this.w) * 31;
        Triple<Long, Boolean, String> triple = this.x;
        int iHashCode11 = (((((iHashCode10 + (triple == null ? 0 : triple.hashCode())) * 31) + this.y) * 31) + this.z) * 31;
        Triple<Float, Float, Long> triple2 = this.A;
        int iHashCode12 = (iHashCode11 + (triple2 == null ? 0 : triple2.hashCode())) * 31;
        Pair<Integer, Integer> pair5 = this.B;
        int iHashCode13 = (iHashCode12 + (pair5 == null ? 0 : pair5.hashCode())) * 31;
        Boolean bool = this.C;
        return iHashCode13 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "ImageClipCreateParams(resourcePath=" + this.a + ", originalPath=" + this.b + ", resourceType=" + this.c + ", resourceSize=" + this.d + ", surfaceSize=" + this.e + ", duration=" + this.f + ", startTime=" + this.g + ", endTime=" + this.h + ", localFileUri=" + this.i + ", is9to16Mode=" + this.j + ", originRotation=" + this.k + ", background=" + this.l + ", renderScale=" + this.f2295m + ", renderTransform=" + this.n + ", renderMirror=" + this.o + ", renderRotate=" + this.p + ", renderAnimPath=" + this.q + ", renderAnimJsonParams=" + this.r + ", clipCropLeftTopPoint=" + this.s + ", clipCropRightBottomPoint=" + this.f2296t + ", shouldPreCropped=" + this.u + ", canvasBorderWidth=" + this.v + ", canvasBorderColor=" + this.w + ", endTransition=" + this.x + ", startTimeInTrack=" + this.y + ", endTimeInTrack=" + this.z + ", clipAnimationInfo=" + this.A + ", clipAnimationStartEndTime=" + this.B + ", enable=" + this.C + ')';
    }

    public C767060TwD(String resourcePath, String originalPath, int i, Pair resourceSize, Pair surfaceSize, int i2, int i3, int i4, String str, boolean z, int i5, CanvasBackground canvasBackground, Float f, Pair pair, Pair pair2, Float f2, String str2, String str3, Pair pair3, Pair pair4, int i6, int i7, Triple triple, int i8, int i9, Triple triple2, Pair pair5, Boolean bool, int i10) {
        Pair pair6 = pair;
        Float f3 = f;
        CanvasBackground canvasBackground2 = canvasBackground;
        int i11 = i5;
        boolean z2 = z;
        String localFileUri = str;
        Boolean bool2 = bool;
        Triple triple3 = triple2;
        int i12 = i8;
        Triple triple4 = triple;
        int i13 = i7;
        int i14 = i6;
        Pair pair7 = pair4;
        Pair pair8 = pair3;
        Pair pair9 = pair5;
        int i15 = i9;
        String str4 = str3;
        String str5 = str2;
        Float f4 = f2;
        Pair pair10 = pair2;
        localFileUri = (i10 & 256) != 0 ? "" : localFileUri;
        z2 = (i10 & 512) != 0 ? false : z2;
        i11 = (i10 & 1024) != 0 ? 0 : i11;
        canvasBackground2 = (i10 & 2048) != 0 ? null : canvasBackground2;
        f3 = (i10 & 4096) != 0 ? null : f3;
        pair6 = (i10 & 8192) != 0 ? null : pair6;
        pair10 = (i10 & 16384) != 0 ? null : pair10;
        f4 = (32768 & i10) != 0 ? null : f4;
        str5 = (65536 & i10) != 0 ? null : str5;
        str4 = (131072 & i10) != 0 ? null : str4;
        pair8 = (262144 & i10) != 0 ? null : pair8;
        pair7 = (524288 & i10) != 0 ? null : pair7;
        i14 = (2097152 & i10) != 0 ? 0 : i14;
        i13 = (4194304 & i10) != 0 ? 0 : i13;
        triple4 = (8388608 & i10) != 0 ? null : triple4;
        i12 = (16777216 & i10) != 0 ? 0 : i12;
        i15 = (33554432 & i10) != 0 ? i4 - i3 : i15;
        triple3 = (67108864 & i10) != 0 ? null : triple3;
        pair9 = (134217728 & i10) != 0 ? null : pair9;
        bool2 = (i10 & 268435456) != 0 ? null : bool2;
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(originalPath, "originalPath");
        Intrinsics.checkNotNullParameter(resourceSize, "resourceSize");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        Intrinsics.checkNotNullParameter(localFileUri, "localFileUri");
        this.a = resourcePath;
        this.b = originalPath;
        this.c = i;
        this.d = resourceSize;
        this.e = surfaceSize;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = localFileUri;
        this.j = z2;
        this.k = i11;
        this.l = canvasBackground2;
        this.f2295m = f3;
        this.n = pair6;
        this.o = pair10;
        this.p = f4;
        this.q = str5;
        this.r = str4;
        this.s = pair8;
        this.f2296t = pair7;
        this.u = false;
        this.v = i14;
        this.w = i13;
        this.x = triple4;
        this.y = i12;
        this.z = i15;
        this.A = triple3;
        this.B = pair9;
        this.C = bool2;
    }
}
