package X;

import com.bytedance.android.monitorV2.base.BaseReportData;
import com.bytedance.android.monitorV2.base.IMonitorData;
import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.coremedia.iso.boxes.PerformerBox;
import org.json.JSONObject;

/* renamed from: X.1A9E, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1A9E extends BaseReportData {
    public final C1GWA LIZ;
    public final String LIZIZ = PerformerBox.TYPE;
    public final String LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;

    @Override // com.bytedance.android.monitorV2.base.IReportData
    public final /* bridge */ /* synthetic */ IMonitorData getContainerBase() {
        return null;
    }

    @Override // com.bytedance.android.monitorV2.base.IReportData
    public final String getContainerType() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.monitorV2.base.IReportData
    public final String getEventType() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.monitorV2.base.IReportData
    public final JSONObject getJsBase() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.monitorV2.base.IReportData
    public final JSONObject getJsInfo() {
        return this.LJ;
    }

    @Override // com.bytedance.android.monitorV2.base.BaseReportData, com.bytedance.android.monitorV2.base.IReportData
    public final NativeCommon getNativeBase() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.monitorV2.base.BaseReportData, com.bytedance.android.monitorV2.base.IReportData
    public final IMonitorData getNativeBase() {
        return this.LIZ;
    }

    public C1A9E(C1GWA c1gwa, String str) {
        this.LIZ = c1gwa;
        this.LIZJ = str;
    }
}
