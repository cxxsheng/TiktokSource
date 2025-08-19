package X;

import android.net.Uri;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.118E, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C118E {
    @JvmStatic
    public static final boolean LIZ(String str) {
        String host;
        String host2;
        if (str == null) {
            return false;
        }
        Uri uri = Uri.parse(str);
        String path = null;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (!StringsKt__StringsJVMKt.equals("chatting", host, true)) {
            if (uri != null) {
                host2 = uri.getHost();
            } else {
                host2 = null;
            }
            if (!StringsKt__StringsJVMKt.equals("chat", host2, true)) {
                return false;
            }
        }
        if (uri != null) {
            path = uri.getPath();
        }
        if (!StringsKt__StringsJVMKt.equals("/message", path, true)) {
            return false;
        }
        return true;
    }
}
