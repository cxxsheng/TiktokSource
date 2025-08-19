package X;

import android.text.TextUtils;
import com.ss.android.common.applog.AppLog;

/* renamed from: X.19hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21652919hs {
    public static int LIZ;
    public static InterfaceC21653019ht LIZIZ;

    public static boolean LIZ(int i, String str) {
        int i2 = LIZ;
        if (i2 == 0 || i != i2) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        InterfaceC21653019ht interfaceC21653019ht = LIZIZ;
        if (interfaceC21653019ht != null && interfaceC21653019ht.filter(str)) {
            return true;
        }
        AbstractC20463614vX eventFilter = AppLog.getEventFilter();
        if (eventFilter != null && !eventFilter.LIZ(str, null)) {
            return false;
        }
        AbstractC20463614vX eventFilterFromClient = AppLog.getEventFilterFromClient();
        if (eventFilterFromClient == null || eventFilterFromClient.LIZ(str, null)) {
            return true;
        }
        return false;
    }
}
