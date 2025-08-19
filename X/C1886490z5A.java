package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886490z5A {
    public static C1886390z50 LIZ(int i, int i2, InterfaceC1886640z5P imageXUrlParams, String realUrl) {
        C1886390z50 c1886390z50;
        InterfaceC1886640z5P interfaceC1886640z5P;
        Intrinsics.checkNotNullParameter(realUrl, "realUrl");
        Intrinsics.checkNotNullParameter(imageXUrlParams, "imageXUrlParams");
        if ((imageXUrlParams instanceof C1886390z50) && (c1886390z50 = (C1886390z50) imageXUrlParams) != null && (interfaceC1886640z5P = c1886390z50.LIZLLL) != null) {
            imageXUrlParams = interfaceC1886640z5P;
        }
        return new C1886390z50(realUrl, i, i2, imageXUrlParams);
    }
}
