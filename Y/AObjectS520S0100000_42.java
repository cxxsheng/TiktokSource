package Y;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.utils.TradeDouDurationManager;
import com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog;
import io.reactivex.ObservableEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes38.dex */
public class AObjectS520S0100000_42 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$0(AObjectS520S0100000_42 aObjectS520S0100000_42) {
        return Boolean.valueOf(((CommonQrShareDialog) aObjectS520S0100000_42.l0).isLiveShareType());
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS520S0100000_42 aObjectS520S0100000_42) {
        ObservableEmitter observableEmitter = (ObservableEmitter) aObjectS520S0100000_42.l0;
        Unit unit = Unit.INSTANCE;
        observableEmitter.onNext(unit);
        observableEmitter.onComplete();
        return unit;
    }

    public static final Object invoke$2(AObjectS520S0100000_42 aObjectS520S0100000_42) {
        ObservableEmitter observableEmitter = (ObservableEmitter) aObjectS520S0100000_42.l0;
        Unit unit = Unit.INSTANCE;
        observableEmitter.onNext(unit);
        observableEmitter.onComplete();
        return unit;
    }

    public static final Object invoke$3(AObjectS520S0100000_42 aObjectS520S0100000_42) {
        String aid;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS520S0100000_42.l0;
        if (videoItemParams != null && videoItemParams.getEventType() != null) {
            if (TextUtils.equals(videoItemParams.getEventType(), "dou_discount_video_page") || TextUtils.equals(videoItemParams.getEventType(), "poi_video")) {
                Aweme aweme = videoItemParams.getAweme();
                String str = TradeDouDurationManager.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = "";
                }
                TradeDouDurationManager.LIZ = aid;
                TradeDouDurationManager.LJIIL.LIZ(3);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object invoke$4(AObjectS520S0100000_42 aObjectS520S0100000_42) {
        String aid;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS520S0100000_42.l0;
        if (videoItemParams != null && videoItemParams.getEventType() != null) {
            if (TextUtils.equals(videoItemParams.getEventType(), "dou_discount_video_page") || TextUtils.equals(videoItemParams.getEventType(), "poi_video")) {
                Aweme aweme = videoItemParams.getAweme();
                String str = TradeDouDurationManager.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = "";
                }
                TradeDouDurationManager.LIZ = aid;
                TradeDouDurationManager.LJIIL.LIZ(3);
                return null;
            }
            return null;
        }
        return null;
    }

    public AObjectS520S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
