package X;

import android.content.Context;
import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ecom.service_annotation.ServiceDefaultImpl;
import java.util.List;
import org.json.JSONObject;

@ServiceDefaultImpl
/* renamed from: X.0DjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351330DjE implements IECHostLogService {
    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void logV1(Context context, String str, String str2, String str3, long j, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void logV3(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void monitorALog(Exception exc) {
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void monitorCommonLog(String str, String str2, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void uploadExceptionInfo(long j, long j2, String str) {
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void setAbSDKVersion(String str) {
        IECHostLogService.DefaultImpls.setAbSDKVersion(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final String addCommonParams(String str, boolean z) {
        return IECHostLogService.DefaultImpls.addCommonParams(this, str, z);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void logAdTrack(String str, List<String> list, Long l, String str2) {
        IECHostLogService.DefaultImpls.logAdTrack(this, str, list, l, str2);
    }
}
