package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageClipLayout;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.PanelState;
import com.bytedance.android.format.ui.FormatLiveMessageRecyclerView;
import com.bytedance.android.live.core.log.ALogger;

/* renamed from: X.0Wly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837150Wly {
    public final FormatLiveMessageClipLayout LIZ;
    public final RecyclerView LIZIZ;
    public final C2277931DzA LIZJ;

    public final void LIZ(boolean z) {
        int height;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        RecyclerView recyclerView = this.LIZIZ;
        int collapseHeight = 0;
        if (recyclerView != null) {
            height = recyclerView.getHeight();
        } else {
            height = 0;
        }
        FormatLiveMessageClipLayout formatLiveMessageClipLayout = this.LIZ;
        if (formatLiveMessageClipLayout != null) {
            collapseHeight = formatLiveMessageClipLayout.getCollapseHeight();
        }
        if (height <= collapseHeight) {
            return;
        }
        if (z) {
            FormatLiveMessageClipLayout formatLiveMessageClipLayout2 = this.LIZ;
            if (formatLiveMessageClipLayout2 != null) {
                PanelState panelState = formatLiveMessageClipLayout2.i;
                PanelState panelState2 = PanelState.EXPANDED;
                if (panelState != panelState2 && !formatLiveMessageClipLayout2.f) {
                    ALogger.d(formatLiveMessageClipLayout2.a, "expand() called");
                    formatLiveMessageClipLayout2.i = panelState2;
                    formatLiveMessageClipLayout2.D1(formatLiveMessageClipLayout2.c, null, 300L);
                }
            }
            C2277931DzA c2277931DzA = this.LIZJ;
            if (c2277931DzA != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c2277931DzA.y1.LIZ(c2277931DzA, C2277931DzA.L1[61])) != null) {
                interfaceC1162304Zu2.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        FormatLiveMessageClipLayout formatLiveMessageClipLayout3 = this.LIZ;
        if (formatLiveMessageClipLayout3 != null) {
            PanelState panelState3 = formatLiveMessageClipLayout3.i;
            PanelState panelState4 = PanelState.COLLAPSED;
            if (panelState3 != panelState4 && !formatLiveMessageClipLayout3.f) {
                ALogger.d(formatLiveMessageClipLayout3.a, "collapse() called");
                formatLiveMessageClipLayout3.i = panelState4;
                formatLiveMessageClipLayout3.D1(formatLiveMessageClipLayout3.h, null, 300L);
            }
        }
        C2277931DzA c2277931DzA2 = this.LIZJ;
        if (c2277931DzA2 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c2277931DzA2.y1.LIZ(c2277931DzA2, C2277931DzA.L1[61])) == null) {
            return;
        }
        interfaceC1162304Zu.setValue(Boolean.FALSE);
    }

    public C837150Wly(FormatLiveMessageClipLayout formatLiveMessageClipLayout, FormatLiveMessageRecyclerView formatLiveMessageRecyclerView, C2277931DzA c2277931DzA) {
        this.LIZ = formatLiveMessageClipLayout;
        this.LIZIZ = formatLiveMessageRecyclerView;
        this.LIZJ = c2277931DzA;
    }
}
