package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BCW implements C1BCY {
    public final String a;
    public final C1B9D b;
    public final Aweme c;
    public final InterfaceC2205021BBp d;
    public final long e;
    public final int f;
    public final int g;
    public final C2204461B9l h;

    @Override // X.C1BCS
    public final int J0() {
        return -1;
    }

    @Override // X.C1BCS
    public final InterfaceC2205021BBp LJIILIIL() {
        return this.d;
    }

    @Override // X.C1BCS
    public final C2204461B9l LLLF() {
        return this.h;
    }

    @Override // X.C1BCS
    public final int LLZLLIL() {
        return this.f;
    }

    @Override // X.C1BCY
    public final String W0() {
        return this.a;
    }

    @Override // X.C1BCS
    public final long f0() {
        return this.e;
    }

    @Override // X.C1BCY
    public final Aweme getAweme() {
        return this.c;
    }

    @Override // X.C1BCY
    public final C1B9D getModel() {
        return this.b;
    }

    @Override // X.C1BCS
    public final int x() {
        return this.g;
    }

    public C1BCW(String str, C1B9D c1b9d, Aweme aweme, InterfaceC2205021BBp pageContext, long j, int i, int i2, C2204461B9l c2204461B9l) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.a = str;
        this.b = c1b9d;
        this.c = aweme;
        this.d = pageContext;
        this.e = j;
        this.f = i;
        this.g = i2;
        this.h = c2204461B9l;
    }
}
