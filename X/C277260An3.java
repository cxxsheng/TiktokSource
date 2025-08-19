package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.config.MultiSceneInnerDrawPreloadConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.LiveInflateUtil;
import com.bytedance.android.livesdkapi.util.ILivePreInflateService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0An3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277260An3 {
    public static final int LIZ = new SSettingKey<Integer>() { // from class: X.04UU
    }.getValue().intValue();

    public static void LIZ() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness == null) {
            return;
        }
        Lazy lazy = LiveInflateUtil.LIZ;
        ArrayList arrayList = new ArrayList();
        List<InterfaceC277280An5> allNitaInfos = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAllNitaInfos(false);
        Intrinsics.checkNotNullExpressionValue(allNitaInfos, "getAllNitaInfos(...)");
        arrayList.addAll(allNitaInfos);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iHostBusiness.clearPreloadViews(((InterfaceC277280An5) it.next()).getTag(), null);
        }
    }

    public static void LIZIZ(int i, Set<String> set, Context context, boolean z) {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (context instanceof Activity) && set != null) {
            int hostActivityTheme = ((ILivePreInflateService) ServiceManager.getService(ILivePreInflateService.class)).getHostActivityTheme("LivePlayActivity");
            Lazy lazy = LiveInflateUtil.LIZ;
            ArrayList arrayList = new ArrayList();
            List<InterfaceC277280An5> nitaInfosByScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getNitaInfosByScene(i, set, false, z);
            Intrinsics.checkNotNullExpressionValue(nitaInfosByScene, "getNitaInfosByScene(...)");
            arrayList.addAll(nitaInfosByScene);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC277280An5 interfaceC277280An5 = (InterfaceC277280An5) it.next();
                int iCachedViewCount = iHostBusiness.cachedViewCount(interfaceC277280An5.getTag(), interfaceC277280An5.getResId(), null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("try pre load nita, tag ");
                sb.append(interfaceC277280An5.getTag());
                sb.append(" layout ");
                sb.append(interfaceC277280An5.getResId());
                sb.append(" size already ");
                sb.append(iCachedViewCount);
                ALogger.i("cacheCount", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[Nita] preAsyncInflateXml, try pre load nita, tag ");
                sb2.append(interfaceC277280An5.getTag());
                sb2.append(" layout ");
                sb2.append(interfaceC277280An5.getResId());
                sb2.append(" size already ");
                sb2.append(iCachedViewCount);
                C668270Q3a.LIZ("VerticalInflateUtils", StringBuilderCache.release(sb2));
                if (MultiSceneInnerDrawPreloadConfig.INSTANCE.isInnerDrawPreload()) {
                    if (iCachedViewCount < LIZ) {
                        iHostBusiness.commitPreloadLiveLayoutsWithoutActivity(interfaceC277280An5.getResId(), interfaceC277280An5.getTag(), interfaceC277280An5.getCount(), context, hostActivityTheme, null);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("should not pre load nita, tag ");
                        sb3.append(interfaceC277280An5.getTag());
                        sb3.append(" layout ");
                        sb3.append(interfaceC277280An5.getResId());
                        sb3.append(" size already ");
                        sb3.append(iCachedViewCount);
                        ALogger.e("cacheCount", StringBuilderCache.release(sb3));
                    }
                } else {
                    iHostBusiness.commitPreloadLiveLayoutsWithoutActivity(interfaceC277280An5.getResId(), interfaceC277280An5.getTag(), interfaceC277280An5.getCount(), context, hostActivityTheme, null);
                }
            }
        }
    }
}
