package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718020uhR implements InterfaceC1718370ui0 {
    public final /* synthetic */ CommonActionBar LIZ;

    public C1718020uhR(CommonActionBar commonActionBar) {
        this.LIZ = commonActionBar;
    }

    @Override // X.InterfaceC1718370ui0
    public final void LIZ(View view, AbstractC1718440ui7 abstractC1718440ui7, int i, boolean z) {
        AbstractC1718440ui7 abstractC1718440ui72;
        Intrinsics.checkNotNullParameter(view, "view");
        if (abstractC1718440ui7 == null || this.LIZ.LJI == null) {
            return;
        }
        List<Integer> list = CommonActionBar.LJIJJLI;
        if (CommonActionBar.LJIJJLI.contains(Integer.valueOf(abstractC1718440ui7.LIZLLL()))) {
            view.setSelected(!view.isSelected());
            CommonActionBar commonActionBar = this.LIZ;
            if (view.isSelected()) {
                abstractC1718440ui72 = abstractC1718440ui7;
            } else {
                abstractC1718440ui72 = null;
            }
            commonActionBar.LJFF = abstractC1718440ui72;
            CommonActionBar commonActionBar2 = this.LIZ;
            commonActionBar2.LJIIIIZZ(commonActionBar2.LJFF);
        }
        InterfaceC1718370ui0 interfaceC1718370ui0 = this.LIZ.LJI;
        if (interfaceC1718370ui0 != null) {
            interfaceC1718370ui0.LIZ(view, abstractC1718440ui7, i, z);
        }
    }
}
