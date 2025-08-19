package X;

import com.bytedance.android.xferrari.network.retry.IRetryService;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0xXK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827070xXK {
    public final Map<String, IRetryService> LIZ;

    public C1827070xXK() {
        HashMap map = new HashMap();
        this.LIZ = map;
        map.put("av_video_api", new IRetryService() { // from class: X.0xXL
            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final long getBaseBackoffDuration() {
                return 5000L;
            }

            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final String getIdentifier() {
                return "av_video_api";
            }

            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final int getMaxRetryTimes() {
                return 5;
            }

            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final int getRetryReasons() {
                return 8;
            }

            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final int getVersion() {
                return 0;
            }

            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final boolean needDistinct() {
                return false;
            }
        });
        map.put("av_multi_video_api", new IRetryService() { // from class: X.0xXM
            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final long getBaseBackoffDuration() {
                return 5000L;
            }

            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final String getIdentifier() {
                return "av_multi_video_api";
            }

            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final int getMaxRetryTimes() {
                return 5;
            }

            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final int getRetryReasons() {
                return 8;
            }

            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final int getVersion() {
                return 0;
            }

            @Override // com.bytedance.android.xferrari.network.retry.IRetryService
            public final boolean needDistinct() {
                return false;
            }
        });
    }
}
