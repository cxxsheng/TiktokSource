package X;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HTR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTR {
    public static boolean LIZ(Intent intent) {
        Object obj;
        Bundle extras = intent.getExtras();
        if (extras == null || (obj = extras.get("from_notification")) == null) {
            return false;
        }
        if (obj instanceof String) {
            try {
                return Boolean.parseBoolean((String) obj);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.pus.sma8", "gbooex", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return false;
            }
        }
        try {
            return ((Boolean) obj).booleanValue();
        } catch (ClassCastException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.pus.sma8", "gbooex", "java/lang/ClassCastException", ProfileManager.VERSION);
            return false;
        }
    }

    public static int LIZIZ(Intent intent, String str, int i) {
        Object obj;
        Bundle extras = intent.getExtras();
        if (extras == null || (obj = extras.get(str)) == null) {
            return i;
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.pus.sma8", "gint3ex", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return i;
            }
        }
        try {
            return ((Integer) obj).intValue();
        } catch (ClassCastException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.pus.sma8", "gint3ex", "java/lang/ClassCastException", ProfileManager.VERSION);
            return i;
        }
    }
}
