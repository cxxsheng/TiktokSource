package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xaS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1829010xaS extends RecyclerView.ViewHolder {
    public void h2(String str, boolean z, boolean z2, InterfaceC1032500crl interfaceC1032500crl) {
    }

    public abstract void i2(InterfaceC1829040xaV interfaceC1829040xaV, Integer num);

    public void j2(InterfaceC1829040xaV data, Integer num, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
    }

    public void release() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1829010xaS(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
