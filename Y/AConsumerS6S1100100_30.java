package Y;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.provideservices.LiveServiceApiImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;

/* loaded from: classes25.dex */
public class AConsumerS6S1100100_30 implements Consumer {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS6S1100100_30 aConsumerS6S1100100_30, Object obj) {
        LiveServiceApiImpl liveServiceApiImpl = (LiveServiceApiImpl) aConsumerS6S1100100_30.l1;
        long j = aConsumerS6S1100100_30.j2;
        String str = aConsumerS6S1100100_30.s0;
        liveServiceApiImpl.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gen_create_room_topic request success");
        sb.append(System.currentTimeMillis());
        ALogger.i("LiveServiceApiImpl", StringBuilderCache.release(sb));
        LiveServiceApiImpl.LIZIZ(j, str, ProfileManager.VERSION);
    }

    public static final void accept$1(AConsumerS6S1100100_30 aConsumerS6S1100100_30, Object obj) {
        LiveServiceApiImpl liveServiceApiImpl = (LiveServiceApiImpl) aConsumerS6S1100100_30.l1;
        long j = aConsumerS6S1100100_30.j2;
        String str = aConsumerS6S1100100_30.s0;
        liveServiceApiImpl.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gen_create_room_topic request failed");
        sb.append(System.currentTimeMillis());
        ALogger.i("LiveServiceApiImpl", StringBuilderCache.release(sb));
        LiveServiceApiImpl.LIZIZ(j, str, "0");
    }

    public AConsumerS6S1100100_30(LiveServiceApiImpl liveServiceApiImpl, long j, String str, int i) {
        this.$t = i;
        this.l1 = liveServiceApiImpl;
        this.j2 = j;
        this.s0 = str;
    }
}
