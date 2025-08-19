package X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import androidx.core.provider.FontRequest;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;

/* renamed from: X.1A27, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A27 extends C1A2B {
    public static final C441260HBx LIZLLL = new Object() { // from class: X.0HBx
        public static void LIZ(Context context, ContentObserver contentObserver) {
            ContentResolver contentResolver = context.getContentResolver();
            if (!HeliosOptimize.shouldSkip(100601, contentResolver)) {
                Object[] objArr = {contentObserver};
                if (!HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
                    extraInfo.setHashTokenValue(-583347652);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            contentResolver.unregisterContentObserver(contentObserver);
        }
    };

    public C1A27(Context context, FontRequest fontRequest) {
        super(new C1A25(context, fontRequest));
    }
}
