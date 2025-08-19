package X;

/* renamed from: X.13RN, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13RN implements C0IMI {
    public final /* synthetic */ C13RO LIZ;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ() {
        /*
            r6 = this;
            X.13RO r0 = r6.LIZ
            java.lang.String r0 = r0.c
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8a
            X.13RO r0 = r6.LIZ
            java.lang.String r0 = r0.c
            com.ss.android.ugc.playerkit.model.ExCacheDir r5 = com.ss.android.ugc.playerkit.PlayerKitUtils.LIZJ(r0)
            if (r5 == 0) goto L8a
            X.13RO r4 = r6.LIZ
            r4.getClass()
            java.lang.String r0 = r5.getCacheDir()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8a
            java.lang.String r0 = r4.d
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4d
            java.lang.String r0 = r4.d
        L2d:
            java.io.File r2 = new java.io.File
            java.lang.String r1 = r5.getCacheDir()
            r2.<init>(r0, r1)
            boolean r0 = r2.isDirectory()
            if (r0 != 0) goto L3f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r2)
        L3f:
            boolean r0 = r2.exists()
            if (r0 != 0) goto L48
            r2.mkdirs()
        L48:
            java.lang.String r0 = r2.getAbsolutePath()
            return r0
        L4d:
            android.app.Application r3 = X.C20059413Tx.LIZ
            if (r3 == 0) goto L88
            java.io.File r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r3)
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            boolean r0 = r0.getMdlCachePathUseSdcard()
            if (r0 == 0) goto L7f
            com.ss.android.ugc.playerkit.simapicommon.IAppConfig r0 = X.C20059413Tx.LIZIZ()
            boolean r0 = r0.isDebug()
            if (r0 == 0) goto L6b
            java.io.File r2 = X.C1785190wRm.LIZIZ(r3)
        L6b:
            com.ss.android.ugc.playerkit.simapicommon.IAppConfig r0 = X.C20059413Tx.LIZIZ()
            java.lang.String r1 = r0.getChannel()
            java.lang.String r0 = "playback_simulator_test"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L7f
            java.io.File r2 = X.C1785190wRm.LIZIZ(r3)
        L7f:
            if (r2 == 0) goto L88
            java.lang.String r0 = r2.getAbsolutePath()
            r4.d = r0
            goto L2d
        L88:
            r0 = 0
            goto L2d
        L8a:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13RN.LIZ():java.lang.String");
    }

    public C13RN(C13RO c13ro) {
        this.LIZ = c13ro;
    }
}
