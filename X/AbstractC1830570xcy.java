package X;

import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xcy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1830570xcy extends AbstractC1830530xcu {
    @Override // X.AbstractC1830530xcu
    public final DouLabType LIZJ() {
        return DouLabType.INNER;
    }

    @Override // X.AbstractC1830530xcu
    public void LJ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            DmtToast.makeNegativeToast(context, context.getString(R.string.__res_0x7f1125c0, LIZIZ())).show();
        } else {
            DmtToast.makeNegativeToast(context, context.getString(R.string.__res_0x7f1125bf, LIZIZ())).show();
        }
    }
}
