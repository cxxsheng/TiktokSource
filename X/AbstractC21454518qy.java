package X;

import android.content.Context;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import org.json.JSONObject;

/* renamed from: X.18qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21454518qy {
    public JSONObject LIZIZ() {
        return null;
    }

    public Integer LIZJ() {
        return null;
    }

    public Float LIZLLL() {
        return null;
    }

    public Integer LJ() {
        return null;
    }

    public Integer LJFF() {
        return null;
    }

    public Boolean LJIIIIZZ() {
        return null;
    }

    public Integer LIZ() {
        Context applicationContext = null;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null) {
            applicationContext = iAppContextDepend.getApplicationContext();
        }
        C1220500hkz.LIZ(applicationContext);
        return Integer.valueOf(C1220500hkz.LIZJ);
    }

    public Boolean LJII() {
        Context applicationContext = null;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null) {
            applicationContext = iAppContextDepend.getApplicationContext();
        }
        C1220500hkz.LIZ(applicationContext);
        return Boolean.valueOf(C1220500hkz.LIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C13E7 LJI() {
        /*
            com.bytedance.android.ad.rewarded.settings.BDARSettingsManager r0 = com.bytedance.android.ad.rewarded.settings.BDARSettingsManager.INSTANCE
            com.bytedance.android.ad.rewarded.settings.BDARSettingsModel r0 = r0.getSettings()
            if (r0 == 0) goto L13
            boolean r1 = r0.LJIIZILJ()
            r0 = 1
            if (r1 != r0) goto L13
        Lf:
            r4 = 0
            if (r0 != 0) goto L15
            return r4
        L13:
            r0 = 0
            goto Lf
        L15:
            java.lang.Class<X.18r3> r0 = X.InterfaceC21455018r3.class
            java.lang.Object r3 = com.bytedance.android.ad.rewarded.spi.BDAServiceManager.getService(r0, r4)
            X.18r3 r3 = (X.InterfaceC21455018r3) r3
            if (r3 != 0) goto L24
            X.0HjO r3 = new X.0HjO
            r3.<init>()
        L24:
            X.13E7 r2 = new X.13E7
            java.lang.Class<com.bytedance.android.ad.sdk.api.IAppContextDepend> r0 = com.bytedance.android.ad.sdk.api.IAppContextDepend.class
            java.lang.Object r0 = com.bytedance.android.ad.rewarded.spi.BDAServiceManager.getService(r0, r4)
            com.bytedance.android.ad.sdk.api.IAppContextDepend r0 = (com.bytedance.android.ad.sdk.api.IAppContextDepend) r0
            if (r0 == 0) goto L4e
            android.content.Context r0 = r0.getApplicationContext()
        L34:
            java.lang.String r1 = r3.LIZIZ(r0)
            java.lang.Class<com.bytedance.android.ad.sdk.api.IAppContextDepend> r0 = com.bytedance.android.ad.sdk.api.IAppContextDepend.class
            java.lang.Object r0 = com.bytedance.android.ad.rewarded.spi.BDAServiceManager.getService(r0, r4)
            com.bytedance.android.ad.sdk.api.IAppContextDepend r0 = (com.bytedance.android.ad.sdk.api.IAppContextDepend) r0
            if (r0 == 0) goto L46
            android.content.Context r4 = r0.getApplicationContext()
        L46:
            java.lang.String r0 = r3.LIZ(r4)
            r2.<init>(r1, r0)
            return r2
        L4e:
            r0 = r4
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC21454518qy.LJI():X.13E7");
    }
}
