package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.GlobalProxyLancet;

/* renamed from: X.05jV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1476605jV {
    public static void LIZ(String str, Context context, String str2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip((ClipboardManager) context.getSystemService("clipboard"), ClipData.newPlainText(str, str2));
    }
}
