package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.danmaku.DanGlobalInit;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuConfigInit;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848010X8i {
    public static DanmakuConfig LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return DanmakuConfig.LJIILLIIL.get(key);
    }

    public static DanmakuConfig LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, DanmakuConfig> map = DanmakuConfig.LJIILLIIL;
        DanmakuConfig danmakuConfig = map.get(key);
        if (danmakuConfig != null) {
            return danmakuConfig;
        }
        synchronized (map) {
            DanmakuConfig danmakuConfig2 = map.get(key);
            if (danmakuConfig2 != null) {
                return danmakuConfig2;
            }
            DanGlobalInit danGlobalInit = DanGlobalInit.LIZ;
            return LIZ(key, DanGlobalInit.LIZIZ);
        }
    }

    public static DanmakuConfig LIZ(String str, boolean z) {
        DanmakuConfig danmakuConfig = new DanmakuConfig(str);
        if (z) {
            ServiceManager.get();
            Set<IDanmakuConfigInit> setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit = MonsterSingleTon.com_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit(false);
            if (setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit != null) {
                for (IDanmakuConfigInit iDanmakuConfigInit : setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit) {
                    if (Intrinsics.areEqual(iDanmakuConfigInit.LIZ(), str)) {
                        iDanmakuConfigInit.LIZLLL(danmakuConfig);
                    }
                }
            }
        }
        DanmakuConfig.LJIILLIIL.put(str, danmakuConfig);
        return danmakuConfig;
    }
}
