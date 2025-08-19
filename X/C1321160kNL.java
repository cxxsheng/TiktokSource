package X;

import Y.AObjectS165S0100000_28;
import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.0kNL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1321160kNL implements InterfaceC1653600t1X {
    public Aweme a;
    public IKitViewService b;
    public InterfaceC1659530tB6 c;
    public C1319610kKq d;

    @Override // X.InterfaceC1653600t1X
    public final void unBind() {
        EventBusWrapper.unregister(this);
    }

    public C1321160kNL() {
        SystemClock.elapsedRealtime();
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZJ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZLLL(FeedPlayProgressParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJFF(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1653600t1X
    public void LIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SystemClock.elapsedRealtime();
    }

    @Override // X.InterfaceC1653600t1X
    public void LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1319610kKq c1319610kKq = this.d;
        if (c1319610kKq != null) {
            C0QWN.LIZ(c1319610kKq.a, Boolean.FALSE);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        if (c895903Vi == null) {
            return;
        }
        JSONObject jSONObject = c895903Vi.LIZIZ;
        if (TextUtils.equals("toggleReadMode", jSONObject.optString("eventName"))) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            boolean zOptBoolean = false;
            if (jSONObjectOptJSONObject != null) {
                zOptBoolean = jSONObjectOptJSONObject.optBoolean("detailMode", false);
            }
            C1319610kKq c1319610kKq = this.d;
            if (c1319610kKq != null) {
                C0QWN.LIZ(c1319610kKq.a, Boolean.valueOf(zOptBoolean));
            }
        }
    }

    @Override // X.InterfaceC1653600t1X
    public void onJsBroadCastEvent(String str, JSONObject jSONObject) {
        C1146800fq7.onJsBroadCastEvent(this, str, jSONObject);
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJIIIIZZ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJIIIZ(InterfaceC1659530tB6 context, Throwable th) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1653600t1X
    public void LJ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        FragmentActivity fragmentActivity;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.c = feedContext;
        this.a = aweme;
        EventBusWrapper.register(this);
        Activity activityP = feedContext.getActivityP();
        if ((activityP instanceof HotSpotDetailActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            C1319610kKq c1319610kKq = (C1319610kKq) ViewModelProviders.of(fragmentActivity).get(C1319610kKq.class);
            this.d = c1319610kKq;
            if (c1319610kKq != null && (mutableLiveData = c1319610kKq.s) != null) {
                mutableLiveData.observe(fragmentActivity, new AObjectS165S0100000_28(this, 242));
            }
        }
    }

    @Override // X.InterfaceC1653600t1X
    public void LJII(InterfaceC1659530tB6 context, IKitViewService iKitViewService) {
        String strLIZLLL;
        FragmentActivity fragmentActivity;
        String aid;
        Object objFirstOrNull;
        String desc;
        String sessionId;
        Video video;
        UrlModel cover;
        List<String> urlList;
        FragmentActivity fragmentActivity2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = iKitViewService;
        if (iKitViewService != null) {
            Aweme aweme = this.a;
            if (aweme != null) {
                aweme.getHotSpot();
            }
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.c;
            Integer numValueOf = null;
            if (interfaceC1659530tB6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedContext");
                interfaceC1659530tB6 = null;
            }
            Activity activityP = interfaceC1659530tB6.getActivityP();
            if ((activityP instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) activityP) != null) {
                C1319970kLQ.LIZLLL(fragmentActivity2);
            }
            Aweme aweme2 = this.a;
            if (aweme2 == null || (strLIZLLL = aweme2.getHotSpot()) == null) {
                InterfaceC1659530tB6 interfaceC1659530tB62 = this.c;
                if (interfaceC1659530tB62 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedContext");
                    interfaceC1659530tB62 = null;
                }
                Activity activityP2 = interfaceC1659530tB62.getActivityP();
                if (!(activityP2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityP2) == null || (strLIZLLL = C1319970kLQ.LIZLLL(fragmentActivity)) == null) {
                    strLIZLLL = "";
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventName", "loadData");
            JSONObject jSONObject2 = new JSONObject();
            Aweme aweme3 = this.a;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            jSONObject2.put("group_id", aid);
            Aweme aweme4 = this.a;
            if (aweme4 != null && (video = aweme4.getVideo()) != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
            } else {
                objFirstOrNull = null;
            }
            jSONObject2.put("img_url", objFirstOrNull);
            Aweme aweme5 = this.a;
            if (aweme5 != null) {
                desc = aweme5.getDesc();
            } else {
                desc = null;
            }
            jSONObject2.put("color", desc);
            IKitViewService iKitViewService2 = this.b;
            if (iKitViewService2 != null) {
                sessionId = iKitViewService2.getSessionId();
            } else {
                sessionId = null;
            }
            jSONObject2.put("targetReactId", sessionId);
            jSONObject2.put("word", strLIZLLL);
            Aweme aweme6 = this.a;
            if (aweme6 != null) {
                numValueOf = Integer.valueOf(aweme6.getAwemeType());
            }
            jSONObject2.put("awemeType", numValueOf);
            jSONObject.put("data", jSONObject2);
            C1321180kNN.LIZ(iKitViewService, jSONObject);
        }
    }
}
