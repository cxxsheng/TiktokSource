package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Auq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2198811Auq extends RecyclerView.ViewHolder {
    public void h2(AbstractC2198871Auw holderData) {
        Intrinsics.checkNotNullParameter(holderData, "holderData");
    }

    public void i2(AbstractC2198871Auw holderData, List payloads) {
        Intrinsics.checkNotNullParameter(holderData, "holderData");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2198811Auq(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
