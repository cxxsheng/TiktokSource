package X;

import Y.AObjectS179S0100000_42;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedPoiCollectActionModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.16L8, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16L8 extends AbstractC1079860e69 {
    public FeedItemFragmentVM a;
    public C207465160e b;
    public AbstractC207469160i c;
    public boolean f;
    public final C20742915zU d = new C20742915zU();
    public final C16LC e = new C16LC();
    public final AObjectS179S0100000_42 g = new AObjectS179S0100000_42(this, 86);

    public final boolean T() {
        Aweme aweme;
        PoiStruct poiStruct;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (poiStruct = aweme.getPoiStruct()) != null) {
            return poiStruct.isCollected();
        }
        return false;
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        String nickname;
        QLiveData<Boolean> qLiveData;
        Aweme aweme;
        User author;
        super.unBindSafe();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBindSafe, ");
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
        FeedItemFragmentVM feedItemFragmentVM = this.a;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.removeObserver(this.g);
        }
        this.c = null;
        C207465160e c207465160e = this.b;
        if (c207465160e != null) {
            c207465160e.LIZ();
        }
        this.b = null;
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        String nickname;
        Aweme aweme;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleModuleVisibility, ");
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
        return super.handleModuleVisibility(i);
    }

    @Override // X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public final void setModuleVisibility(int i) {
        String title;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setModuleVisibility, ");
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            title = aweme.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
        getQContext().getUiManager().setVisibility(FeedPoiCollectActionModule.class, i);
    }

    @Override // X.AbstractC1079860e69
    public final void bind(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        QLiveData<Boolean> qLiveData;
        EventBusWrapper.register(this);
        this.d.LIZ = videoItemParams;
        View view = getView();
        if (this.b == null) {
            ALog.d("RecommendFeedCollectActionPresenter", "initView");
            C207465160e c207465160e = new C207465160e(this, view);
            this.b = c207465160e;
            c207465160e.LIZ();
        }
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            if (this.a == null) {
                this.a = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
            }
            FeedItemFragmentVM feedItemFragmentVM = this.a;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                qLiveData.observe(c1025120cfr, this.g);
            }
        }
        C207465160e c207465160e2 = this.b;
        if (c207465160e2 != null) {
            c207465160e2.LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handlePoiCollectEvent(C20744015zf event) {
        String str;
        ?? r2;
        Aweme aweme;
        PoiStruct poiStruct;
        Aweme aweme2;
        PoiStruct poiStruct2;
        Intrinsics.checkNotNullParameter(event, "event");
        PoiStruct poiStruct3 = event.LIZIZ;
        String str2 = null;
        if (poiStruct3 != null) {
            str = poiStruct3.poiId;
        } else {
            str = null;
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && (poiStruct2 = aweme2.getPoiStruct()) != null) {
            str2 = poiStruct2.poiId;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePoiCollectEvent, event:");
        sb.append(str);
        sb.append(", attachPoiId:");
        sb.append(str2);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(str2, str)) {
            return;
        }
        if (event.LIZ == 1) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handlePoiCollectEvent, old:");
        sb2.append(T());
        sb2.append(", new:");
        sb2.append((boolean) r2);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb2));
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (poiStruct = aweme.getPoiStruct()) != 0) {
            poiStruct.setCollectStatus(r2);
        }
        C207465160e c207465160e = this.b;
        if (c207465160e != 0) {
            c207465160e.LIZJ(r2, true);
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        String eventType;
        PoiBizStruct poiBizStruct;
        String nickname;
        boolean z;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        final Aweme aweme = videoItemParams.getAweme();
        if (aweme == null || (eventType = videoItemParams.getEventType()) == null || (poiBizStruct = aweme.getPoiBizStruct()) == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldShow, event:");
        sb.append(eventType);
        sb.append(", isAd:");
        sb.append(aweme.isAd());
        sb.append(", aid:");
        sb.append(aweme.getAid());
        sb.append(" , author:");
        User author = aweme.getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
        if (aweme.isAd()) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("shouldShow, aid:");
        sb2.append(aweme.getAid());
        sb2.append(" , author:");
        sb2.append(aweme.getPoiStruct());
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb2));
        PoiStruct poiStruct = aweme.getPoiStruct();
        if (poiStruct == null) {
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("shouldShow, aid:");
        sb3.append(aweme.getAid());
        sb3.append(" , isCollected:");
        sb3.append(poiStruct.isCollected());
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb3));
        if (poiStruct.isCollected()) {
            return false;
        }
        if (!Intrinsics.areEqual(eventType, "homepage_hot") && !Intrinsics.areEqual(eventType, "homepage_fresh")) {
            return false;
        }
        new ThreadPlus(this, aweme) { // from class: X.16L9
            public CallbackRunnable _d_p;
            public final Aweme a;
            public final WeakReference<C16LC> b;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                String str;
                PoiBizStruct poiBizStruct2;
                Aweme aweme2 = this.a;
                if (aweme2 != null && (poiBizStruct2 = aweme2.getPoiBizStruct()) != null) {
                    str = poiBizStruct2.showPoiCollectButtonRuleJson;
                } else {
                    str = null;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("bind aweme:");
                sb4.append(this.a);
                sb4.append(", showRule:");
                sb4.append(str);
                ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb4));
                C16LC c16lc = this.b.get();
                if (c16lc != null) {
                    if (str != null && str.length() != 0) {
                        try {
                            c16lc.LIZ = true;
                            JSONObject jSONObject = new JSONObject(str);
                            int iOptInt = jSONObject.optInt("max_frequency_per_day");
                            int iOptInt2 = jSONObject.optInt("max_continuous_show_without_collect");
                            int iOptInt3 = jSONObject.optInt("max_disable_day");
                            C16LB c16lb = C16LC.LIZJ;
                            c16lb.LIZLLL = iOptInt2;
                            c16lb.LJ = iOptInt3;
                            C16LC.LIZIZ.LIZLLL = iOptInt;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.p.rec91", "urul", "java/lang/Exception", ProfileManager.VERSION);
                            c16lc.LIZ = false;
                            ALog.w("RecommendFeedCollectActionPresenter", "update rule parse rule failed", e);
                        }
                    } else {
                        c16lc.LIZ = false;
                    }
                    ALog.d("RecommendFeedCollectActionPresenter", "updateRule, isEnable:" + c16lc.LIZ);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
                Intrinsics.checkNotNullParameter(this, "presenter");
                this.a = aweme;
                this.b = new WeakReference<>(this.e);
            }
        }.start();
        C16LC c16lc = this.e;
        String str = poiStruct.poiId;
        c16lc.getClass();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("shouldShow, rule:");
        sb4.append(c16lc.LIZ);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb4));
        if (str == null) {
            zBooleanValue = false;
        } else if (!c16lc.LIZ) {
            zBooleanValue = true;
        } else {
            HashMap<String, Boolean> map = C16LC.LJFF;
            Boolean bool = map.get(str);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                C16LA c16la = C16LC.LIZIZ;
                c16la.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean zLIZ = C16LA.LIZ(c16la.LIZIZ, jCurrentTimeMillis);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("value:");
                sb5.append(c16la.LIZJ);
                sb5.append(", limit:");
                sb5.append(c16la.LIZLLL);
                sb5.append(", dataExpired:");
                sb5.append(zLIZ);
                sb5.append(", beginTime:");
                sb5.append(c16la.LIZIZ);
                sb5.append(", newTime:");
                sb5.append(jCurrentTimeMillis);
                ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb5));
                if (zLIZ) {
                    c16la.LIZIZ();
                }
                if (c16la.LIZJ < c16la.LIZLLL) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zLIZ2 = C16LC.LIZJ.LIZ();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("shouldShow, isDayFrequencyValid:");
                sb6.append(z);
                sb6.append(", isNoOpValid:");
                sb6.append(zLIZ2);
                ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb6));
                if (z && zLIZ2) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
                map.put(str, Boolean.valueOf(zBooleanValue));
            }
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("shouldShow aid:");
        sb7.append(aweme.getAid());
        sb7.append(" , result:");
        sb7.append(zBooleanValue);
        sb7.append(", ");
        sb7.append(poiBizStruct.showPoiCollectButton);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb7));
        if (!poiBizStruct.showPoiCollectButton || !zBooleanValue) {
            return false;
        }
        return true;
    }
}
