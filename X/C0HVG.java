package X;

import android.text.TextUtils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.IMethodObserver;
import java.util.List;

/* renamed from: X.0HVG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HVG implements IMethodObserver {
    public static volatile C0HVG a;

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public final String getMethodName() {
        return "active_source_method";
    }

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public final String onMethodCall(ProcessEnum processEnum, List list) {
        if (list != null && list.size() > 0) {
            String str = (String) list.get(0);
            if (TextUtils.equals("dau", str)) {
                return String.valueOf(PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().curIsDau());
            }
            if (TextUtils.equals("transmit", str)) {
                return String.valueOf(PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().curIsTransmit());
            }
            return null;
        }
        return null;
    }
}
