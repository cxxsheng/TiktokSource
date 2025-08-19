package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1827406yz implements Comparable<C1827406yz> {
    public final String a;
    public long b;
    public final long c;
    public final long d;
    public long e;
    public final int f;
    public final IImageModel g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f1229m;
    public float n;
    public float o;
    public boolean p;
    public boolean q;

    public C1827406yz() {
        this(null, 0L, 0L, 0L, 0L, 0, null, 0, false, false, false, 16383);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1827406yz c1827406yz) {
        C1827406yz other = c1827406yz;
        Intrinsics.checkNotNullParameter(other, "other");
        int i = this.h;
        int i2 = other.h;
        if (i == i2) {
            return (int) (this.c - other.c);
        }
        return i - i2;
    }

    public C1827406yz(String str, long j, long j2, long j3, long j4, int i, IImageModel iImageModel, int i2, boolean z, boolean z2, boolean z3, int i3) {
        String tag = str;
        long j5 = j;
        long j6 = j2;
        long j7 = j3;
        int i4 = i2;
        IImageModel iImageModel2 = iImageModel;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = i;
        boolean z4 = z3;
        boolean z5 = z2;
        boolean z6 = z;
        tag = (i3 & 1) != 0 ? "" : tag;
        j5 = (i3 & 2) != 0 ? 1L : j5;
        j6 = (i3 & 4) != 0 ? 0L : j6;
        j7 = (i3 & 8) != 0 ? j6 : j7;
        long j8 = (i3 & 16) == 0 ? j4 : 0L;
        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = (i3 & 32) != 0 ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF") : iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        iImageModel2 = (i3 & 128) != 0 ? null : iImageModel2;
        i4 = (i3 & 512) != 0 ? 1 : i4;
        z6 = (i3 & 1024) != 0 ? false : z6;
        z5 = (i3 & 4096) != 0 ? false : z5;
        z4 = (i3 & 8192) != 0 ? false : z4;
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.a = tag;
        this.b = j5;
        this.c = j6;
        this.d = j7;
        this.e = j8;
        this.f = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        this.g = iImageModel2;
        this.h = 0;
        this.i = i4;
        this.j = z6;
        this.k = false;
        this.l = z5;
        this.f1229m = z4;
    }
}
