package X;

import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.model.BusinessToolType;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oJE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472370oJE extends AbstractC1472480oJP {
    public final BusinessToolType LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    @Override // X.AbstractC1472480oJP
    public final int LIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC1472480oJP
    public final BusinessToolType LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1472480oJP
    public final String LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1472370oJE() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a884);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        super(strLJJIII);
        this.LIZIZ = BusinessToolType.Coupon;
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a917);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        this.LIZJ = strLJJIII2;
        this.LIZLLL = R.drawable.__res_0x7f086f0d;
    }
}
