package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.077j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18528077j extends C18526077h {
    public final DataCenter LIZ;

    @Override // X.C18526077h, X.AbstractC18532077n
    public final String LIZIZ() {
        if (DataCenterExtensionsKt.isBroadcastScreenRecord(this.LIZ) && C18521077c.LIZ.getValue().booleanValue()) {
            return C1621630sBy.LJJIII(R.string.__res_0x7f118f69);
        }
        return C1621630sBy.LJJIII(R.string.__res_0x7f1191ad);
    }

    public C18528077j(DataCenter dataCenter) {
        this.LIZ = dataCenter;
    }
}
