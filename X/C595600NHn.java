package X;

import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.lynx.tasm.LynxViewClient;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595600NHn implements InterfaceC344250DUu {
    public final AnnieXLynxView LIZ;

    @Override // X.InterfaceC344250DUu
    public final void release() {
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
    }

    @Override // X.InterfaceC344250DUu
    public final void updateData(Map<String, ? extends Object> newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            annieXLynxView.updateData(newData);
        }
    }

    public final void LIZ(final InterfaceC344280DUx client) {
        Intrinsics.checkNotNullParameter(client, "client");
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            annieXLynxView.addLynxViewClient(new LynxViewClient(client) { // from class: X.0NHo
                public final InterfaceC344280DUx a;

                @Override // com.lynx.tasm.LynxViewClient
                public final void onTimingSetup(Map<String, Object> map) {
                    this.a.onTimingSetup(map);
                }

                {
                    Intrinsics.checkNotNullParameter(client, "proxy");
                    this.a = client;
                }
            });
        }
    }

    public C595600NHn(AnnieXLynxView annieXLynxView, AnnieXLynxModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = annieXLynxView;
    }
}
