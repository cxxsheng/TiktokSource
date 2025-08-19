package X;

import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.shopping.api.window.AwemeInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611310Nra extends AbstractC611300NrZ {
    public static final /* synthetic */ int q = 0;
    public final String n;
    public boolean o;
    public final Lazy p;

    @Override // X.C0NPE
    public final WindowV2ProductItemVO LIZIZ() {
        return this.k;
    }

    public final AwemeInfo LIZLLL() {
        return (AwemeInfo) this.p.getValue();
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i;
        String awemeId;
        C613200Nud c613200Nud = this.j;
        int iHashCode3 = 0;
        if (c613200Nud != null) {
            iHashCode = c613200Nud.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = iHashCode * 31;
        WindowV2ProductItemVO windowV2ProductItemVO = this.k;
        if (windowV2ProductItemVO != null) {
            iHashCode2 = windowV2ProductItemVO.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 31;
        int i4 = 1231;
        if (this.l) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i5 = (i3 + i) * 31;
        if (!this.f1895m) {
            i4 = 1237;
        }
        int i6 = (i5 + i4) * 31;
        AwemeInfo awemeInfoLIZLLL = LIZLLL();
        if (awemeInfoLIZLLL != null && (awemeId = awemeInfoLIZLLL.getAwemeId()) != null) {
            iHashCode3 = awemeId.hashCode();
        }
        return i6 + iHashCode3;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        String awemeId;
        if (this == obj) {
            return true;
        }
        String awemeId2 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C611310Nra.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.window.shop.repository.tab.entity.WindowHangingProductVideoVO");
        C611310Nra c611310Nra = (C611310Nra) obj;
        if (!Intrinsics.areEqual(this.j, c611310Nra.j) || !Intrinsics.areEqual(this.k, c611310Nra.k) || this.l != c611310Nra.l || this.f1895m != c611310Nra.f1895m) {
            return false;
        }
        AwemeInfo awemeInfoLIZLLL = LIZLLL();
        if (awemeInfoLIZLLL != null) {
            awemeId = awemeInfoLIZLLL.getAwemeId();
        } else {
            awemeId = null;
        }
        AwemeInfo awemeInfoLIZLLL2 = c611310Nra.LIZLLL();
        if (awemeInfoLIZLLL2 != null) {
            awemeId2 = awemeInfoLIZLLL2.getAwemeId();
        }
        if (Intrinsics.areEqual(awemeId, awemeId2)) {
            return true;
        }
        return false;
    }

    public C611310Nra(C613200Nud c613200Nud, C611590Ns2 c611590Ns2, boolean z, boolean z2, String str) {
        super(c613200Nud, c611590Ns2, z, z2, 207);
        this.n = str;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 824));
    }
}
