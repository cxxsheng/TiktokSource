package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;

/* renamed from: X.0rOT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final /* synthetic */ class C1590940rOT implements InterfaceC1591320rP5 {
    public final /* synthetic */ TextMessageWidget LIZ;

    public /* synthetic */ C1590940rOT(TextMessageWidget textMessageWidget) {
        this.LIZ = textMessageWidget;
    }

    public final void LIZ(int i, int i2) {
        LiveMessageRecyclerView liveMessageRecyclerView;
        RecyclerView.Adapter<?> adapter;
        C1590920rOR c1590920rOR;
        TextMessageWidget textMessageWidget = this.LIZ;
        if (textMessageWidget.n != TextMessageWidget.ListScrollState.NORMAL) {
            if ((PublicScreenABHelper.LJIILLIIL.booleanValue() && (i >= i2 || i2 - i < 10)) || !textMessageWidget.isViewValid() || (liveMessageRecyclerView = textMessageWidget.o) == null || (adapter = liveMessageRecyclerView.getAdapter()) == null || (c1590920rOR = textMessageWidget.f6663Y) == null) {
                return;
            }
            c1590920rOR.LIZ(adapter);
        }
    }
}
