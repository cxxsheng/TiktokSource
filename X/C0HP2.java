package X;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0HP2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HP2 {
    public static void LIZ(ContentResolver contentResolver, String str, Bundle bundle) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                contentResolver.call("com.xiaomi.mirror.callprovider", str, (String) null, bundle);
            } else {
                GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contentResolver, new Uri.Builder().scheme(MiPushMessage.KEY_CONTENT).authority("com.xiaomi.mirror.callprovider").build(), str, null, bundle);
            }
        } catch (IllegalArgumentException | NullPointerException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
