package X;

import O.O;
import Y.AConsumerS120S0100000_33;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ultra.context.RequestType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner.FeedDirectPlayInnerApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONObject;

/* renamed from: X.0tdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677380tdt extends AbstractC546470LOo {
    public final MutableSharedFlow<List<Aweme>> b = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);

    @Override // X.AbstractC546470LOo
    public final boolean LJIL() {
        return false;
    }

    @Override // X.AbstractC546470LOo
    public final Object LJIJJ(RequestType requestType, Continuation continuation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRequest ");
        sb.append(requestType);
        BdpLogger.i("FeedDirectInnerDataSource", StringBuilderCache.release(sb));
        if (requestType == RequestType.REFRESH) {
            String str = (String) LJIILL().getConfig().LIZ("ids");
            if (str == null) {
                str = "";
            }
            Long l = (Long) LJIILL().getConfig().LIZ("gid");
            String str2 = (String) LJIILL().getConfig().LIZ("token");
            Long l2 = (Long) LJIILL().getConfig().LIZ("expire_time");
            FeedDirectPlayInnerApi.LIZ.getClass();
            Object objCreate = RetrofitFactoryExtKt.createRetrofit("https://minigame.zijieapi.com/mgplatform").create(FeedDirectPlayInnerApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            Disposable disposableSubscribe = C0G0B.LIZ(((FeedDirectPlayInnerApi) objCreate).getInnerDirectPlayData(str, l, str2, l2)).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 377), 56), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 378), 56));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C03WC.LIZIZ(disposableSubscribe, LJIILL().getActivity());
        }
        return FlowKt.first(this.b, continuation);
    }

    public static void LJJ(String str, String str2, String str3, boolean z) {
        String str4;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        FeedDirectPlayCardInfo feedDirectPlayCardInfo = null;
        int i = 0;
        try {
            if (str2 == null) {
                str4 = "{}";
            } else {
                str4 = str2;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(str4).optJSONObject("game_info");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            feedDirectPlayCardInfo = (FeedDirectPlayCardInfo) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, FeedDirectPlayCardInfo.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.directplayinner.FeedDirectInnerDataSource", "commitRequestResult", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.i("FeedDirectInnerDataSource", O.C("trans serverData err, server data=", str2));
        }
        EventJsonBuilder eventJsonBuilderLJIIJJI = C1676310tcA.LJIIJJI(str, feedDirectPlayCardInfo);
        if (z) {
            i = 1;
        }
        eventJsonBuilderLJIIJJI.addValuePair("is_success", Integer.valueOf(i));
        eventJsonBuilderLJIIJJI.addValuePair("fail_reason", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_feedplay_test_release_result_client", eventJsonBuilderLJIIJJI.build(), "com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner.FeedDirectInnerDataSource", "com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner.FeedDirectInnerDataSource", "commitRequestResult", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }
}
