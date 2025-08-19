package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.186o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212727186o {
    public static void LIZ(Object obj, Object obj2) {
        if (obj != null) {
        } else {
            throw new NullPointerException(String.valueOf(obj2));
        }
    }

    public static void LIZIZ(boolean z, Object obj) {
        if (z) {
        } else {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void LIZJ(boolean z, String str, long j) {
        String strValueOf;
        if (!z) {
            Long lValueOf = Long.valueOf(j);
            char c = 0;
            Object[] objArr = {lValueOf};
            try {
                strValueOf = String.valueOf(lValueOf);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.jed.mo.guava.ba.Strings", "lenientToString", "java/lang/Exception", ProfileManager.VERSION);
                String str2 = lValueOf.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(lValueOf));
                Logger.getLogger("com.bytedance.jedi.model.guava.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e);
                strValueOf = "<" + str2 + " threw " + e.getClass().getName() + ">";
            }
            objArr[0] = strValueOf;
            StringBuilder sb = new StringBuilder(str.length() + 16);
            int i = 0;
            int iIndexOf = str.indexOf("%s", 0);
            if (iIndexOf != -1) {
                sb.append((CharSequence) str, 0, iIndexOf);
                sb.append(objArr[0]);
                i = iIndexOf + 2;
                c = 1;
            }
            sb.append((CharSequence) str, i, str.length());
            if (c < 1) {
                sb.append(" [");
                sb.append(objArr[c]);
                sb.append(']');
            }
            throw new IllegalStateException(sb.toString());
        }
    }
}
