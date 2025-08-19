package X;

import com.bytedance.android.live.broadcast.api.model.PreviewStatusInfo;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget;

/* renamed from: X.0o0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1461030o0w implements InterfaceC1414720moF<C1461040o0x> {
    public final /* synthetic */ LiveToolbarWidget LIZ;

    public C1461030o0w(LiveToolbarWidget liveToolbarWidget) {
        this.LIZ = liveToolbarWidget;
    }

    public final void LIZ(C0BVS c0bvs) {
        boolean z;
        C1461040o0x c1461040o0x = (C1461040o0x) c0bvs;
        if (this.LIZ.dataCenter.has("data_live_broadcast_preview_info") && ((Boolean) this.LIZ.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
            ((PreviewStatusInfo) this.LIZ.dataCenter.get("data_live_broadcast_preview_info", (String) new PreviewStatusInfo())).setTransformCardCount(c1461040o0x.LIZ());
            C1460190nza c1460190nza = (C1460190nza) this.LIZ.dataCenter.get("data_live_mini_app_commerce_status", (String) new C1460190nza());
            if (!c1460190nza.LJIILIIL) {
                if (c1461040o0x.LIZ() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1460190nza.LJ = z;
                this.LIZ.dataCenter.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza);
            }
        }
    }
}
