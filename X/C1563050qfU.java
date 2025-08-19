package X;

import android.net.Uri;
import com.bytedance.lynx.hybrid.service.utils.KitType;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563050qfU {
    public static final KitType LIZ(Uri uri) {
        String host;
        if (uri.isHierarchical() && (host = uri.getHost()) != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "lynxview", false, 2, (Object) null)) {
                return KitType.LYNX;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "webview", false, 2, (Object) null)) {
                return KitType.WEB;
            }
        }
        return KitType.UNKNOWN;
    }
}
