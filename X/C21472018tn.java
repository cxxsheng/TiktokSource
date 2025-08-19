package X;

import android.text.TextUtils;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.IResourcePreloadListener;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import java.util.Collections;
import java.util.List;

/* renamed from: X.18tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21472018tn {
    public static void LIZIZ(BaseAd baseAd) {
        if (baseAd != null && !TextUtils.isEmpty(baseAd.getMicroAppUrl())) {
            LIZ(baseAd, Collections.singletonList(baseAd.getMicroAppUrl()), "type_micro");
        }
    }

    public static void LIZ(BaseAd baseAd, List list, String str) {
        IResourcePreloadListener iResourcePreloadListener = (IResourcePreloadListener) BDAServiceManager.getService(IResourcePreloadListener.class);
        if (iResourcePreloadListener == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" preload error, IResourcePreloadListener is null");
            ExcitingSdkMonitorUtils.monitorSDKCallbackError(StringBuilderCache.release(sb), baseAd);
            return;
        }
        if (iResourcePreloadListener instanceof AbstractC21472118to) {
            ((AbstractC21472118to) iResourcePreloadListener).LIZ();
        } else {
            iResourcePreloadListener.preload(str, list);
        }
    }
}
