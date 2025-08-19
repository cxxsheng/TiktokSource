package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6Z, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6Z implements C0PA4 {
    public static final /* synthetic */ int b = 0;
    public final C641940Ozt a;

    @Override // X.C0PA4, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public C641940Ozt LIZ() {
        return this.a;
    }

    @Override // X.C0PA4
    public String getRoomId() {
        return LIZ().LIZ;
    }

    @Override // X.C0PA4
    public String getRtcExtInfo() {
        return LIZ().LIZIZ;
    }

    public C0P6Z(C641940Ozt real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }
}
