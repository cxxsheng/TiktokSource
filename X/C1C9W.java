package X;

import android.app.RemoteInput;
import android.content.Intent;
import android.net.Uri;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1C9W, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1C9W {
    public static Set<String> LIZIZ(Object obj) {
        return ((RemoteInput) obj).getAllowedDataTypes();
    }

    public static Map<String, Uri> LIZJ(Intent intent, String str) {
        return RemoteInput.getDataResultsFromIntent(intent, str);
    }

    public static void LIZ(androidx.core.app.RemoteInput remoteInput, Intent intent, Map<String, Uri> map) {
        RemoteInput.addDataResultToIntent(androidx.core.app.RemoteInput.LIZ(remoteInput), intent, map);
    }

    public static RemoteInput.Builder LIZLLL(RemoteInput.Builder builder, String str, boolean z) {
        return builder.setAllowDataType(str, z);
    }
}
