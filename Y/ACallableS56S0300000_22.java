package Y;

import X.C878680YSh;
import X.InterfaceC914670Zni;
import Y.ACallableS117S0200000_22;
import android.content.Context;
import android.graphics.Bitmap;
import bolts.Task;
import com.bytedance.android.live.room.share.summersinging.GroupPhotoShareLayoutViewHolder;
import com.bytedance.android.livesdk.share.PosterUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.ss.android.ugc.aweme.ad.feed.bottombar.clientAI.SmartWordsServiceImpl;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.xtab.newtab.preload.viewholder.AbsLiveTabViewHolderPreloadProvider;
import io.reactivex.internal.observers.LambdaObserver;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ACallableS56S0300000_22 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS56S0300000_22 aCallableS56S0300000_22) {
        return PosterUtils.saveImg((Context) aCallableS56S0300000_22.l0, (Bitmap) aCallableS56S0300000_22.l1, ((GroupPhotoShareLayoutViewHolder) aCallableS56S0300000_22.l2).LIZ.getCapturePhotoNamePrefix());
    }

    public static final Object call$2(ACallableS56S0300000_22 aCallableS56S0300000_22) {
        ((Function0) aCallableS56S0300000_22.l0).invoke();
        return Boolean.valueOf(((AbsLiveTabViewHolderPreloadProvider) aCallableS56S0300000_22.l1).b.remove((LambdaObserver) aCallableS56S0300000_22.l2));
    }

    public static final Object call$1(ACallableS56S0300000_22 aCallableS56S0300000_22) {
        ((SmartWordsServiceImpl) aCallableS56S0300000_22.l0).LIZ = Long.valueOf(System.currentTimeMillis());
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_ad_feed_search_bar_");
        sb.append(((AwemeRawAd) aCallableS56S0300000_22.l1).getCreativeIdStr());
        String strRelease = StringBuilderCache.release(sb);
        final SmartWordsServiceImpl smartWordsServiceImpl = (SmartWordsServiceImpl) aCallableS56S0300000_22.l0;
        final AwemeRawAd awemeRawAd = (AwemeRawAd) aCallableS56S0300000_22.l1;
        final InterfaceC914670Zni interfaceC914670Zni = (InterfaceC914670Zni) aCallableS56S0300000_22.l2;
        core.registerMessageHandler(strRelease, new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.ad.feed.bottombar.clientAI.SmartWordsServiceImpl$registPitayaMsg$1$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                long jCurrentTimeMillis;
                Intrinsics.checkNotNullParameter(message, "message");
                Long l = smartWordsServiceImpl.LIZ;
                if (l != null) {
                    jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                } else {
                    jCurrentTimeMillis = 0;
                }
                if (jCurrentTimeMillis / 1000 > ((Number) SmartWordsDelayTime.LIZ.getValue()).intValue()) {
                    C878680YSh.LIZ(awemeRawAd, "run_package_success", "0", "", message);
                    Task.call(new ACallableS117S0200000_22(interfaceC914670Zni, message, 6), Task.UI_THREAD_EXECUTOR);
                }
                return new JSONObject();
            }
        });
        return Unit.INSTANCE;
    }

    public ACallableS56S0300000_22(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
