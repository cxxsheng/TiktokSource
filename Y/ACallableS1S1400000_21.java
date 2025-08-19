package Y;

import X.C0YR2;
import X.C861680XkR;
import X.C892790YtW;
import X.C895320Yxb;
import android.os.Handler;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayMobEvent;
import com.ss.android.ugc.aweme.search.dynamic.business.monitor.PerfMonitorAbility;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.settings.EcSearchResultCostOptV3;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ACallableS1S1400000_21 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, org.json.JSONObject] */
    public static final Object call$1(ACallableS1S1400000_21 aCallableS1S1400000_21) {
        if (((C895320Yxb) EcSearchResultCostOptV3.LIZIZ.getValue()).LIZIZ()) {
            ((Ref.ObjectRef) aCallableS1S1400000_21.l1).element = ((PerfMonitorAbility) aCallableS1S1400000_21.l2).LJJIL(aCallableS1S1400000_21.s0, (JSONObject) aCallableS1S1400000_21.l3, (JSONObject) aCallableS1S1400000_21.l4);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_lynx_card_load_duration", (JSONObject) ((Ref.ObjectRef) aCallableS1S1400000_21.l1).element, "com.ss.android.ugc.aweme.search.dynamic.business.monitor.PerfMonitorAbility", "com.ss.android.ugc.aweme.search.dynamic.business.monitor.PerfMonitorAbility$report$1$1", "call", "()V", "0");
        if (C892790YtW.LIZ()) {
            Handler handlerLJII = SearchTool.LJII();
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aCallableS1S1400000_21.l1;
            final PerfMonitorAbility perfMonitorAbility = (PerfMonitorAbility) aCallableS1S1400000_21.l2;
            handlerLJII.post(new Runnable() { // from class: X.0YxP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    JSONObject jSONObject = objectRef.element;
                    Intrinsics.checkNotNull(jSONObject);
                    JSONObject jSONObject2 = jSONObject;
                    DynamicCardContext dynamicCardContextLJIIJJI = perfMonitorAbility.LJIIJJI();
                    if (dynamicCardContextLJIIJJI != null) {
                        numValueOf = Integer.valueOf(dynamicCardContextLJIIJJI.LIZLLL());
                    } else {
                        numValueOf = null;
                    }
                    EventBusWrapper.post(new C894860Ywr(jSONObject2, numValueOf, "card_load_duration"));
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS1S1400000_21 aCallableS1S1400000_21) {
        Integer numValueOf;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String strInvoke;
        String str6;
        String strInvoke2;
        Integer num;
        String str7;
        Map<String, String> mapEmptyMap;
        long currentPosition;
        String string;
        IPlayerManager iPlayerManager;
        String creativeIdStr;
        String logExtra;
        Function1<? super Aweme, String> function1;
        Function1<? super Aweme, String> function12;
        VideoPlayMobEvent videoPlayMobEvent = new VideoPlayMobEvent((ItemMobParam) aCallableS1S1400000_21.l1);
        ItemMobParam itemMobParam = (ItemMobParam) aCallableS1S1400000_21.l1;
        String creativeIdStr2 = null;
        if (itemMobParam != null) {
            numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        videoPlayMobEvent.LJJJJZI(numValueOf);
        ItemMobParam itemMobParam2 = (ItemMobParam) aCallableS1S1400000_21.l1;
        if (itemMobParam2 != null) {
            str = itemMobParam2.LJII;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = aCallableS1S1400000_21.s0;
        } else {
            ItemMobParam itemMobParam3 = (ItemMobParam) aCallableS1S1400000_21.l1;
            if (itemMobParam3 != null) {
                str2 = itemMobParam3.LJII;
            } else {
                str2 = null;
            }
            Intrinsics.checkNotNull(str2);
        }
        videoPlayMobEvent.LIZJ = str2;
        ItemMobParam itemMobParam4 = (ItemMobParam) aCallableS1S1400000_21.l1;
        if (itemMobParam4 != null) {
            str3 = itemMobParam4.LJIJJ;
        } else {
            str3 = null;
        }
        videoPlayMobEvent.LJJLIIIJJIZ = str3;
        videoPlayMobEvent.LJJJJJ((Aweme) aCallableS1S1400000_21.l2);
        ItemMobParam itemMobParam5 = (ItemMobParam) aCallableS1S1400000_21.l1;
        if (itemMobParam5 != null) {
            str4 = itemMobParam5.LJFF;
        } else {
            str4 = null;
        }
        videoPlayMobEvent.LJJLIIIJLLLLLLLZ = str4;
        videoPlayMobEvent.LJJLIIJ = 0;
        if (itemMobParam5 != null) {
            str5 = itemMobParam5.LJIILJJIL;
        } else {
            str5 = null;
        }
        videoPlayMobEvent.LJJIJL = str5;
        if (itemMobParam5 != null && (function12 = itemMobParam5.LJJIFFI) != null) {
            strInvoke = function12.invoke((Aweme) aCallableS1S1400000_21.l2);
        } else {
            strInvoke = null;
        }
        videoPlayMobEvent.LJJIJIIJIL = strInvoke;
        ItemMobParam itemMobParam6 = (ItemMobParam) aCallableS1S1400000_21.l1;
        if (itemMobParam6 != null) {
            str6 = itemMobParam6.LJIIL;
        } else {
            str6 = null;
        }
        videoPlayMobEvent.LJJIL = str6;
        if (itemMobParam6 != null && (function1 = itemMobParam6.LJIL) != null) {
            strInvoke2 = function1.invoke((Aweme) aCallableS1S1400000_21.l2);
        } else {
            strInvoke2 = null;
        }
        videoPlayMobEvent.LJJIIZI = strInvoke2;
        SearchVideoDataProvider searchVideoDataProvider = ((SearchVideoMob) aCallableS1S1400000_21.l3).a;
        if (searchVideoDataProvider != null) {
            num = searchVideoDataProvider.B;
        } else {
            num = null;
        }
        videoPlayMobEvent.LLJI = String.valueOf(num);
        ItemMobParam itemMobParam7 = (ItemMobParam) aCallableS1S1400000_21.l1;
        if (itemMobParam7 != null) {
            str7 = itemMobParam7.LJJ;
        } else {
            str7 = null;
        }
        videoPlayMobEvent.LJJIJIIJI = str7;
        if (itemMobParam7 == null || (mapEmptyMap = itemMobParam7.LJJIIJZLJL) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        videoPlayMobEvent.appendExtraParams(mapEmptyMap);
        videoPlayMobEvent.appendExtraParams(C0YR2.LIZLLL((Aweme) aCallableS1S1400000_21.l2, "video_play", aCallableS1S1400000_21.s0));
        videoPlayMobEvent.LJIIIZ((Map) aCallableS1S1400000_21.l4);
        Aweme aweme = (Aweme) aCallableS1S1400000_21.l2;
        SearchVideoMob searchVideoMob = (SearchVideoMob) aCallableS1S1400000_21.l3;
        if (aweme.isAd() && C861680XkR.LIZ()) {
            videoPlayMobEvent.LIZLLL("is_fullscreen", "0");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            videoPlayMobEvent.LIZLLL("search_result_id", creativeIdStr);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                logExtra = awemeRawAdLIZIZ2.getLogExtra();
            } else {
                logExtra = null;
            }
            videoPlayMobEvent.LIZLLL("log_extra", logExtra);
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                creativeIdStr2 = awemeRawAdLIZIZ3.getCreativeIdStr();
            }
            videoPlayMobEvent.LIZLLL("value", creativeIdStr2);
            videoPlayMobEvent.LIZLLL("result_source", "ad");
        }
        if (ContinuePlayTimeMobExp.LIZ()) {
            SearchVideoDataProvider searchVideoDataProvider2 = searchVideoMob.a;
            if (searchVideoDataProvider2 != null && (iPlayerManager = searchVideoDataProvider2.r) != null) {
                currentPosition = iPlayerManager.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            videoPlayMobEvent.LIZLLL("start_moment", String.valueOf(currentPosition));
            PlayProgressStruct playProgressStruct = aweme.playProgress;
            if (playProgressStruct == null || (string = Long.valueOf(playProgressStruct.playProgress).toString()) == null) {
                string = "";
            }
            videoPlayMobEvent.LIZLLL("server_progress_moment", string);
        }
        videoPlayMobEvent.post();
        return Unit.INSTANCE;
    }

    public ACallableS1S1400000_21(Object obj, String str, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
        this.l3 = obj3;
        this.l4 = obj4;
    }
}
