package X;

import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zh9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910040zh9 {
    public final DitoViewModel LIZ;
    public final List<BaseDitoModel<?>> LIZIZ;

    public C1910040zh9(DitoViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = new ArrayList();
    }

    public static int LIZ(BaseDitoModel baseDitoModel) {
        Integer num;
        int iIntValue;
        int iIntValue2;
        Integer num2;
        Integer num3;
        Object objLJ = baseDitoModel.LJ("height");
        if (objLJ instanceof Integer) {
            num = (Integer) objLJ;
        } else {
            num = null;
        }
        int iIntValue3 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Object objLJ2 = baseDitoModel.LJ("margin_top");
        if ((objLJ2 instanceof Integer) && (num3 = (Integer) objLJ2) != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i = iIntValue + iIntValue2;
        Object objLJ3 = baseDitoModel.LJ("margin_bottom");
        if ((objLJ3 instanceof Integer) && (num2 = (Integer) objLJ3) != null) {
            iIntValue3 = num2.intValue();
        }
        return i + iIntValue3;
    }
}
