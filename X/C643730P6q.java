package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643730P6q implements C0P7E {
    public static final C643730P6q b;
    public static final C643730P6q c;
    public static final C643730P6q d;
    public static final C643730P6q e;
    public static final C643730P6q f;
    public static final C643730P6q g;
    public static final C643730P6q h;
    public final C640880OyB a;

    @Override // X.C0P7E, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public C640880OyB LIZ() {
        return this.a;
    }

    @Override // X.C0P7E
    public int getHeight() {
        return LIZ().LIZIZ;
    }

    @Override // X.C0P7E
    public int getWidth() {
        return LIZ().LIZ;
    }

    static {
        C640880OyB MIN = C640880OyB.LJI;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        b = new C643730P6q(MIN);
        C640880OyB GUEST_NORMAL = C640880OyB.LJII;
        Intrinsics.checkNotNullExpressionValue(GUEST_NORMAL, "GUEST_NORMAL");
        c = new C643730P6q(GUEST_NORMAL);
        C640880OyB GUEST_HIGH = C640880OyB.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(GUEST_HIGH, "GUEST_HIGH");
        d = new C643730P6q(GUEST_HIGH);
        C640880OyB ANCHOR_NORMAL = C640880OyB.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(ANCHOR_NORMAL, "ANCHOR_NORMAL");
        e = new C643730P6q(ANCHOR_NORMAL);
        C640880OyB ANCHOR_HIGH = C640880OyB.LJIIJ;
        Intrinsics.checkNotNullExpressionValue(ANCHOR_HIGH, "ANCHOR_HIGH");
        f = new C643730P6q(ANCHOR_HIGH);
        g = new C643730P6q(new C640880OyB(640, 480, 15, 800));
        h = new C643730P6q(new C640880OyB(640, 360, 15, 800));
    }

    public C643730P6q(C640880OyB c640880OyB) {
        this.a = c640880OyB;
    }
}
