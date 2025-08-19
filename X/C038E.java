package X;

import Y.AComparatorS55S0000000_1;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038E, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C038E {
    public static final /* synthetic */ C038E LIZ = new C038E();

    public static void LIZ(C2PreloadType preloadType, Map paramsMap) {
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_c2page_api_IC2LaunchPreloadTask = MonsterSingleTon.com_ss_android_ugc_aweme_c2page_api_IC2LaunchPreloadTask(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_ss_android_ugc_aweme_c2page_api_IC2LaunchPreloadTask, "ServiceManager.get().getServices(T::class.java)");
        for (IC2LaunchPreloadTask iC2LaunchPreloadTask : CollectionsKt___CollectionsKt.sortedWith(setCom_ss_android_ugc_aweme_c2page_api_IC2LaunchPreloadTask, new AComparatorS55S0000000_1(10))) {
            if (iC2LaunchPreloadTask.LIZIZ(preloadType, paramsMap)) {
                iC2LaunchPreloadTask.LIZ(paramsMap);
            }
        }
    }
}
