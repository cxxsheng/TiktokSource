package X;

import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Ojs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C632010Ojs implements InterfaceC626400Oap {
    public final Map<String, String> LIZ;

    @Override // X.InterfaceC626400Oap
    public final Map<String, String> getValue() {
        return this.LIZ;
    }

    public C632010Ojs(ECRoomState eCRoomState) {
        Map<String, String> reportParams;
        this.LIZ = (eCRoomState == null || (reportParams = eCRoomState.getReportParams()) == null) ? MapsKt__MapsKt.emptyMap() : reportParams;
    }
}
