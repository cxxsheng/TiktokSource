package X;

import com.ss.ugc.android.davinciresource.jni.CKConfigCenter;
import com.ss.ugc.android.davinciresource.jni.CKLogLevel;
import com.ss.ugc.android.davinciresource.jni.ICKLogger;

/* renamed from: X.0eZS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098030eZS extends ICKLogger {
    public ICKLogger LIZ;

    public C1098030eZS() {
        this(0);
    }

    public C1098030eZS(int i) {
        this.LIZ = null;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.ICKLogger
    public final void onLog(CKLogLevel cKLogLevel, String str) {
        if (cKLogLevel != null && str != null) {
            if (cKLogLevel.swigValue() <= CKLogLevel.LEVEL_DEBUG.swigValue() && !CKConfigCenter.getGlobalABConfig().isDebugEnvironment()) {
                return;
            }
            ICKLogger iCKLogger = this.LIZ;
            if (iCKLogger != null) {
                iCKLogger.onLog(cKLogLevel, str);
            } else {
                int[] iArr = C1097880eZD.LIZ;
                cKLogLevel.ordinal();
            }
        }
    }
}
