package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704610uLo extends AbstractC1704790uM6<C575580Mb3> implements InterfaceC1704800uM7 {
    @Override // X.InterfaceC1704800uM7
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1704800uM7
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d19f3;
    }

    @Override // X.AbstractC578430Mfe
    public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C575580Mb3(LIZLLL(R.layout.__res_0x7f0d19f3, parent), (RecyclerView) parent);
    }
}
