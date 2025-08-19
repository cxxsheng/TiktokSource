package Y;

import X.C588010Mv6;
import X.C589700Mxp;
import X.C589820My1;
import android.content.Context;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.android.shopping.mall.feed.ECMallFeedLocalStorage;
import com.bytedance.android.shopping.mall.feed.ECMallFeedPreloadTask4AnnieX;
import com.bytedance.android.shopping.mall.feed.ECMallFeedPreloadTask4LynxCard;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;

/* loaded from: classes7.dex */
public class ACallableS8S1100000_14 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS8S1100000_14 aCallableS8S1100000_14) {
        if (ECLynxAnnieXService.LIZLLL()) {
            new ECMallFeedPreloadTask4AnnieX((Context) aCallableS8S1100000_14.l1, aCallableS8S1100000_14.s0).run();
        } else {
            new ECMallFeedPreloadTask4LynxCard((Context) aCallableS8S1100000_14.l1, aCallableS8S1100000_14.s0).run();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS8S1100000_14 aCallableS8S1100000_14) {
        String strLIZJ;
        String strLJIIJJI;
        HomePageDTO homePageDTO;
        HomePageBffDTO bff;
        ECHybridListDTO feed;
        BffBizInfo bizInfo;
        ECMallFeedLocalStorage eCMallFeedLocalStorage = (ECMallFeedLocalStorage) ((ECMallFeedComponent) aCallableS8S1100000_14.l1).L.getValue();
        String ecSceneId = null;
        if (eCMallFeedLocalStorage == null || (strLIZJ = eCMallFeedLocalStorage.LIZJ(aCallableS8S1100000_14.s0)) == null || (strLJIIJJI = C589700Mxp.LJIIJJI(strLIZJ)) == null || (homePageDTO = (HomePageDTO) GsonProtectorUtils.fromJson(new Gson(), strLJIIJJI, HomePageDTO.class)) == null || (bff = homePageDTO.getBff()) == null || (feed = bff.getFeed()) == null) {
            return null;
        }
        ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
        HomePageBffDTO bff2 = homePageDTO.getBff();
        if (bff2 != null && (bizInfo = bff2.getBizInfo()) != null) {
            ecSceneId = bizInfo.getEcSceneId();
        }
        C589820My1 c589820My1 = new C589820My1(1, ecSceneId, 62);
        companion.getClass();
        return new Pair(feed, new C588010Mv6(ECHybridListDTO.Companion.LIZLLL(feed, true, c589820My1), feed.getCursor(), feed.getHasMore(), System.currentTimeMillis()));
    }

    public ACallableS8S1100000_14(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
