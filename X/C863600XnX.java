package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XnX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863600XnX implements InterfaceC864540Xp3<SearchCardParams, InterfaceC863380XnB> {
    public C864500Xoz LIZ;
    public final C864500Xoz<SearchCardParams, InterfaceC863380XnB> LIZIZ = new C864500Xoz<>(new InterfaceC864560Xp5<SearchCardParams, InterfaceC863380XnB>() { // from class: X.0XnW
        /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00e0 A[PHI: r7
          0x00e0: PHI (r7v1 X.0Xr0) = (r7v0 X.0Xr0), (r7v13 X.0Xr0) binds: [B:54:0x00dd, B:34:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00e4 A[PHI: r6 r7
          0x00e4: PHI (r6v1 X.0XnR) = (r6v0 X.0XnR), (r6v11 X.0XnR) binds: [B:57:0x00e1, B:37:0x00b1] A[DONT_GENERATE, DONT_INLINE]
          0x00e4: PHI (r7v2 X.0Xr0) = (r7v1 X.0Xr0), (r7v12 X.0Xr0) binds: [B:57:0x00e1, B:37:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x00e8 A[PHI: r4 r6 r7
          0x00e8: PHI (r4v1 X.0Xr7) = (r4v0 X.0Xr7), (r4v9 X.0Xr7) binds: [B:60:0x00e5, B:40:0x00b7] A[DONT_GENERATE, DONT_INLINE]
          0x00e8: PHI (r6v2 X.0XnR) = (r6v1 X.0XnR), (r6v10 X.0XnR) binds: [B:60:0x00e5, B:40:0x00b7] A[DONT_GENERATE, DONT_INLINE]
          0x00e8: PHI (r7v3 X.0Xr0) = (r7v2 X.0Xr0), (r7v11 X.0Xr0) binds: [B:60:0x00e5, B:40:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00ec A[PHI: r4 r6 r7 r8
          0x00ec: PHI (r4v2 X.0Xr7) = (r4v1 X.0Xr7), (r4v8 X.0Xr7) binds: [B:63:0x00e9, B:43:0x00bd] A[DONT_GENERATE, DONT_INLINE]
          0x00ec: PHI (r6v3 X.0XnR) = (r6v2 X.0XnR), (r6v9 X.0XnR) binds: [B:63:0x00e9, B:43:0x00bd] A[DONT_GENERATE, DONT_INLINE]
          0x00ec: PHI (r7v4 X.0Xr0) = (r7v3 X.0Xr0), (r7v10 X.0Xr0) binds: [B:63:0x00e9, B:43:0x00bd] A[DONT_GENERATE, DONT_INLINE]
          0x00ec: PHI (r8v1 X.0XnI) = (r8v0 X.0XnI), (r8v7 X.0XnI) binds: [B:63:0x00e9, B:43:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x00f0 A[PHI: r4 r6 r7 r8 r9
          0x00f0: PHI (r4v3 X.0Xr7) = (r4v2 X.0Xr7), (r4v7 X.0Xr7) binds: [B:66:0x00ed, B:46:0x00c3] A[DONT_GENERATE, DONT_INLINE]
          0x00f0: PHI (r6v4 X.0XnR) = (r6v3 X.0XnR), (r6v8 X.0XnR) binds: [B:66:0x00ed, B:46:0x00c3] A[DONT_GENERATE, DONT_INLINE]
          0x00f0: PHI (r7v5 X.0Xr0) = (r7v4 X.0Xr0), (r7v9 X.0Xr0) binds: [B:66:0x00ed, B:46:0x00c3] A[DONT_GENERATE, DONT_INLINE]
          0x00f0: PHI (r8v2 X.0XnI) = (r8v1 X.0XnI), (r8v6 X.0XnI) binds: [B:66:0x00ed, B:46:0x00c3] A[DONT_GENERATE, DONT_INLINE]
          0x00f0: PHI (r9v1 X.0Xnr) = (r9v0 X.0Xnr), (r9v5 X.0Xnr) binds: [B:66:0x00ed, B:46:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:71:0x00f4 A[PHI: r4 r6 r7 r8 r9 r10
          0x00f4: PHI (r4v4 X.0Xr7) = (r4v3 X.0Xr7), (r4v6 X.0Xr7) binds: [B:69:0x00f1, B:49:0x00c9] A[DONT_GENERATE, DONT_INLINE]
          0x00f4: PHI (r6v5 X.0XnR) = (r6v4 X.0XnR), (r6v7 X.0XnR) binds: [B:69:0x00f1, B:49:0x00c9] A[DONT_GENERATE, DONT_INLINE]
          0x00f4: PHI (r7v6 X.0Xr0) = (r7v5 X.0Xr0), (r7v8 X.0Xr0) binds: [B:69:0x00f1, B:49:0x00c9] A[DONT_GENERATE, DONT_INLINE]
          0x00f4: PHI (r8v3 X.0XnI) = (r8v2 X.0XnI), (r8v5 X.0XnI) binds: [B:69:0x00f1, B:49:0x00c9] A[DONT_GENERATE, DONT_INLINE]
          0x00f4: PHI (r9v2 X.0Xnr) = (r9v1 X.0Xnr), (r9v4 X.0Xnr) binds: [B:69:0x00f1, B:49:0x00c9] A[DONT_GENERATE, DONT_INLINE]
          0x00f4: PHI (r10v1 java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, java.lang.String>>) = 
          (r10v0 java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, java.lang.String>>)
          (r10v3 java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, java.lang.String>>)
         binds: [B:69:0x00f1, B:49:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // X.InterfaceC864560Xp5
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final X.InterfaceC863380XnB LIZ(com.ss.android.ugc.aweme.base.SearchCardParams r13) {
            /*
                Method dump skipped, instructions count: 262
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C863590XnW.LIZ(java.lang.Object):java.lang.Object");
        }
    }, null);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC864530Xp2
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final C864590Xp8<SearchCardParams> LIZIZ(SearchCardParams sourceModel) {
        C864590Xp8 c864590Xp8;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
        C864500Xoz c864500Xoz = this.LIZ;
        Integer numValueOf2 = null;
        if (c864500Xoz != null) {
            c864590Xp8 = c864500Xoz.LIZIZ;
        } else {
            c864590Xp8 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getEventPresenter] currentBizProcessor:");
        C864500Xoz c864500Xoz2 = this.LIZ;
        if (c864500Xoz2 != null) {
            numValueOf = Integer.valueOf(c864500Xoz2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" eventPresenter:");
        if (c864590Xp8 != null) {
            numValueOf2 = Integer.valueOf(c864590Xp8.hashCode());
        }
        sb.append(numValueOf2);
        sb.append(' ');
        sb.append(C0YYD.LIZ(sourceModel.f8617m));
        C1181120gjT.LIZ("SPlayerProxy", StringBuilderCache.release(sb));
        return c864590Xp8;
    }

    @Override // X.InterfaceC864560Xp5
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final InterfaceC863380XnB LIZ(SearchCardParams sourceModel) {
        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[transform] ");
        sb.append(C0YYD.LIZ(sourceModel.f8617m));
        C1181120gjT.LIZ("SPlayerProxy", StringBuilderCache.release(sb));
        InterfaceC863380XnB interfaceC863380XnBLIZ = this.LIZIZ.LIZ(sourceModel);
        if (interfaceC863380XnBLIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[transform] cur=biz. ");
            sb2.append(C0YYD.LIZ(sourceModel.f8617m));
            C1181120gjT.LIZ("SPlayerProxy", StringBuilderCache.release(sb2));
            this.LIZ = this.LIZIZ;
            return interfaceC863380XnBLIZ;
        }
        return null;
    }
}
