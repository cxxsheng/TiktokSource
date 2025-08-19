package X;

import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Flj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320561Flj {
    public static void LIZ() {
        C0WAJ c0waj = C1566205xx.LIZ;
        if (!c0waj.LIZ) {
            c0waj.LIZIZ = new C0WAK() { // from class: X.0Wba
                @Override // X.C0WAK
                public final <T> T LIZ(Class<T> aClass) {
                    Intrinsics.checkNotNullParameter(aClass, "aClass");
                    return (T) ServiceManager.get().getService(aClass);
                }
            };
            c0waj.LIZ = true;
        }
        LivePluginSPIManager.LJFF.getClass();
        if (!LivePluginSPIManager.LIZJ) {
            LivePluginSPIManager.LIZLLL = new InterfaceC2320551Fli() { // from class: X.1FlZ
                @Override // X.InterfaceC2320551Fli
                public final boolean LIZ() {
                    Hive.INSTANCE.getClass();
                    return Hive.LIZJ("com.ss.android.live.broadcast");
                }

                @Override // X.InterfaceC2320551Fli
                public final C2320511Fle getPlugin() {
                    return new C2320511Fle(Hive.INSTANCE.getPlugin("com.ss.android.live.broadcast"));
                }

                @Override // X.InterfaceC2320551Fli
                public final boolean isPlugin() {
                    Hive.INSTANCE.getClass();
                    return Hive.LIZ().isPlugin();
                }

                @Override // X.InterfaceC2320551Fli
                public final C2320471Fla LIZIZ(Class aClass) {
                    Intrinsics.checkNotNullParameter(aClass, "aClass");
                    return new C2320471Fla(Hive.INSTANCE.loadService(aClass));
                }
            };
            LivePluginSPIManager.LIZJ = true;
        }
    }
}
