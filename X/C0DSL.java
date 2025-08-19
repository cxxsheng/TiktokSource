package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.WindowManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0DSL, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DSL {
    public static String LIZ;

    public static String LIZ(Context context) {
        if (!TextUtils.isEmpty(LIZ)) {
            return LIZ;
        }
        if (context == null) {
            return "";
        }
        LIZ = "";
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            int width = windowManager.getDefaultDisplay().getWidth();
            int height = windowManager.getDefaultDisplay().getHeight();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(width);
            sb.append("x");
            sb.append(height);
            LIZ = StringBuilderCache.release(sb);
        }
        return LIZ;
    }
}
