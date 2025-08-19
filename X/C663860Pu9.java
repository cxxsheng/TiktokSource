package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.revenue.game.wm.MultiLinkGameWindowManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663860Pu9 implements InterfaceC308020BvZ {
    public final /* synthetic */ MultiLinkGameWindowManager LIZ;

    public C663860Pu9(MultiLinkGameWindowManager multiLinkGameWindowManager) {
        this.LIZ = multiLinkGameWindowManager;
    }

    @Override // X.InterfaceC308020BvZ
    public final void LIZ(AbstractC307990BvW store, Object obj) {
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(store, "store");
        C659270Pmk c659270Pmk = this.LIZ.r;
        if (c659270Pmk != null) {
            C663870PuA action = C663870PuA.LIZIZ;
            Intrinsics.checkNotNullParameter(action, "action");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("do layer action action:");
            sb.append(action);
            sb.append(" to all");
            ALogger.i("EffectCollect", StringBuilderCache.release(sb));
            RecyclerView recyclerView = c659270Pmk.LIZ;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                int itemCount = adapter.getItemCount();
                for (int i = 0; i < itemCount; i++) {
                    Object objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                    if (objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml) {
                        ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL().LJIIJ(i, action, obj);
                    }
                }
            }
        }
    }
}
