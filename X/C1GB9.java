package X;

import Y.ARunnableS171S0000000_50;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.spi.ConfigTask;
import com.bytedance.pia.core.utils.DefaultResourceLoader;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.vmsdk.VmSdk;
import com.bytedance.vmsdk.worker.JsWorker;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.1GB9, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GB9 {
    public static final C1GB9 LIZJ = new C1GB9();
    public final long LIZ = System.currentTimeMillis();
    public final long LIZIZ;

    public C1GB9() {
        C1GBC c1gbc;
        ConfigTask.get().run();
        C2332381GBl.LJIJJLI = C1GBB.LIZ.getApplicationContext();
        if (!C1GBS.LIZIZ && C1GBS.LIZ.compareAndSet(false, true)) {
            if (JsWorker.initialize()) {
                C1GBS.LIZIZ = true;
            } else {
                String vmSdkPluginName = VmSdk.getVmSdkPluginName();
                JsWorker.preLoadPlugin(vmSdkPluginName);
                if (JsWorker.initializeWithPlugin2(vmSdkPluginName)) {
                    C1GBS.LIZIZ = true;
                }
            }
        }
        if (C1GBB.LIZLLL == null) {
            C1G1G<C1G1A> c1g1g = new C1G1G() { // from class: X.1G1B
                @Override // X.C1G1G
                public final Object create() {
                    return new DefaultResourceLoader();
                }

                @Override // X.C1G1G
                public final Object create(Object obj) {
                    return create();
                }
            };
            if (C1GBB.LIZLLL == null) {
                C1GBB.LIZLLL = c1g1g;
            }
        }
        if (C1GBB.LJFF == null) {
            C1G1G<InterfaceC410580Fwb> c1g1g2 = new C1G1G() { // from class: X.1G1F
                @Override // X.C1G1G
                public final Object create() {
                    return new InterfaceC410580Fwb() { // from class: X.1G1E
                        @Override // X.InterfaceC410580Fwb
                        public final Object create(String str, Class cls) {
                            return RetrofitUtils.createSsService(str, cls);
                        }
                    };
                }

                @Override // X.C1G1G
                public final Object create(Object obj) {
                    return create();
                }
            };
            if (C1GBB.LJFF == null) {
                C1GBB.LJFF = c1g1g2;
            }
        }
        ThreadUtil.LIZLLL(new ARunnableS171S0000000_50(13));
        Runnable runnable = C1GBB.LIZIZ;
        if (runnable != null) {
            runnable.run();
        }
        C1GBC c1gbc2 = new C1GBC() { // from class: X.1GBL
            /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
            @Override // X.C1GBC
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C2332391GBm r5) {
                /*
                    r4 = this;
                    super.LIZ(r5)
                    boolean r0 = r5.LJIIIZ()
                    if (r0 == 0) goto L6c
                    java.lang.Class<com.bytedance.pia.core.plugins.BridgePlugin> r0 = com.bytedance.pia.core.plugins.BridgePlugin.class
                    r2 = 0
                    r5.LJIIIIZZ(r0, r2)
                    java.lang.Class<com.bytedance.pia.core.plugins.PiaPropsPlugin> r0 = com.bytedance.pia.core.plugins.PiaPropsPlugin.class
                    r5.LJIIIIZZ(r0, r2)
                    android.net.Uri r3 = android.net.Uri.EMPTY
                    com.bytedance.pia.core.setting.Config r0 = r5.LIZLLL
                    java.lang.String r0 = r0.LIZLLL()
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L2c
                    com.bytedance.pia.core.setting.Config r0 = r5.LIZLLL
                    java.lang.String r0 = r0.LIZLLL()
                    android.net.Uri r3 = android.net.Uri.parse(r0)
                L2c:
                    kotlin.Lazy<com.bytedance.pia.core.setting.Settings> r0 = com.bytedance.pia.core.setting.Settings.LJJIII
                    com.bytedance.pia.core.setting.Settings r0 = X.C19869612hv.LIZ()
                    boolean r0 = r0.LJIIJ()
                    if (r0 == 0) goto L5a
                    java.lang.Class<X.1GBV> r1 = X.C1GBV.class
                    monitor-enter(r1)
                    X.1GBV r0 = X.C1GBV.LJIIJ     // Catch: java.lang.Throwable -> L53
                    if (r0 == 0) goto L56
                    X.1GBV r0 = X.C1GBV.LJIIJ     // Catch: java.lang.Throwable -> L53
                    android.net.Uri r0 = r0.LIZ     // Catch: java.lang.Throwable -> L53
                    boolean r0 = r0.equals(r3)     // Catch: java.lang.Throwable -> L53
                    if (r0 == 0) goto L56
                    X.1GBV r0 = X.C1GBV.LJIIJ     // Catch: java.lang.Throwable -> L53
                    boolean r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L53
                    if (r0 == 0) goto L56
                    r0 = 1
                    goto L57
                L53:
                    r0 = move-exception
                    monitor-exit(r1)
                    throw r0
                L56:
                    r0 = 0
                L57:
                    monitor-exit(r1)
                    if (r0 == 0) goto L6d
                L5a:
                    com.bytedance.pia.core.setting.Config r0 = r5.LIZLLL
                    boolean r0 = r0.LJIIIZ()
                    if (r0 == 0) goto L6d
                    java.lang.Class<com.bytedance.pia.core.plugins.StreamingPlugin> r0 = com.bytedance.pia.core.plugins.StreamingPlugin.class
                    r5.LJIIIIZZ(r0, r2)
                L67:
                    java.lang.Class<com.bytedance.pia.core.plugins.ManifestPlugin> r0 = com.bytedance.pia.core.plugins.ManifestPlugin.class
                    r5.LJIIIIZZ(r0, r2)
                L6c:
                    return
                L6d:
                    X.C1GBV.LIZIZ(r3)
                    java.lang.Class<com.bytedance.pia.core.plugins.HtmlPlugin> r0 = com.bytedance.pia.core.plugins.HtmlPlugin.class
                    r5.LJIIIIZZ(r0, r2)
                    java.lang.Class<com.bytedance.pia.core.plugins.BootPlugin> r0 = com.bytedance.pia.core.plugins.BootPlugin.class
                    r5.LJIIIIZZ(r0, r2)
                    X.12fQ r0 = X.C1GBB.LIZJ
                    if (r0 == 0) goto L9e
                    X.12fR r0 = r0.getPIAConfig()
                    if (r0 == 0) goto L9e
                    java.lang.Boolean r0 = r0.LIZIZ()
                    if (r0 == 0) goto L9e
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L9e
                    com.bytedance.pia.core.setting.Config r0 = r5.LIZLLL
                    java.util.Set r1 = r0.LIZ()
                    java.lang.String r0 = "preload"
                    boolean r0 = r1.contains(r0)
                    if (r0 == 0) goto L67
                L9e:
                    java.lang.Class<com.bytedance.pia.core.plugins.PreloadPlugin> r0 = com.bytedance.pia.core.plugins.PreloadPlugin.class
                    r5.LJIIIIZZ(r0, r2)
                    goto L67
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1GBL.LIZ(X.1GBm):void");
            }
        };
        C1GBC c1gbc3 = C1GBC.LIZIZ;
        C1GBC c1gbc4 = c1gbc3.LIZ;
        if (c1gbc4 == null) {
            c1gbc3.LIZ = c1gbc2;
        } else {
            C1GBC c1gbc5 = c1gbc4.LIZ;
            while (true) {
                c1gbc = c1gbc4;
                c1gbc4 = c1gbc5;
                if (c1gbc4 == null) {
                    break;
                } else {
                    c1gbc5 = c1gbc4.LIZ;
                }
            }
            c1gbc.LIZ = c1gbc2;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.pia.core.CompatEntry").getMethod("initialize", new Class[0]), null, new Object[0]);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            CatcherTrace.reportThrowable(e, "c.b.pi.co.se.env1", "<i", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
        }
        this.LIZIZ = System.currentTimeMillis();
    }
}
