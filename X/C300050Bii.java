package X;

import android.content.Context;
import android.text.ClipboardManager;
import android.text.TextUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300050Bii {
    public static final void LIZ(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str) && (context.getSystemService("clipboard") instanceof ClipboardManager)) {
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.text.ClipboardManager");
            ClipboardManager clipboardManager = (ClipboardManager) systemService;
            if (!HeliosOptimize.shouldSkip(101812, clipboardManager)) {
                Object[] objArr = {str};
                if (!HeliosOptimize.shouldSkip(101812, clipboardManager, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/CharSequence;)V");
                    extraInfo.setHashTokenValue(-1275988496);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(101812, "android/text/ClipboardManager", "setText", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            clipboardManager.setText(str);
        }
    }
}
