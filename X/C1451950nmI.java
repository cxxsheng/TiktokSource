package X;

import androidx.recyclerview.widget.GridLayoutManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0nmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451950nmI implements C08UC {
    public final /* synthetic */ C1451960nmJ LIZ;

    public C1451950nmI(C1451960nmJ c1451960nmJ) {
        this.LIZ = c1451960nmJ;
    }

    public final void LIZ(int i, boolean z) {
        this.LIZ.LIZ();
        C08U8 c08u8 = this.LIZ.k;
        if (c08u8 != null) {
            int iMin = Math.min(c08u8.LLLLJI().size(), 4);
            GridLayoutManager gridLayoutManager = (GridLayoutManager) this.LIZ.j.getLayoutManager();
            if (gridLayoutManager.getSpanCount() != iMin) {
                gridLayoutManager.setSpanCount(iMin);
                this.LIZ.k.notifyDataSetChanged();
            }
        }
        InterfaceC1451940nmH interfaceC1451940nmH = this.LIZ.l;
        if (interfaceC1451940nmH != null) {
            interfaceC1451940nmH.LIZIZ(i, z);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSpecificMenuRemoveOrAdd but listener is null, menuType=");
        sb.append(i);
        ALogger.i("FloatWindow#LiveGameControlView", StringBuilderCache.release(sb));
    }
}
