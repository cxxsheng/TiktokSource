package X;

import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.19vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21739819vt {
    public static PendingIntent LIZ(Context context) {
        try {
            Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context.getContentResolver(), new Uri.Builder().scheme(MiPushMessage.KEY_CONTENT).authority("com.google.ar.core.services.arcorecontentprovider").path("").build(), "getSetupIntent", context.getPackageName(), null);
            if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getParcelable("intent");
            if (pendingIntent != null) {
                return pendingIntent;
            }
            String string = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getString("exceptionType", "");
            if (string.isEmpty()) {
                return null;
            }
            if (!string.equals(UnavailableDeviceNotCompatibleException.class.getName())) {
                if (!string.equals(UnavailableUserDeclinedInstallationException.class.getName())) {
                    Class clsAsSubclass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(string).asSubclass(RuntimeException.class);
                    String string2 = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getString("exceptionText", null);
                    if (string2 != null) {
                        throw ((RuntimeException) clsAsSubclass.getConstructor(String.class).newInstance(string2));
                    }
                    throw ((RuntimeException) clsAsSubclass.getConstructor(new Class[0]).newInstance(new Object[0]));
                }
                throw new UnavailableUserDeclinedInstallationException();
            }
            throw new UnavailableDeviceNotCompatibleException();
        } catch (ReflectiveOperationException | RuntimeException unused) {
            return null;
        }
    }
}
