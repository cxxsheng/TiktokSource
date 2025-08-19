package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.davinciresource.jni.CKLogger;
import com.ss.ugc.android.davinciresource.jni.CKMonitorParams;
import com.ss.ugc.android.davinciresource.jni.ICKMonitor;

/* renamed from: X.1FhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317771FhE extends ICKMonitor {
    public ICKMonitor LIZ;

    public C2317771FhE() {
        this(0);
    }

    public C2317771FhE(int i) {
        this.LIZ = null;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKMonitor
    public void onEvent(String str, int i, String str2, CKMonitorParams cKMonitorParams) {
        ICKMonitor iCKMonitor = this.LIZ;
        if (iCKMonitor != null) {
            iCKMonitor.onEvent(str, i, str2, cKMonitorParams);
            return;
        }
        CKLogger cKLoggerObtain = CKLogger.obtain();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CKMonitorProxy] Key: ");
        sb.append(str);
        sb.append(", StatusCode: ");
        sb.append(i);
        sb.append(", Message: ");
        sb.append(str2);
        sb.append(", Params: ");
        sb.append(cKMonitorParams);
        cKLoggerObtain.i(StringBuilderCache.release(sb));
    }
}
