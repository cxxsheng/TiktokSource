package X;

import android.util.SparseArray;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Random;

/* renamed from: X.12dB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19840212dB {
    public static final SparseArray<C19840312dC> LIZ;

    static {
        SparseArray<C19840312dC> sparseArray = new SparseArray<>();
        LIZ = sparseArray;
        sparseArray.put(1, new C19840312dC("livefreegift_v1.2", "https://lf1-xgcdn-tos.pstatp.com/obj/xigua-live/livefreegift_v1.2.zip", "live_freegift_resource"));
        sparseArray.put(2, new C19840312dC("livelottery_v1.1", "https://lf1-xgcdn-tos.pstatp.com/obj/xigua-live/livelottery_v1.1.zip", "live_lottery_resource"));
        sparseArray.put(3, new C19840312dC("fans_medal_v1.1", "https://sf1-ttcdn-tos.pstatp.com/obj/ttfe/xigua/live/fans_medal_v1.1.zip", "live_fans_medal_resouce"));
        sparseArray.put(4, new C19840312dC("liveredpacket_v1.2", "https://sf1-ttcdn-tos.pstatp.com/obj/ttfe/xigua/liveredpacket_v1.2.zip", "live_red_packet_resource"));
        String str = new String[]{"sf1-ttcdn-tos.pstatp.com", "sf3-ttcdn-tos.pstatp.com", "sf6-ttcdn-tos.pstatp.com"}[new Random().nextInt(3)];
        if (LiveFlavorUtils.isDouyin) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(str);
            sb.append("/obj/cmp-ecom-alliance/");
            sb.append("douyin_live_coupon_v1.1");
            sb.append(".zip");
            sparseArray.put(5, new C19840312dC("douyin_live_coupon_v1.1", StringBuilderCache.release(sb), "live_coupon_resource"));
        } else {
            sparseArray.put(5, new C19840312dC("live_coupon_v1.2", "https://sf1-ttcdn-tos.pstatp.com/obj/ttfe/xigua/live/live_coupon_v1.2.zip", "live_coupon_resource"));
        }
        sparseArray.put(6, new C19840312dC("live_coupon_v1.4", "http://sf1-ttcdn-tos.pstatp.com/obj/live-android/live_coupon_v1.4.zip", "live_new_coupon_resource"));
    }
}
