package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.lynx.webview.adblock.TTAdblockClient;

/* renamed from: X.19pG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21698719pG implements InterfaceC19829612bT {
    public final boolean LIZ(String str) {
        String host;
        TTAdblockClient tTAdblockClient = C21697819p7.LIZ;
        if (TextUtils.isEmpty(str)) {
            host = null;
        } else {
            host = Uri.parse(str).getHost();
        }
        synchronized (tTAdblockClient) {
            if (tTAdblockClient.LJ == null) {
                return false;
            }
            return tTAdblockClient.LJ.LIZ(str, host);
        }
    }
}
