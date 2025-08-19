package X;

import com.ss.android.ugc.aweme.feed.feature.provider.PitayaFeatureProvider;
import com.ss.android.ugc.aweme.feed.service.IFeatureProviderService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.030C, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030C {
    public static final C030C LIZ = new C030C();
    public static final ConcurrentHashMap<String, C030Z> LIZIZ = new ConcurrentHashMap<>();

    static {
        IFeatureProviderService.LIZ.getClass();
        Set<IFeatureProviderService> value = IFeatureProviderService.Companion.LIZIZ.getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (!(obj instanceof PitayaFeatureProvider)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                for (C030B c030b : ((IFeatureProviderService) it.next()).LIZ()) {
                    ConcurrentHashMap<String, C030Z> concurrentHashMap = LIZIZ;
                    String str = c030b.LIZ;
                    concurrentHashMap.put(str, new C030Z(str, c030b.LIZIZ));
                }
            }
        }
    }

    public final void LIZ(String name, InterfaceC803402yD provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!StringsKt__StringsKt.isBlank(name)) {
            ConcurrentHashMap<String, C030Z> concurrentHashMap = LIZIZ;
            if (!concurrentHashMap.containsKey(name)) {
                concurrentHashMap.put(name, new C030Z(name, provider));
            }
        }
    }
}
