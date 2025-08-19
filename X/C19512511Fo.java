package X;

import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpLocalTestDevToolService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19512511Fo implements BdpLocalTestDevToolService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpLocalTestDevToolService
    public final void clearAllMockSettings() {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpLocalTestDevToolService
    public final JSONObject getMockSettings(String settingsKey) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpLocalTestDevToolService
    public final boolean hasMockSettings(String settingsKey) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpLocalTestDevToolService
    public final JSONObject removeMockSettings(String settingsKey) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpLocalTestDevToolService
    public final void setMockSettings(String settingsKey, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
    }
}
