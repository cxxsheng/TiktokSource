package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6Q, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6Q implements C0P7W {
    public final C641990Ozy a;

    @Override // X.C0P7W, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public C641990Ozy LIZ() {
        return this.a;
    }

    @Override // X.C0P7W
    public String getRtcAppId() {
        String strLJI = LIZ().LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getAppId(...)");
        return strLJI;
    }

    @Override // X.C0P7W
    public C0P7V getRtcExtInfo() {
        C641780Ozd c641780OzdLJIIIZ = LIZ().LJIIIZ();
        if (c641780OzdLJIIIZ != null) {
            return new C643630P6g(c641780OzdLJIIIZ);
        }
        return null;
    }

    public C0P6Q(C641990Ozy real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }
}
