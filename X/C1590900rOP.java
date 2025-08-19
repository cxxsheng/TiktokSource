package X;

import Y.ASListenerS21S0100000_32;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.interactivity.api.entity.DisplayTimeRecorder;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: X.0rOP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590900rOP implements InterfaceC1591240rOx {
    public LiveMessageRecyclerView LIZIZ;
    public final LinkedHashSet<AbstractC1587520rIx<?>> LIZ = new LinkedHashSet<>();
    public final ASListenerS21S0100000_32 LIZJ = new ASListenerS21S0100000_32(this, 4);

    @Override // X.InterfaceC1591240rOx
    public final void LIZ() {
    }

    public final void LIZIZ() {
        LinearLayoutManager linearLayoutManager;
        DisplayTimeRecorder displayTimeRecorder;
        DisplayTimeRecorder displayTimeRecorder2;
        AbstractC1588890rLA abstractC1588890rLA;
        AbstractC1587520rIx<?> abstractC1587520rIx;
        LiveMessageRecyclerView liveMessageRecyclerView = this.LIZIZ;
        if (liveMessageRecyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = liveMessageRecyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                while (true) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = liveMessageRecyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractC1588890rLA) && (abstractC1588890rLA = (AbstractC1588890rLA) viewHolderFindViewHolderForAdapterPosition) != null && (abstractC1587520rIx = abstractC1588890rLA.a) != null && abstractC1587520rIx.LJJIJ().LIZIZ()) {
                        linkedHashSet.add(abstractC1587520rIx);
                    }
                    if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                        break;
                    } else {
                        iFindFirstVisibleItemPosition++;
                    }
                }
            }
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                AbstractC1587520rIx abstractC1587520rIx2 = (AbstractC1587520rIx) it.next();
                if (!this.LIZ.contains(abstractC1587520rIx2) && (displayTimeRecorder2 = abstractC1587520rIx2.LJJIJ().LIZ) != null) {
                    displayTimeRecorder2.LIZ(C1591250rOy.LIZ);
                }
            }
            Iterator<AbstractC1587520rIx<?>> it2 = this.LIZ.iterator();
            while (it2.hasNext()) {
                AbstractC1587520rIx<?> next = it2.next();
                if (!linkedHashSet.contains(next) && (displayTimeRecorder = next.LJJIJ().LIZ) != null) {
                    displayTimeRecorder.LIZ(C1591270rP0.LIZ);
                }
            }
            this.LIZ.clear();
            this.LIZ.addAll(linkedHashSet);
        }
    }
}
