package X;

import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xpo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865010Xpo extends C878950YTi {
    public static final int LJIIL = UnitUtils.sp2px(26.0d);
    public static final int LJIILIIL = (int) C850710XIs.LIZIZ(4);
    public static final int LJIILJJIL = (int) C850710XIs.LIZIZ(6);

    @Override // X.C878950YTi, X.AbstractC867200XtL
    public final int LJFF() {
        return R.layout.__res_0x7f0d30be;
    }

    @Override // X.AbstractC867200XtL
    public final int LJI() {
        return R.drawable.__res_0x7f0855f1;
    }

    @Override // X.AbstractC867200XtL
    public final float LJII(float f) {
        return 14.0f;
    }

    @Override // X.AbstractC867200XtL
    public final void LJ(DmtTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        C0YN2.LJIIJ(textView, 6, true, true, true, true);
        int i = LJIILJJIL;
        int i2 = LJIILIIL;
        textView.setPadding(i, i2, i, i2);
        textView.setTextSize(13.0f);
        C864730XpM.LIZLLL(LJIIL, textView);
        textView.setLineSpacing(0.0f, 1.0f);
    }
}
