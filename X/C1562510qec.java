package X;

import com.bytedance.lynx.hybrid.resource.config.LoaderType;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.intercept.GlobalResourceInterceptor;
import com.bytedance.lynx.hybrid.resource.loader.AssetsLoader;
import com.bytedance.lynx.hybrid.resource.loader.CDNLoader;
import com.bytedance.lynx.hybrid.resource.loader.GeckoLoader;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.resource.pipeline.ResourceLoaderChain;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0qec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562510qec {
    public static final List<LoaderType> LIZ = CollectionsKt__CollectionsKt.mutableListOf(LoaderType.GECKO, LoaderType.BUILTIN, LoaderType.CDN);

    public static ResourceLoaderChain LIZ(C1562410qeS c1562410qeS, C1563240qfn c1563240qfn) {
        TaskConfig taskConfig = c1563240qfn.LIZIZ;
        ArrayList arrayList = new ArrayList();
        GlobalResourceInterceptor.INSTANCE.getClass();
        taskConfig.LIZ.getClass();
        arrayList.addAll(C1562400qeR.LIZ);
        ResourceInfo resourceInfo = c1563240qfn.LIZ;
        if (resourceInfo instanceof C1562850qfA) {
            if (resourceInfo != null) {
                if (((C1562850qfA) resourceInfo).LJIJ) {
                    arrayList.add(C1562420qeT.class);
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.lynx.hybrid.resource.RLResourceInfo");
            }
        }
        if (taskConfig.LIZ.LIZ.isEmpty()) {
            C1563270qfq c1563270qfq = taskConfig.LIZ;
            if (!c1563270qfq.LIZIZ) {
                c1563270qfq.LIZ = LIZ;
            }
        }
        Iterator<LoaderType> it = taskConfig.LIZ.LIZ.iterator();
        while (it.hasNext()) {
            int i = C1563100qfZ.LIZ[it.next().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        arrayList.add(CDNLoader.class);
                    }
                } else if (!taskConfig.getDisableAssetsLoader()) {
                    arrayList.add(AssetsLoader.class);
                }
            } else if (!taskConfig.getDisableOffline()) {
                arrayList.add(GeckoLoader.class);
            }
        }
        arrayList.addAll(C1562400qeR.LIZIZ);
        taskConfig.LIZ.getClass();
        taskConfig.LIZ.getClass();
        return new ResourceLoaderChain(arrayList, c1562410qeS);
    }
}
