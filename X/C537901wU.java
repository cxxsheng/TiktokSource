package X;

import com.GlobalProxyLancet;
import com.bytedance.highperformanceview.fps.unify.FpsConfig;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01wU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C537901wU {
    public static final /* synthetic */ int LIZIZ = 0;
    public final String LIZ;

    public C537901wU(String str) {
        this.LIZ = str;
    }

    public final void LIZ(final FpsConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LIZ.length() == 0) {
            return;
        }
        final String group = this.LIZ;
        Intrinsics.checkNotNullParameter(group, "group");
        ConcurrentHashMap<String, FpsConfig> concurrentHashMap = C538101wW.LIZ;
        if (config != concurrentHashMap.get(group)) {
            concurrentHashMap.put(group, config);
            Runnable runnable = new Runnable() { // from class: X.01wV
                @Override // java.lang.Runnable
                public final void run() {
                    String group2 = group;
                    FpsConfig config2 = config;
                    Intrinsics.checkNotNullParameter(group2, "$group");
                    Intrinsics.checkNotNullParameter(config2, "$config");
                    Set set = (Set) ((LinkedHashMap) C538101wW.LIZIZ).get(group2);
                    if (set != null) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC538201wX) it.next()).LIZ(config2);
                        }
                    }
                }
            };
            if (C538301wY.LIZIZ == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ThreadUtils_postOnMainThread_sMainHandler");
                C538301wY.LIZIZ = transmitHandler;
            }
            C538301wY.LIZIZ.post(runnable);
        }
    }
}
