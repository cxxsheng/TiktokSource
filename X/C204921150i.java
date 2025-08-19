package X;

import O.O;
import Y.ACListenerS46S0100000_9;
import Y.AObjectS178S0100000_41;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.ugc.aweme.ActivityBtn;
import com.ss.ugc.aweme.VideoInteractInfo;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.150i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204921150i extends AbstractC816780VuD {
    public String n;
    public Context o;
    public boolean p;
    public String q;
    public RemoteImageView r;
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public String f4159t;
    public String u;
    public Map<Integer, ActivityBtn> v;
    public String w;
    public Fragment x;
    public final AObjectS178S0100000_41 y = new AObjectS178S0100000_41(this, 5);

    @Override // X.C818380Vwn
    public final void unBind() {
        String aid;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearData: activityName=");
        sb.append(this.f4159t);
        sb.append(", aid=");
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", hasCode=");
        sb.append(hashCode());
        campaignLogger.d("OrderConcertBottomPresenter", StringBuilderCache.release(sb));
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.150g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MutableLiveData<Integer> mutableLiveData = C20319914Wc.LIZ.get(this.a.f4159t);
                if (mutableLiveData != null) {
                    mutableLiveData.removeObserver(this.a.y);
                }
            }
        });
        this.f4159t = null;
        this.u = null;
        this.v = null;
        this.n = null;
        this.p = false;
    }

    public final void W() {
        VideoInteractInfo videoInteractInfo;
        String aid;
        Intent intent;
        boolean z;
        String stringExtra;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Activity activityP;
        VideoItemParams videoItemParams = this.d;
        if (videoItemParams != null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showBtnView: activityName=");
            sb.append(this.f4159t);
            sb.append(", videoInteractInfo=");
            Aweme aweme = videoItemParams.getAweme();
            String stringExtra2 = null;
            if (aweme != null) {
                videoInteractInfo = aweme.videoInteractInfo;
            } else {
                videoInteractInfo = null;
            }
            sb.append(videoInteractInfo);
            sb.append(", adi=");
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", hasCode=");
            sb.append(hashCode());
            campaignLogger.d("OrderConcertBottomPresenter", StringBuilderCache.release(sb));
            Aweme aweme3 = videoItemParams.getAweme();
            if (aweme3 != null && aweme3.videoInteractInfo != null) {
                String str = this.f4159t;
                if (str != null && str.length() != 0) {
                    C816770VuC.LIZLLL(this, videoItemParams);
                    try {
                        this.o = this.videoItemParams.mFeedContext.getContextP();
                        VideoItemParams videoItemParams2 = this.d;
                        if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (activityP = interfaceC1659530tB6.getActivityP()) != null) {
                            intent = activityP.getIntent();
                        } else {
                            intent = null;
                        }
                        if (intent == null || (stringExtra2 = intent.getStringExtra("uri_string")) == null || stringExtra2.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (intent != null && (stringExtra = intent.getStringExtra("auto_route_schema")) != null) {
                                this.n = stringExtra;
                                intent.putExtra("auto_route_schema", "");
                            }
                        } else {
                            this.n = Uri.parse(stringExtra2).getQueryParameter("auto_route_schema");
                            Uri uri = Uri.parse(stringExtra2);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            String string = SchemaUtilsKt.removeQueryParameterSafely(uri, "auto_route_schema").buildUpon().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            intent.putExtra("uri_string", string);
                        }
                        String str2 = this.n;
                        if (str2 != null && str2.length() != 0 && this.p) {
                            SmartRouter.buildRoute(this.o, this.n).open();
                            campaignLogger.d("OrderConcertBottomPresenter", "reflux success: schema=" + this.n);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.con38.ord12", "judref10", "java/lang/Exception", ProfileManager.VERSION);
                        CampaignLogger.INSTANCE.d("OrderConcertBottomPresenter", "reflux failed: " + e.getMessage());
                        return;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showBtnView: activityName is ");
                sb2.append(this.f4159t);
                campaignLogger.e("OrderConcertBottomPresenter", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // X.AbstractC816780VuD, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        if (i == 0) {
            V("activity_video_btn_show");
            return false;
        }
        return false;
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.r = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iv_icon);
        this.s = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tv_content);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS46S0100000_9(this, 61));
        int i = C08XF.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            DuxTextView duxTextView = this.s;
            if (duxTextView != null) {
                duxTextView.setTextSize(1, 16.0f);
                return;
            }
            return;
        }
        DuxTextView duxTextView2 = this.s;
        if (duxTextView2 != null) {
            duxTextView2.setTextSize(1, 14.0f);
        }
    }

    public final void V(String str) {
        Integer value;
        boolean z;
        Aweme aweme;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("activity_name", this.f4159t);
        MutableLiveData<Integer> mutableLiveData = C20319914Wc.LIZ.get(this.f4159t);
        String aid = null;
        if (mutableLiveData != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_status", value);
        VideoItemParams videoItemParams = this.d;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        String str2 = this.w;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            CampaignLogger.INSTANCE.d("OrderConcertBottomPresenter", "setEventStrToMap: eventExtraStr is null");
        } else {
            try {
                HashMap map = (HashMap) new Gson().fromJson(this.w, new TypeToken<HashMap<String, String>>() { // from class: X.08A2
                }.getType());
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry entry : map.entrySet()) {
                        eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                    }
                } else {
                    CampaignLogger.INSTANCE.d("OrderConcertBottomPresenter", "setEventStrToMap: extraMap is null");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.con38.ord12", "seestr2tma", "java/lang/Exception", ProfileManager.VERSION);
                CampaignLogger.INSTANCE.d("OrderConcertBottomPresenter", O.C("setEventStrToMap error: ", e.getMessage()));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.campaign_impl.concert.OrderConcertBottomPresenter", "com.ss.android.ugc.aweme.campaign_impl.concert.OrderConcertBottomPresenter", "mobBtnEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    @Override // X.C818380Vwn, X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void observeVM(androidx.fragment.app.Fragment r5) {
        /*
            r4 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.observeVM(r5)
            r4.x = r5
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.d
            r3 = 0
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lbf
            java.lang.String r1 = r0.getAid()
        L19:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r4.e
            if (r0 == 0) goto Lbc
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r0 = r0.k
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
        L27:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L4f
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.d
            if (r0 == 0) goto Lba
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lba
            java.lang.String r1 = r0.getAid()
        L3b:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r4.e
            if (r0 == 0) goto Lb8
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r0 = r0.l
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
        L49:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L83
        L4f:
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "compensate: aid="
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.d
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L68
            java.lang.String r3 = r0.getAid()
        L68:
            r1.append(r3)
            java.lang.String r0 = ", hasCode="
            r1.append(r0)
            int r0 = r4.hashCode()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "OrderConcertBottomPresenter"
            r2.d(r0, r1)
            r4.W()
        L83:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r4.e
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r2 = r0.k
            if (r2 == 0) goto L94
            Y.AObserverS241S0100000_9 r1 = new Y.AObserverS241S0100000_9
            r0 = 7
            r1.<init>(r4, r0)
            r2.observe(r5, r1)
        L94:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r4.e
            if (r0 == 0) goto La6
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r2 = r0.l
            if (r2 == 0) goto La6
            Y.AObserverS241S0100000_9 r1 = new Y.AObserverS241S0100000_9
            r0 = 8
            r1.<init>(r4, r0)
            r2.observe(r5, r1)
        La6:
            java.util.HashMap<java.lang.String, androidx.lifecycle.MutableLiveData<java.lang.Integer>> r1 = X.C20319914Wc.LIZ
            java.lang.String r0 = r4.f4159t
            java.lang.Object r1 = r1.get(r0)
            androidx.lifecycle.LiveData r1 = (androidx.lifecycle.LiveData) r1
            if (r1 == 0) goto Lb7
            Y.AObjectS178S0100000_41 r0 = r4.y
            r1.observe(r5, r0)
        Lb7:
            return
        Lb8:
            r0 = r3
            goto L49
        Lba:
            r1 = r3
            goto L3b
        Lbc:
            r0 = r3
            goto L27
        Lbf:
            r1 = r3
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C204921150i.observeVM(androidx.fragment.app.Fragment):void");
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        Aweme aweme;
        VideoInteractInfo videoInteractInfo;
        LinkedHashMap linkedHashMap;
        boolean z;
        Integer value;
        Long lValueOf;
        Integer value2;
        Long lValueOf2;
        Boolean boolValueOf;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (videoInteractInfo = aweme.videoInteractInfo) != null) {
            List<ActivityBtn> list = videoInteractInfo.activityBtnList;
            String aid = null;
            if (list != null) {
                linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                for (Object obj : list) {
                    linkedHashMap.put(Integer.valueOf(((ActivityBtn) obj).userState), obj);
                }
            } else {
                linkedHashMap = null;
            }
            this.v = linkedHashMap;
            this.u = videoInteractInfo.schema;
            String str = videoInteractInfo.activityName;
            this.f4159t = str;
            this.w = videoInteractInfo.eventData;
            boolean z2 = false;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateBtnData: activityName is ");
                sb.append(this.f4159t);
                campaignLogger.e("OrderConcertBottomPresenter", StringBuilderCache.release(sb));
            } else {
                C20320114We c20320114We = C20319914Wc.LIZIZ.get(this.f4159t);
                if (c20320114We != null && c20320114We.LIZIZ) {
                    z2 = true;
                }
                if (!z2 || c20320114We.LIZJ < videoInteractInfo.nowTimestamp) {
                    HashMap<String, MutableLiveData<Integer>> map = C20319914Wc.LIZ;
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update state: activityName=");
                    sb2.append(this.f4159t);
                    sb2.append(", state from ");
                    String str2 = this.f4159t;
                    Intrinsics.checkNotNull(str2);
                    MutableLiveData<Integer> mutableLiveData = map.get(str2);
                    if (mutableLiveData != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    sb2.append(value);
                    sb2.append(" to ");
                    sb2.append(videoInteractInfo.userState);
                    sb2.append(", timestampForJSB=");
                    if (c20320114We != null) {
                        lValueOf = Long.valueOf(c20320114We.LIZJ);
                    } else {
                        lValueOf = null;
                    }
                    sb2.append(lValueOf);
                    sb2.append(", nowTimestamp=");
                    sb2.append(videoInteractInfo.nowTimestamp);
                    campaignLogger2.d("OrderConcertBottomPresenter", StringBuilderCache.release(sb2));
                    if (map.containsKey(this.f4159t)) {
                        String str3 = this.f4159t;
                        Intrinsics.checkNotNull(str3);
                        MutableLiveData<Integer> mutableLiveData2 = map.get(str3);
                        if (mutableLiveData2 != null) {
                            mutableLiveData2.setValue(Integer.valueOf(videoInteractInfo.userState));
                        }
                    } else {
                        String str4 = this.f4159t;
                        Intrinsics.checkNotNull(str4);
                        map.put(str4, new MutableLiveData<>(Integer.valueOf(videoInteractInfo.userState)));
                    }
                }
                final Fragment fragment = this.x;
                if (fragment != null) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.150f
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MutableLiveData<Integer> mutableLiveData3 = C20319914Wc.LIZ.get(this.a.f4159t);
                            if (mutableLiveData3 != null) {
                                mutableLiveData3.observe(fragment, this.a.y);
                            }
                            CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("state observe: activityName=");
                            sb3.append(this.a.f4159t);
                            sb3.append(", hasCode=");
                            sb3.append(this.a.hashCode());
                            campaignLogger3.d("OrderConcertBottomPresenter", StringBuilderCache.release(sb3));
                        }
                    });
                }
                CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = new StringBuilder("updateBtnData: activityName=");
                sb3.append(this.f4159t);
                sb3.append(", schema=");
                sb3.append(this.u);
                sb3.append(", state=");
                MutableLiveData<Integer> mutableLiveData3 = C20319914Wc.LIZ.get(this.f4159t);
                if (mutableLiveData3 != null) {
                    value2 = mutableLiveData3.getValue();
                } else {
                    value2 = null;
                }
                sb3.append(value2);
                sb3.append(", timestampForJSB=");
                if (c20320114We != null) {
                    lValueOf2 = Long.valueOf(c20320114We.LIZJ);
                } else {
                    lValueOf2 = null;
                }
                sb3.append(lValueOf2);
                sb3.append(", nowTimestamp=");
                sb3.append(videoInteractInfo.nowTimestamp);
                sb3.append(", hasUpdate=");
                if (c20320114We != null) {
                    boolValueOf = Boolean.valueOf(c20320114We.LIZIZ);
                } else {
                    boolValueOf = null;
                }
                sb3.append(boolValueOf);
                sb3.append(", aid=");
                Aweme aweme2 = videoItemParams.getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                }
                sb3.append(aid);
                sb3.append(", hasCode=");
                sb3.append(hashCode());
                campaignLogger3.d("OrderConcertBottomPresenter", sb3.toString());
            }
        }
        ThreadUtils.runOnUiThread(new RunnableC204917150e(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0092, code lost:
    
        if (r3 == null) goto L33;
     */
    @Override // X.InterfaceC816740Vu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldShow(com.ss.android.ugc.aweme.feed.model.VideoItemParams r21) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C204921150i.shouldShow(com.ss.android.ugc.aweme.feed.model.VideoItemParams):boolean");
    }
}
