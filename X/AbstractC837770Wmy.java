package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.antiburn.ab.AntiBurnOptimizeDeviceTypeExp;
import com.ss.android.ugc.aweme.homepage.antiburn.ab.DeviceType;
import java.lang.ref.WeakReference;

/* renamed from: X.0Wmy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC837770Wmy {
    public boolean LIZ;
    public boolean LIZIZ;

    public abstract boolean LIZ(WeakReference<View> weakReference);

    public void LIZJ(WeakReference<View> weakReference) {
    }

    public abstract void LIZLLL(WeakReference<View> weakReference);

    public AbstractC837770Wmy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseAntiBurnManager init, antiBurnManager: ");
        sb.append(this);
        ALog.i("AntiBurn", StringBuilderCache.release(sb));
        LIZ(null);
        LIZLLL(null);
    }

    public final boolean LIZIZ() {
        boolean zLIZ;
        int iIntValue = ((Number) AntiBurnOptimizeDeviceTypeExp.LIZ.getValue()).intValue();
        if (iIntValue == DeviceType.ONLY_MODIFIED_DEVICE.getValue()) {
            zLIZ = LIZ(null);
        } else {
            zLIZ = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableAntiBurn: ");
        sb.append(zLIZ);
        sb.append(", deviceType: ");
        sb.append(iIntValue);
        ALog.i("AntiBurn", StringBuilderCache.release(sb));
        return zLIZ;
    }
}
