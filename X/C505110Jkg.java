package X;

import android.content.Intent;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505110Jkg {
    public static final Map<String, Intent> LIZ = new ConcurrentHashMap();

    public static Intent LIZIZ(String str) {
        if (str != null) {
            return (Intent) ((ConcurrentHashMap) LIZ).remove(str);
        }
        return null;
    }

    public static String LIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ((ConcurrentHashMap) LIZ).put(string, intent);
        return string;
    }
}
