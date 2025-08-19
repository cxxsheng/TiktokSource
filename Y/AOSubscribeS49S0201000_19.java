package Y;

import X.C0G5W;
import X.C1006140cBF;
import X.C16EP;
import X.C810580VkD;
import android.text.TextUtils;
import androidx.core.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public class AOSubscribeS49S0201000_19 implements ObservableOnSubscribe {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C810580VkD> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$0(AOSubscribeS49S0201000_19 aOSubscribeS49S0201000_19, ObservableEmitter emitter) {
        String strLJIIJJI;
        String str;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            int iLIZ = C16EP.LIZ("homepage_fresh");
            if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                strLJIIJJI = C1006140cBF.LIZJ();
                str = "getCurrentCityCode(...)";
            } else {
                strLJIIJJI = C1006140cBF.LJIIJJI();
                str = "getSelectCityCode(...)";
            }
            Intrinsics.checkNotNullExpressionValue(strLJIIJJI, str);
            String strLIZ = C0G5W.LIZ((Aweme) aOSubscribeS49S0201000_19.l1, ((C0G5W) aOSubscribeS49S0201000_19.l0).LIZ);
            Pair pairLIZLLL = FeedActionApi.LIZLLL(aOSubscribeS49S0201000_19.i2, iLIZ, ((Aweme) aOSubscribeS49S0201000_19.l1).getAid(), strLJIIJJI, strLIZ);
            F f = pairLIZLLL.first;
            Intrinsics.checkNotNull(f);
            S s = pairLIZLLL.second;
            Intrinsics.checkNotNull(s);
            emitter.onNext(new C810580VkD((String) f, ((Number) s).intValue()));
            emitter.onComplete();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.vh.NearbyDualFeedRepository$diggItem$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            emitter.onError(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$1(AOSubscribeS49S0201000_19 aOSubscribeS49S0201000_19, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            String aid = ((Aweme) aOSubscribeS49S0201000_19.l0).getAid();
            if (aid == null) {
                aid = "";
            }
            Pair pairLIZJ = FeedActionApi.LIZJ(aOSubscribeS49S0201000_19.i2, -1, aid, (String) ((Ref.ObjectRef) aOSubscribeS49S0201000_19.l1).element);
            F f = pairLIZJ.first;
            Intrinsics.checkNotNull(f);
            S s = pairLIZJ.second;
            Intrinsics.checkNotNull(s);
            emitter.onNext(new C810580VkD((String) f, ((Number) s).intValue()));
            emitter.onComplete();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.des21.q.pre.ClickDescFeedLayerMaskNickNameAndBlankPresenter$doDigg$dispose$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            emitter.onError(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$2(AOSubscribeS49S0201000_19 aOSubscribeS49S0201000_19, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            Pair pairLIZJ = FeedActionApi.LIZJ(aOSubscribeS49S0201000_19.i2, -1, ((Aweme) aOSubscribeS49S0201000_19.l0).getAid(), (String) ((Ref.ObjectRef) aOSubscribeS49S0201000_19.l1).element);
            F f = pairLIZJ.first;
            Intrinsics.checkNotNull(f);
            S s = pairLIZJ.second;
            Intrinsics.checkNotNull(s);
            emitter.onNext(new C810580VkD((String) f, ((Number) s).intValue()));
            emitter.onComplete();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.des6.rel6.hol.RelatedRecDiggPresenter$doDigg$dispose$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            emitter.onError(e);
        }
    }

    public AOSubscribeS49S0201000_19(Aweme aweme, Ref.ObjectRef objectRef, int i) {
        this.$t = i;
        this.l0 = aweme;
        this.i2 = 1;
        this.l1 = objectRef;
    }

    public AOSubscribeS49S0201000_19(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
