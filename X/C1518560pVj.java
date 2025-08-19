package X;

import com.bytedance.android.annie.bridge.method.permission.Permission;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518560pVj {
    public static Permission LIZ(String str) {
        if (str != null) {
            try {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String upperCase = str.toUpperCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return Permission.valueOf(upperCase);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.per.per60", "gpebna", "java/lang/Exception", ProfileManager.VERSION);
                return Permission.UNKNOWN;
            }
        }
        return Permission.UNKNOWN;
    }
}
