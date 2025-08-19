package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21695619ol {
    public static InterfaceC21695719om LIZ;

    public static void LIZ(String str) {
        if (LIZ != null && !TextUtils.isEmpty(str)) {
            C21704119q8.LIZ(str);
            InterfaceC21695719om interfaceC21695719om = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TT_WEBVIEW");
            sb.append(str);
            StringBuilderCache.release(sb);
            interfaceC21695719om.getClass();
        }
    }
}
