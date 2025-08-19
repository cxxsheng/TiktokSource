package X;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0Vkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811000Vkt implements InterfaceC811060Vkz {
    public final InterfaceC811070Vl0 LIZ;

    public final boolean LIZIZ() throws PackageManager.NameNotFoundException {
        Bundle bundle;
        C811010Vku c811010Vku = (C811010Vku) this.LIZ;
        if (c811010Vku.LIZ != null && !TextUtils.isEmpty("com.ss.android.article.news") && C0HN0.LIZ(c811010Vku.LIZ)) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.ss.android.article.news", C811010Vku.LIZ("com.ss.android.article.news", "bdopen.BdAuthorizeActivity")));
            ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(c811010Vku.LIZ.getPackageManager(), LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            int i = -1;
            if (c811010Vku.LIZ != null && !TextUtils.isEmpty("com.ss.android.article.news") && C0HN0.LIZ(c811010Vku.LIZ)) {
                try {
                    ActivityInfo activityInfo = c811010Vku.LIZ.getPackageManager().getActivityInfo(new ComponentName("com.ss.android.article.news", C811010Vku.LIZ("com.ss.android.article.news", "bdopen.BdAuthorizeActivity")), 128);
                    if (activityInfo != null && (bundle = activityInfo.metaData) != null) {
                        i = bundle.getInt("BD_PLATFORM_SDK_VERSION", -1);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (activityInfoResolveActivityInfo != null && activityInfoResolveActivityInfo.exported && i >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C811000Vkt(C811010Vku c811010Vku) {
        this.LIZ = c811010Vku;
    }

    public final boolean LIZ(Intent intent, InterfaceC811030Vkw interfaceC811030Vkw) {
        C811010Vku c811010Vku = (C811010Vku) this.LIZ;
        c811010Vku.getClass();
        if (interfaceC811030Vkw != null) {
            if (intent == null) {
                interfaceC811030Vkw.LIZJ();
                return false;
            }
            Bundle extras = intent.getExtras();
            if (extras == null) {
                interfaceC811030Vkw.LIZJ();
                return false;
            }
            int i = extras.getInt("_bytedance_params_type");
            Iterator it = ((ArrayList) c811010Vku.LIZIZ).iterator();
            while (it.hasNext()) {
                if (((InterfaceC811050Vky) it.next()).LIZ(i, extras, interfaceC811030Vkw)) {
                    return true;
                }
            }
            interfaceC811030Vkw.LIZJ();
            return false;
        }
        return false;
    }
}
