package X;

import com.bytedance.android.logsdk.collect.data.ITrackData;
import java.util.Map;

/* renamed from: X.0Zvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC919760Zvv implements ITrackData {
    public InterfaceC919800Zvz a;

    public abstract void LIZ(Map<String, ? extends Object> map);

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public boolean isIgnored() {
        return false;
    }

    public final InterfaceC919800Zvz getTaskGraphV2() {
        return this.a;
    }
}
