package X;

import com.bytedance.sdk.account.settings.ISettingsGetter;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.14Vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC20319314Vw {
    public static final /* synthetic */ KProperty[] LJFF;
    public volatile JSONObject LIZ;
    public volatile JSONObject LIZIZ;
    public final long LIZJ = 1000;
    public final C20319614Vz LIZLLL = new C20319614Vz(ISettingsGetter.class);
    public long LJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbstractC20319314Vw.class), "settingGetterService", "getSettingGetterService()Lcom/bytedance/sdk/account/settings/ISettingsGetter;");
        Reflection.property1(propertyReference1Impl);
        LJFF = new KProperty[]{propertyReference1Impl};
    }

    public abstract void LIZIZ();

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(X.AbstractC20319314Vw r10) {
        /*
            X.14Vz r2 = r10.LIZLLL
            kotlin.reflect.KProperty[] r1 = X.AbstractC20319314Vw.LJFF
            r0 = 0
            r0 = r1[r0]
            java.lang.Object r1 = r2.getValue(r10, r0)
            com.bytedance.sdk.account.settings.ISettingsGetter r1 = (com.bytedance.sdk.account.settings.ISettingsGetter) r1
            r10.LIZIZ()
            java.lang.String r0 = "account_monitor_config"
            org.json.JSONObject r9 = r1.getSettings(r0)
            long r5 = java.lang.System.currentTimeMillis()
            org.json.JSONObject r0 = r10.LIZ
            if (r9 == r0) goto L3a
            long r3 = r10.LIZJ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L36
            long r7 = r10.LJ
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 < 0) goto L36
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 <= 0) goto L36
            long r1 = r5 - r7
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L3a
        L36:
            r10.LIZ = r9
            r10.LJ = r5
        L3a:
            org.json.JSONObject r0 = r10.LIZ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC20319314Vw.LIZ(X.14Vw):org.json.JSONObject");
    }
}
