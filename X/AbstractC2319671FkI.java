package X;

import com.GlobalProxyLancet;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginDeclare;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.plugin.PluginDeclareImpl;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginServiceImpl;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2319671FkI implements IPluginService {
    public final IPluginDeclare LIZ;

    public AbstractC2319671FkI() {
        IPluginDeclare iPluginDeclareLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginDeclare.class, false);
        if (serviceFromMap != null) {
            iPluginDeclareLIZJ = (IPluginDeclare) serviceFromMap;
        } else {
            iPluginDeclareLIZJ = PluginDeclareImpl.LIZJ();
        }
        this.LIZ = iPluginDeclareLIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService
    public final boolean isPlugin() {
        return C2214051BeK.LIZ(IaC.INSTANCE).LIZ().contains("com.ss.android.live.broadcast");
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService
    public final List<String> LJI(String pckName) {
        Intrinsics.checkNotNullParameter(pckName, "pckName");
        return C2214051BeK.LIZ(IaC.INSTANCE).LIZIZ(pckName);
    }

    public static String LJIIIIZZ(String soName) {
        Intrinsics.checkNotNullParameter(soName, "soName");
        HashMap<String, String> map = C446201hh.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lib");
        sb.append(soName);
        sb.append(".so");
        return map.get(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService
    public final boolean LIZJ(String soName) {
        Intrinsics.checkNotNullParameter(soName, "soName");
        Map<String, List<String>> map = C446201hh.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lib");
        sb.append(soName);
        sb.append(".so");
        List list = (List) ((HashMap) map).get(StringBuilderCache.release(sb));
        if (list == null) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((MiraPluginServiceImpl) this).LIZLLL((String) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService
    public final boolean LJ(String soName) {
        List list;
        Intrinsics.checkNotNullParameter(soName, "soName");
        if (C2213251Bd2.LIZIZ(soName) && (list = (List) ((HashMap) C446201hh.LIZIZ).get(soName)) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((MiraPluginServiceImpl) this).LIZLLL((String) it.next())) {
                    return false;
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(soName);
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService
    public <T> T LJFF(Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        String strLIZ = C2213251Bd2.LIZ(clz);
        if (strLIZ != null && !C2319651FkG.LJFF(strLIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("plugin:");
            sb.append(strLIZ);
            sb.append(" is not ready, so can't get spi:");
            sb.append(clz.getName());
            PluginLogger.e("spi_getServiceOrNull", StringBuilderCache.release(sb));
            return null;
        }
        T t2 = (T) ServiceManager.get().getServiceForReal(clz);
        if (t2 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("plugin:");
            sb2.append(strLIZ);
            sb2.append(" is ready, but can't get spi:");
            sb2.append(clz.getName());
            PluginLogger.e("spi_getServiceOrNull", StringBuilderCache.release(sb2));
        }
        return t2;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService
    public final C2319051FjI LIZIZ(String pluginPackageName, String str) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        C2319051FjI c2319051FjI = new C2319051FjI(pluginPackageName);
        if (str != null) {
            this.LIZ.LIZIZ(pluginPackageName, c2319051FjI, str);
        }
        return c2319051FjI;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService
    public final C2320431FlW LIZ(Class clz, String str) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        String targetPackageName = C2213251Bd2.LIZ(clz);
        if (targetPackageName == null) {
            targetPackageName = AppContextManager.INSTANCE.getApplicationContext().getPackageName();
        }
        Hive hive = Hive.INSTANCE;
        Intrinsics.checkNotNull(targetPackageName);
        hive.getClass();
        Intrinsics.checkNotNullParameter(targetPackageName, "targetPackageName");
        return new C2320431FlW(clz, Hive.LIZ().LIZIZ(targetPackageName, str));
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService
    public final C2319051FjI loadLibrary(final String soName, String str) {
        Intrinsics.checkNotNullParameter(soName, "soName");
        String strLJIIIIZZ = LJIIIIZZ(soName);
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = AppContextManager.INSTANCE.getApplicationContext().getPackageName();
        }
        Intrinsics.checkNotNull(strLJIIIIZZ);
        C2319051FjI c2319051FjILIZIZ = LIZIZ(strLJIIIIZZ, str);
        c2319051FjILIZIZ.addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.1F8E
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(soName);
            }
        });
        return c2319051FjILIZIZ;
    }
}
