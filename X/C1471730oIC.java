package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.trade.AnchorShelfDisplayTradeLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oIC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471730oIC extends RecyclerView.ViewHolder {
    public final AnchorShelfDisplayTradeLayout a;
    public final InterfaceC1478440oT1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1471730oIC(AnchorShelfDisplayTradeLayout tradeLayout, C1471780oIH config) {
        super(tradeLayout);
        Intrinsics.checkNotNullParameter(tradeLayout, "tradeLayout");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = tradeLayout;
        this.b = config;
    }
}
