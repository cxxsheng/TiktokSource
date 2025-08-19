package X;

import com.google.gson.JsonObject;

/* renamed from: X.0iLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243250iLg {
    public static boolean LIZ;
    public static final JsonObject LIZIZ;

    static {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("enable", Boolean.TRUE);
        jsonObject.addProperty("zdp_init_strategy", (Number) 0);
        jsonObject.addProperty("sample_rate", (Number) 1);
        LIZIZ = jsonObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            boolean r0 = X.C1243250iLg.LIZ
            r5 = 1
            if (r0 != 0) goto L54
            com.bytedance.timon.network.api.NetworkComplianceBusinessService r1 = com.bytedance.timon.network.impl.NetworkComplianceBusinessServiceImpl.LIZ()
            java.lang.String r0 = "timon_network_downlink_encryption"
            com.google.gson.JsonObject r2 = r1.LJJIIJ(r0)
            if (r2 == 0) goto L5e
            java.util.Set r1 = r2.keySet()
            java.lang.String r0 = "config.keySet()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L5e
            com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager.LIZ(r2)
        L25:
            X.0iLh r0 = com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager.LIZIZ
            if (r0 == 0) goto L5a
            int r1 = r0.LJII()
            if (r1 == r5) goto L5a
            r0 = 2
            if (r1 != r0) goto L54
            X.0iLh r0 = com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager.LIZIZ
            if (r0 == 0) goto L57
            long r3 = r0.LJI()
        L3a:
            kotlin.Lazy r0 = com.bytedance.timonbase.utils.TMThreadUtils.LIZ
            r0 = 302(0x12e, float:4.23E-43)
            kotlin.jvm.internal.AFLambdaS325S0000000_27 r2 = kotlin.jvm.internal.AFLambdaS325S0000000_27.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS325S0000000_27 r2 = (kotlin.jvm.internal.AFLambdaS325S0000000_27) r2
            kotlin.Lazy r0 = com.bytedance.timonbase.utils.TMThreadUtils.LIZJ
            java.lang.Object r1 = r0.getValue()
            android.os.Handler r1 = (android.os.Handler) r1
            X.0Wei r0 = new X.0Wei
            r0.<init>(r2)
            r1.postDelayed(r0, r3)
        L54:
            X.C1243250iLg.LIZ = r5
            return
        L57:
            r3 = 5000(0x1388, double:2.4703E-320)
            goto L3a
        L5a:
            com.bytedance.timon.network.body.decrypt.zdp.ZdpSdkManager.LIZLLL()
            goto L54
        L5e:
            kotlin.Lazy r0 = com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager.LIZ
            com.google.gson.JsonObject r0 = X.C1243250iLg.LIZIZ
            com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager.LIZ(r0)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1243250iLg.LIZ():void");
    }
}
