package X;

import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.PangolinEnabledCallback;
import com.minigame.merge.miniapp.ad.AdApiServiceImpl;

/* renamed from: X.0wy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1805250wy8 implements PangolinEnabledCallback {
    public final /* synthetic */ C1805230wy6 LIZ;
    public final /* synthetic */ GameAdModel LIZIZ;
    public final /* synthetic */ AdCallback LIZJ;
    public final /* synthetic */ AdApiServiceImpl LIZLLL;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if (r3.equals("destroy") == false) goto L7;
     */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.PangolinEnabledCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResult(boolean r16) {
        /*
            r15 = this;
            if (r16 == 0) goto Laf
            com.minigame.merge.miniapp.ad.AdApiServiceImpl r0 = r15.LIZLLL
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
            android.app.Activity r0 = r0.getCurrentActivity()
            if (r0 == 0) goto Laf
            X.0wy6 r1 = r15.LIZ
            com.minigame.merge.miniapp.ad.AdApiServiceImpl r0 = r15.LIZLLL
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
            android.app.Activity r9 = r0.getCurrentActivity()
            com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel r2 = r15.LIZIZ
            r1.getClass()
            java.lang.String r3 = r2.type
            r3.getClass()
            int r0 = r3.hashCode()
            r8 = 0
            r6 = 1
            switch(r0) {
                case 3327206: goto L3b;
                case 3529469: goto L4e;
                case 1557372922: goto L80;
                default: goto L2d;
            }
        L2d:
            com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback r4 = r15.LIZJ
            java.lang.String r3 = "F"
            java.lang.String r2 = "can not operate video ad"
            r1 = 1003(0x3eb, float:1.406E-42)
            r0 = 91
            r4.onFailure(r1, r0, r3, r2)
            return
        L3b:
            java.lang.String r0 = "load"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L2d
            java.lang.String r1 = "loaded"
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r2.onAdStateChanged(r1, r0)
            goto L2d
        L4e:
            java.lang.String r0 = "show"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L2d
            java.lang.Class<X.0wy6> r7 = X.C1805230wy6.class
            monitor-enter(r7)
            boolean r0 = X.C1805230wy6.LIZLLL     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            if (r0 != 0) goto L7e
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r1.LIZJ     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            java.lang.String r10 = r0.getAppId()     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo r0 = com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil.getHostInfo()     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            java.lang.String r11 = r0.getAppId()     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            java.lang.String r12 = r1.LIZIZ     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            java.lang.String r13 = r1.LIZ     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            X.0wy7 r14 = new X.0wy7     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            r14.<init>()     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkInformUtil.playPangolinAd(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            X.C1805230wy6.LIZLLL = r6     // Catch: java.lang.Exception -> L8b java.lang.Throwable -> La6
            goto L89
        L7e:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> La6
            goto L2d
        L80:
            java.lang.String r0 = "destroy"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto La9
            goto L2d
        L89:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> La6
            goto La9
        L8b:
            r5 = move-exception
            java.lang.String r4 = "c.mi.me.m.ad.pan11"
            java.lang.String r3 = "opeviad"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r1, r0)     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = "tmg_PangolinAdManager"
            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> La6
            r0[r8] = r5     // Catch: java.lang.Throwable -> La6
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r1, r0)     // Catch: java.lang.Throwable -> La6
            X.C1805230wy6.LIZ(r2, r6)     // Catch: java.lang.Throwable -> La6
            monitor-exit(r7)     // Catch: java.lang.Throwable -> La6
            goto La9
        La6:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> La6
            throw r0
        La9:
            com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback r0 = r15.LIZJ
            r0.onSuccess()
            return
        Laf:
            com.minigame.merge.miniapp.ad.AdApiServiceImpl r0 = r15.LIZLLL
            X.0wyE r1 = r0.getGameAdManager()
            if (r1 == 0) goto Lc0
            X.0wy9 r0 = new X.0wy9
            r0.<init>(r15, r1)
            com.bytedance.bdp.appbase.base.thread.BdpThreadUtil.runOnUIThread(r0)
            return
        Lc0:
            com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback r0 = r15.LIZJ
            r0.onContextException()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1805250wy8.onResult(boolean):void");
    }

    public C1805250wy8(AdApiServiceImpl adApiServiceImpl, C1805230wy6 c1805230wy6, GameAdModel gameAdModel, AdCallback adCallback) {
        this.LIZLLL = adApiServiceImpl;
        this.LIZ = c1805230wy6;
        this.LIZIZ = gameAdModel;
        this.LIZJ = adCallback;
    }
}
