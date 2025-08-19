package Y;

import X.C1418890muy;
import X.C1430760nE7;
import X.C1461700o21;
import X.C1461710o22;
import X.C1461720o23;
import X.C274780Aj3;
import X.C936910aNa;
import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rank.model.CurrentRankItem;
import com.bytedance.android.livesdk.rank.model.CurrentRankListResponse;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes25.dex */
public class AConsumerS74S0101000_30 implements Consumer {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS74S0101000_30 aConsumerS74S0101000_30, Object obj) {
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_bottom_comment_pannel_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_text", ((Function0) aConsumerS74S0101000_30.l0).invoke())), Room.class, C274780Aj3.class);
        Long l = C1418890muy.LIZ;
        C1418890muy.LIZIZ = aConsumerS74S0101000_30.i1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$1(AConsumerS74S0101000_30 aConsumerS74S0101000_30, Object obj) {
        int size;
        List<CurrentRankItem> list;
        Handler handler = (Handler) aConsumerS74S0101000_30.l0;
        int i = aConsumerS74S0101000_30.i1;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (handler != null) {
            ALogger.i("mini_game_live_audience", c1430760nE7.toString());
            Message messageObtainMessage = handler.obtainMessage(24);
            messageObtainMessage.obj = c1430760nE7;
            handler.sendMessage(messageObtainMessage);
            C1461710o22.LIZ().getClass();
            HashMap map = new HashMap();
            map.put("rank_type", Integer.valueOf(i));
            T t2 = c1430760nE7.data;
            if ((t2 instanceof CurrentRankListResponse) && (list = ((CurrentRankListResponse) t2).ranks) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            map.put("rank_numbers", Integer.valueOf(size));
            map.put("error_code", Integer.valueOf(c1430760nE7.statusCode));
            C936910aNa.LJII(C1461700o21.LIZ(C1461720o23.LIZ(i)), 0, map);
        }
    }

    public static final void accept$2(AConsumerS74S0101000_30 aConsumerS74S0101000_30, Object obj) {
        Handler handler = (Handler) aConsumerS74S0101000_30.l0;
        int i = aConsumerS74S0101000_30.i1;
        Throwable th = (Throwable) obj;
        if (handler != null) {
            ALogger.i("mini_game_live_audience", th.toString());
            Message messageObtainMessage = handler.obtainMessage(24);
            messageObtainMessage.obj = th;
            handler.sendMessage(messageObtainMessage);
            C1461710o22.LIZ().getClass();
            HashMap map = new HashMap();
            map.put("error_msg", th.getMessage());
            if (th instanceof ApiServerException) {
                map.put("error_code", Integer.valueOf(((ApiException) th).getErrorCode()));
            }
            if (i == 12) {
                map.put("rank_hour_info", -1);
            }
            C936910aNa.LJII(C1461700o21.LIZ(C1461720o23.LIZ(i)), 1, map);
            C936910aNa.LJII(C1461700o21.LIZIZ(C1461720o23.LIZ(i)), 1, map);
        }
    }

    public AConsumerS74S0101000_30(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
