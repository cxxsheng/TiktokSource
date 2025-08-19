package X;

import android.content.Context;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXExperiment;
import com.bytedance.android.ec.hybrid.card.service.ECHybridServiceCenter;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.hybrid.card.service.IKitViewCacheService;
import com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593400N9b {
    public static final C593400N9b LIZ = new C593400N9b();
    public static final Map<String, SoftReference<InterfaceC584010Moe>> LIZIZ = new LinkedHashMap();
    public static final Object LIZJ = new Object();

    public static InterfaceC584010Moe LIZ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        synchronized (LIZJ) {
            Map<String, SoftReference<InterfaceC584010Moe>> map = LIZIZ;
            InterfaceC584010Moe interfaceC584010Moe = null;
            if (map.containsKey(pageName)) {
                SoftReference softReference = (SoftReference) ((LinkedHashMap) map).get(pageName);
                if (softReference != null) {
                    interfaceC584010Moe = (InterfaceC584010Moe) softReference.get();
                }
                return interfaceC584010Moe;
            }
            map.put(pageName, new SoftReference<>(new MallPreloadTaskManager()));
            SoftReference softReference2 = (SoftReference) ((LinkedHashMap) map).get(pageName);
            if (softReference2 != null) {
                interfaceC584010Moe = (InterfaceC584010Moe) softReference2.get();
            }
            return interfaceC584010Moe;
        }
    }

    public static void LIZIZ(Context context, String pageName) {
        if (ECLynxAnnieXService.LJ()) {
            synchronized (ECLynxAnnieXService.LJI) {
                for (Map.Entry entry : ECLynxAnnieXService.LJFF().entrySet()) {
                    for (String str : (Iterable) entry.getValue()) {
                        Lazy lazy = ECLynxAnnieXService.LIZ;
                        String strLJIIJ = ECLynxAnnieXService.LJIIJ((String) entry.getKey(), str);
                        ECLynxAnnieXCompat.LIZIZ(strLJIIJ);
                        ECLynxAnnieXCompat.LIZJ(strLJIIJ);
                    }
                }
                ECLynxAnnieXService.LJFF().clear();
                ((Set) ECLynxAnnieXService.LJ.getValue()).clear();
                ((LinkedHashMap) ECLynxAnnieXService.LJFF).clear();
            }
            Lazy lazy2 = ECLynxAnnieXCompat.LIZ;
            if (ECLynxAnnieXExperiment.LIZJ()) {
                ((ConcurrentHashMap) ECLynxAnnieXCompat.LJFF.getValue()).clear();
            }
            C0N18.LIZ.getClass();
            C0N18.LIZJ();
        } else {
            C0N18.LIZ.getClass();
            C0N18.LIZJ();
        }
        if (ECLynxAnnieXService.LIZLLL()) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            ECLynxAnnieXService.LIZIZ(ECLynxAnnieXService.LJI(context, pageName));
        } else {
            IKitViewCacheService iKitViewCacheService = (IKitViewCacheService) ECHybridServiceCenter.INSTANCE.getService(IKitViewCacheService.class);
            if (iKitViewCacheService == null) {
                return;
            }
            iKitViewCacheService.LIZIZ(context, pageName);
        }
    }
}
