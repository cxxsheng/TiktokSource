package X;

import android.net.Uri;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.plugins.HtmlPlugin;
import com.bytedance.pia.core.plugins.ManifestPlugin;
import com.bytedance.pia.core.plugins.RenderingPlugin;
import com.bytedance.pia.core.setting.Config;
import com.bytedance.pia.core.setting.Settings;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;

/* renamed from: X.1GAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332101GAj implements InterfaceC530001vD {
    public static final Map<String, C2332391GBm> LIZ = new HashMap();

    @Override // X.InterfaceC530001vD
    public final C1FSD LIZIZ(String str, String str2, Map map, C529401v7 c529401v7, C529801vB c529801vB) {
        return LIZ(str, str2, map, c529401v7, c529801vB);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1G1I] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1G1H] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.1FSD] */
    @Override // X.InterfaceC530001vD
    public final C1FSD LIZ(String str, String str2, Map map, final InterfaceC1508420pFN interfaceC1508420pFN, final InterfaceC1508420pFN interfaceC1508420pFN2) {
        Lazy<Settings> lazy = Settings.LJJIII;
        if (!C19869612hv.LIZ().LJII()) {
            interfaceC1508420pFN2.accept(new PiaMethod.SettingDisableError());
            return null;
        }
        if (str == null) {
            interfaceC1508420pFN2.accept(new PiaMethod.SettingDisableError());
            return null;
        }
        Config configLIZIZ = Config.LIZIZ(Uri.parse(str));
        if (configLIZIZ != null && configLIZIZ.LJII()) {
            C2332121GAl.LIZ.getClass();
            C2332391GBm c2332391GBmLIZ = C2332181GAr.LIZ(str, str2, null, configLIZIZ, false);
            if (c2332391GBmLIZ == null) {
                interfaceC1508420pFN2.accept(new PiaMethod.Error("Create runtime error!"));
                return null;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final String string = c2332391GBmLIZ.toString();
            ((HashMap) LIZ).put(string, c2332391GBmLIZ);
            final ?? r4 = new C1FSC() { // from class: X.1FSD
                @Override // X.C1FSC
                public final void release() {
                    C1FSB c1fsb;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    String str3 = string;
                    if (atomicBoolean2.compareAndSet(false, true) && (c1fsb = (C1FSB) ((HashMap) C2332101GAj.LIZ).remove(str3)) != null) {
                        c1fsb.release();
                    }
                }
            };
            ?? r3 = new InterfaceC1508420pFN() { // from class: X.1G1H
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj) {
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    C1FSC c1fsc = r4;
                    InterfaceC1508420pFN interfaceC1508420pFN3 = interfaceC1508420pFN;
                    if (atomicBoolean2.compareAndSet(false, true)) {
                        c1fsc.release();
                        if (interfaceC1508420pFN3 != null) {
                            interfaceC1508420pFN3.accept(obj);
                        }
                    }
                }
            };
            ?? r2 = new InterfaceC1508420pFN() { // from class: X.1G1I
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj) {
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    C1FSC c1fsc = r4;
                    InterfaceC1508420pFN interfaceC1508420pFN3 = interfaceC1508420pFN2;
                    if (atomicBoolean2.compareAndSet(false, true)) {
                        c1fsc.release();
                        if (interfaceC1508420pFN3 != null) {
                            interfaceC1508420pFN3.accept(obj);
                        }
                    }
                }
            };
            c2332391GBmLIZ.LJIIIIZZ(HtmlPlugin.class, null);
            c2332391GBmLIZ.LJIIIIZZ(ManifestPlugin.class, null);
            c2332391GBmLIZ.LJIIIIZZ(RenderingPlugin.class, new C2332061GAf(map, r3, r2));
            c2332391GBmLIZ.LJII();
            return r4;
        }
        interfaceC1508420pFN2.accept(new PiaMethod.SettingDisableError());
        return null;
    }
}
