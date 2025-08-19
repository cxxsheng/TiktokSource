package X;

import X.C1391640mD1;
import X.C698310RKo;
import X.InterfaceC1392410mEG;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.CKBeautyContextImpl;
import com.ss.android.ugc.aweme.api.IntensityChangeState;
import com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl;
import com.ss.android.ugc.aweme.data.CKBeautyUIChangeType;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698310RKo {
    public final CKBeautyContextImpl LIZ;
    public final InterfaceC698300RKn LIZIZ;

    public final void LIZJ() {
        Iterator<T> it = this.LIZIZ.V().iterator();
        while (it.hasNext()) {
            this.LIZ.LIZLLL(((C701020RUz) it.next()).LIZ);
        }
    }

    public final void LIZIZ(boolean z) {
        this.LIZIZ.q0(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C698310RKo.LIZLLL(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.DefaultCKBeautyUIOperationApiImpl$1] */
    public C698310RKo(CKBeautyContextImpl beautyContext, CKBeautyBusinessManagerImpl businessManager) {
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(businessManager, "businessManager");
        this.LIZ = beautyContext;
        this.LIZIZ = businessManager;
        businessManager.LJFF(new InterfaceC1392250mE0() { // from class: com.ss.android.ugc.aweme.DefaultCKBeautyUIOperationApiImpl$1
            @Override // X.InterfaceC1392250mE0
            public final void LIZ(C1391640mD1 beauty) {
                Intrinsics.checkNotNullParameter(beauty, "beauty");
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hhhhh1: start download: ");
                sb.append(beauty.LIZ.getName());
                CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                C698310RKo c698310RKo = this.LIZ;
                c698310RKo.LIZ.LIZLLL(CKBeautyUIChangeType.NONE);
                c698310RKo.LIZ.LIZLLL(CKBeautyUIChangeType.LIST_CHANGE);
            }

            @Override // X.InterfaceC1392250mE0
            public final void LIZJ(C1391640mD1 beauty) {
                Intrinsics.checkNotNullParameter(beauty, "beauty");
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hhhhh1: download finish: ");
                sb.append(beauty.LIZ.getName());
                CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                C698310RKo c698310RKo = this.LIZ;
                c698310RKo.LIZIZ.i0(beauty, new ALambdaS900S0100000_16(c698310RKo, 40));
            }

            @Override // X.InterfaceC1392250mE0
            public final void LIZIZ(C1391640mD1 beauty) {
                Intrinsics.checkNotNullParameter(beauty, "beauty");
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hhhhh1: download fail: ");
                sb.append(beauty.LIZ.getName());
                sb.append(" code:");
                sb.append((Object) null);
                sb.append(" msg:");
                sb.append((String) null);
                sb.append(" exception:");
                sb.append((String) null);
                CKBeautyLog.LIZIZ(StringBuilderCache.release(sb));
                C698310RKo c698310RKo = this.LIZ;
                c698310RKo.LIZ.LIZLLL(CKBeautyUIChangeType.NONE);
                c698310RKo.LIZ.LIZLLL(CKBeautyUIChangeType.LIST_CHANGE);
            }
        });
    }

    public final void LIZ(String itemId, int i, IntensityChangeState changeState) {
        List<C701020RUz> listK0;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(changeState, "changeState");
        Iterator<T> it = this.LIZIZ.getData().LIZ.iterator();
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1LIZIZ = ((C1391680mD5) it.next()).LIZIZ(itemId);
            if (c1391640mD1LIZIZ != null) {
                int i2 = C698340RKr.LIZ[changeState.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            if (c1391640mD1LIZIZ.LJIIZILJ()) {
                                listK0 = this.LIZIZ.d0(c1391640mD1LIZIZ, i);
                            } else {
                                listK0 = this.LIZIZ.k0(c1391640mD1LIZIZ, i);
                            }
                            Iterator<T> it2 = listK0.iterator();
                            while (it2.hasNext()) {
                                this.LIZ.LIZLLL(((C701020RUz) it2.next()).LIZ);
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    if (c1391640mD1LIZIZ.LJIIZILJ()) {
                        this.LIZIZ.a0(c1391640mD1LIZIZ, i);
                        return;
                    } else {
                        this.LIZIZ.e0(c1391640mD1LIZIZ, i);
                        return;
                    }
                }
                if (c1391640mD1LIZIZ.LJIIZILJ()) {
                    this.LIZIZ.l0(c1391640mD1LIZIZ, i);
                    return;
                } else {
                    this.LIZIZ.o0(c1391640mD1LIZIZ);
                    return;
                }
            }
        }
    }
}
