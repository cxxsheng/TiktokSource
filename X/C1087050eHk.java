package X;

import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087050eHk {
    public final C0CZB LIZ;

    public C1087050eHk(C0CZB channelDesc) {
        Intrinsics.checkNotNullParameter(channelDesc, "channelDesc");
        this.LIZ = channelDesc;
    }

    public final void LIZ(C1085200eEl model, TextView labelView) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(labelView, "labelView");
        String strLIZ = this.LIZ.LJ().get(model.LIZIZ);
        if (strLIZ == null) {
            strLIZ = model.LIZ();
        }
        labelView.setText(strLIZ);
    }
}
