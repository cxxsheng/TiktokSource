package X;

import com.facebook.imagepipeline.common.ResizeOptions;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886290z4q {
    public static final void LIZIZ(InterfaceC1886340z4v interfaceC1886340z4v, List originList, ResizeOptions resizeOptions, C1886380z4z c1886380z4z, Function1 afterTransformed) {
        Intrinsics.checkNotNullParameter(interfaceC1886340z4v, "<this>");
        Intrinsics.checkNotNullParameter(originList, "originList");
        Intrinsics.checkNotNullParameter(afterTransformed, "afterTransformed");
        afterTransformed.invoke(LIZ(interfaceC1886340z4v, originList, resizeOptions, c1886380z4z, null));
    }

    public static void LIZJ(InterfaceC1886340z4v interfaceC1886340z4v, String url, ResizeOptions resizeOptions, C1886380z4z c1886380z4z, Function1 afterTransformed) {
        Intrinsics.checkNotNullParameter(interfaceC1886340z4v, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(afterTransformed, "afterTransformed");
        LIZIZ(interfaceC1886340z4v, CollectionsKt__CollectionsJVMKt.listOf(url), resizeOptions, c1886380z4z, afterTransformed);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022d A[PHI: r9
      0x022d: PHI (r9v3 java.lang.String) = (r9v2 java.lang.String), (r9v5 java.lang.String) binds: [B:75:0x01b3, B:84:0x022b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<java.lang.String> LIZ(X.InterfaceC1886340z4v r17, java.util.List<java.lang.String> r18, com.facebook.imagepipeline.common.ResizeOptions r19, X.C1886380z4z r20, com.bytedance.android.ec.model.ECImageLoadConfig r21) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1886290z4q.LIZ(X.0z4v, java.util.List, com.facebook.imagepipeline.common.ResizeOptions, X.0z4z, com.bytedance.android.ec.model.ECImageLoadConfig):java.util.List");
    }
}
