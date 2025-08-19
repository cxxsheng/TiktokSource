package X;

import X.AbstractC2278081DzP;
import X.C0XNL;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLivePlayType;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS985S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.1DzP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2278081DzP implements InterfaceC928400a9r {
    public int A;
    public final C2277191Dxy B;
    public final String C;
    public View b;
    public Context c;

    /* renamed from: m, reason: collision with root package name */
    public int f4760m;
    public long n;
    public long o;
    public long q;
    public boolean r;
    public InterfaceC2278141DzV s;

    /* renamed from: t, reason: collision with root package name */
    public long f4761t;
    public String u;
    public long v;
    public int w;
    public int x;
    public CompositeDisposable y;
    public final C192394108n z;
    public final Boolean a = C21287318Ce.LIZ.getValue();
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";
    public String l = "";
    public String p = "";

    public abstract void LIZLLL(Function2<? super Boolean, ? super String, Unit> function2);

    public abstract int LJI();

    public abstract int LJIIIIZZ();

    public String LJII() {
        return this.C;
    }

    @Override // X.InterfaceC928400a9r
    public void onDestroyView() {
        LJIIJJI();
    }

    @Override // X.InterfaceC928400a9r
    public void unBind() {
        LJIIJJI();
    }

    public String LJIIIZ() {
        return String.valueOf(FormatLiveRoomType.SINGLE.getValue());
    }

    public final void LJIILIIL() {
        HashMap map = new HashMap();
        LJIIZILJ(map);
        map.put("source", "feed");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("format_live_tech_enter_room", map, "com.bytedance.android.format.live.feedcard.AbsFormatLiveFeedCard", "com.bytedance.android.format.live.feedcard.AbsFormatLiveFeedCard", "mobEnterRoom", "()V", "0");
    }

    public final void LJIILL() {
        this.r = true;
        LJ(FormatLiveMonitorData.FEED_FIRST_FRAME, null, this.e, LJII(), 0, "");
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.1DzU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC2278141DzV interfaceC2278141DzV = this.a.s;
                if (interfaceC2278141DzV != null) {
                    interfaceC2278141DzV.LJI();
                }
            }
        });
    }

    public final void LJIILLIIL() {
        this.q = System.currentTimeMillis();
        LJIILJJIL("avatar_live_preview_show", null);
        LJ(FormatLiveMonitorData.FEED_SHOW, null, this.e, LJII(), 0, "");
    }

    public void LJIIJJI() {
        CompositeDisposable compositeDisposable = this.y;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.y = null;
        this.s = null;
        this.f4761t = 0L;
        this.v = 0L;
        C192394108n c192394108n = this.z;
        c192394108n.getClass();
        EventBusWrapper.unregister(c192394108n);
        this.z.LIZ = null;
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1Dxy] */
    public AbstractC2278081DzP() {
        FormatLiveRoom.PlayType.Unknown.getType();
        this.u = "0";
        this.w = 9;
        this.x = 16;
        this.z = new C192394108n();
        this.B = new InterfaceC1920090zxM() { // from class: X.1Dxy
            @Override // X.InterfaceC1920090zxM
            public final void LIZ(C1920080zxL followStatus) {
                boolean z;
                Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                if (Intrinsics.areEqual(followStatus.LIZ, this.LIZ.e)) {
                    AbstractC2278081DzP abstractC2278081DzP = this.LIZ;
                    abstractC2278081DzP.A = followStatus.LIZIZ;
                    FormatLivePlayInfo formatLivePlayInfoLIZ = C2277211Dy0.LIZ(abstractC2278081DzP.d);
                    if (formatLivePlayInfoLIZ != null) {
                        AbstractC2278081DzP abstractC2278081DzP2 = this.LIZ;
                        FormatLivePlayInfo.FollowRelation followRelation = formatLivePlayInfoLIZ.getFollowRelation();
                        if (followRelation != null) {
                            if (abstractC2278081DzP2.A != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            followRelation.setFollowing(Boolean.valueOf(z));
                        }
                    }
                }
            }
        };
        this.C = "0";
    }

    public static int LJIIJ() {
        Unit unit;
        IHostContext iHostContextLJIILJJIL;
        if (!new SSettingKey<Boolean>() { // from class: X.0OqY
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return -ScreenUtils.getStatusBarHeight();
        }
        int i = -ScreenUtils.getStatusBarHeight();
        try {
            C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
            if (c1486130ofQ != null && (iHostContextLJIILJJIL = c1486130ofQ.appContext()) != null) {
                if (iHostContextLJIILJJIL.isTransparentStatusBar()) {
                    i = 0;
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return i;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.fee73.AbsFormatLiveFeedCard", "getVideoContainerTopMargin", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return i;
        }
    }

    public final void LJIIZILJ(Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        logMap.put("enter_from", "homepage_hot");
        logMap.put("enter_method", "live_cell");
        logMap.put("play_id", this.d);
        logMap.put("format_owner_id", this.e);
        logMap.put("request_id", this.g);
        logMap.put("item_id", this.f);
        logMap.put("feed_live_init_when_bind", this.u);
        logMap.put("room_type", LJIIIZ());
    }

    public final void LIZJ(Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        FragmentBundleDataDelegateKt.put(bundle, "request_id", this.g);
        FragmentBundleDataDelegateKt.put(bundle, "enter_trigger_time", String.valueOf(this.v));
        FragmentBundleDataDelegateKt.put(bundle, "avatar_info", this.h);
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        FragmentBundleDataDelegateKt.put(bundle, "is_login_before_enter", str);
        FragmentBundleDataDelegateKt.put(bundle, "feed_live_init_when_bind", this.u);
        FragmentBundleDataDelegateKt.put(bundle, "task_type", Integer.valueOf(this.f4760m));
        FragmentBundleDataDelegateKt.put(bundle, "play_type", Integer.valueOf(LJIIIIZZ()));
        FragmentBundleDataDelegateKt.put(bundle, "format_live_avatar_url", this.j);
        FragmentBundleDataDelegateKt.put(bundle, "outer_desc", this.k);
        FragmentBundleDataDelegateKt.put(bundle, "current_follow_status", String.valueOf(this.A));
        FragmentBundleDataDelegateKt.put(bundle, "video_width", String.valueOf(this.w));
        FragmentBundleDataDelegateKt.put(bundle, "video_height", String.valueOf(this.x));
    }

    public static void LJIIL(AbstractC2278081DzP abstractC2278081DzP, String reason) {
        long jCurrentTimeMillis;
        abstractC2278081DzP.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        HashMap map = new HashMap();
        abstractC2278081DzP.LJIIZILJ(map);
        map.put("source", "feed");
        map.put(MiPushCommandMessage.KEY_REASON, reason);
        map.put("error_code", String.valueOf(-1));
        if (abstractC2278081DzP.v > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - abstractC2278081DzP.v;
        } else {
            jCurrentTimeMillis = -1;
        }
        map.put("client_duration", String.valueOf(jCurrentTimeMillis));
        map.put("enter_request_duration", GeckoXAdapter.INVALID_BUCKET_ID);
        map.put("play_detail_request_duration", GeckoXAdapter.INVALID_BUCKET_ID);
        map.put("enter_total_duration", String.valueOf(jCurrentTimeMillis));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("format_live_tech_enter_room_fail", map, "com.bytedance.android.format.live.feedcard.AbsFormatLiveFeedCard", "com.bytedance.android.format.live.feedcard.AbsFormatLiveFeedCard", "mobEnterFail", "(Ljava/lang/String;I)V", "0");
    }

    public final void LJIILJJIL(String event, HashMap<String, String> map) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "avatar_live_preview_duration") && this.q == 0) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("enter_from", "homepage_hot");
        map2.put("enter_method", "live_cell");
        map2.put("play_id", this.d);
        map2.put("format_owner_id", this.e);
        map2.put("request_id", this.g);
        map2.put("item_id", this.f);
        int iLJIIIIZZ = LJIIIIZZ();
        if (iLJIIIIZZ == FormatLivePlayType.V1.getType()) {
            str = "stream";
        } else if (iLJIIIIZZ == FormatLivePlayType.V2.getType()) {
            str = "slice";
        } else if (iLJIIIIZZ == FormatLivePlayType.V3.getType()) {
            str = "virtual";
        } else {
            FormatLivePlayType.V4.getType();
            str = "";
        }
        map2.put("play_type", str);
        map2.put("avatar_recmd_extra", this.l);
        map2.put("commodity_id", String.valueOf(this.n));
        C2277981DzF c2277981DzF = FormatLivePlayInfo.TaskType.Companion;
        Integer numValueOf = Integer.valueOf(this.f4760m);
        c2277981DzF.getClass();
        map2.put("task_type", C2277981DzF.LIZ(numValueOf));
        map2.put("room_type", LJIIIZ());
        if (Intrinsics.areEqual(event, "avatar_live_preview_duration")) {
            map2.put("duration", String.valueOf(System.currentTimeMillis() - this.q));
            this.q = 0L;
        }
        if (map != null) {
            map2.putAll(map);
        }
        C2359291HGy.LIZLLL().sendLogNoPrefix(event, map2, new Object[0]);
    }

    public final void LJIJ(String reason, String ownerId, String roomId) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.ROOM_ENTER_ERROR;
        HashMap map = new HashMap();
        map.put(MiPushCommandMessage.KEY_REASON, reason);
        LJ(formatLiveMonitorData, map, ownerId, roomId, 0, "");
    }

    @Override // X.InterfaceC928400a9r
    public void LIZIZ(final FrameLayout view, TextView onlineNumTv, HashMap params, C928390a9q callback, Integer num) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        long jLongValue;
        Long longOrNull;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onlineNumTv, "onlineNumTv");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), LJI(), view, true);
        onlineNumTv.setVisibility(8);
        this.s = callback;
        if (this.c == null) {
            this.c = view.getContext();
        }
        this.y = new CompositeDisposable();
        C192394108n c192394108n = this.z;
        c192394108n.getClass();
        EventBusWrapper.register(c192394108n);
        this.z.LIZ = this.B;
        String str = (String) params.get("play_id");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        this.d = str;
        String str3 = (String) params.get("format_owner_id");
        if (str3 == null) {
            str3 = "";
        }
        this.e = str3;
        String str4 = (String) params.get("request_id");
        if (str4 == null) {
            str4 = "";
        }
        this.g = str4;
        String str5 = (String) params.get("avatar_recmd_extra");
        if (str5 == null) {
            str5 = "";
        }
        this.l = str5;
        try {
            if (StringExtKt.isNotNullOrEmpty(str5)) {
                JSONObject jSONObject = new JSONObject(this.l);
                this.f4760m = jSONObject.optInt("task_type");
                this.n = jSONObject.optLong("product_id");
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.fee73.AbsFormatLiveFeedCard", "parseRecmdExtra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String str6 = (String) params.get("video_width");
        if (str6 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str6)) != null) {
            iIntValue = intOrNull3.intValue();
        } else {
            iIntValue = 9;
        }
        this.w = iIntValue;
        String str7 = (String) params.get("video_height");
        if (str7 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str7)) != null) {
            iIntValue2 = intOrNull2.intValue();
        } else {
            iIntValue2 = 16;
        }
        this.x = iIntValue2;
        String str8 = (String) params.get("nick_name");
        if (str8 == null) {
            str8 = "";
        }
        this.i = str8;
        String str9 = (String) params.get("format_live_avatar_url");
        if (str9 == null) {
            str9 = "";
        }
        this.j = str9;
        String str10 = (String) params.get("format_live_feed_desc");
        if (str10 == null) {
            str10 = "";
        }
        this.k = str10;
        String str11 = (String) params.get("item_id");
        if (str11 == null) {
            str11 = "";
        }
        this.f = str11;
        this.p = str11;
        String str12 = (String) params.get("avatar_info");
        if (str12 != null) {
            str2 = str12;
        }
        this.h = str2;
        String str13 = (String) params.get("init_follow_status");
        if (str13 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str13)) != null) {
            iIntValue3 = intOrNull.intValue();
        } else {
            iIntValue3 = 0;
        }
        this.A = iIntValue3;
        String str14 = (String) params.get("first_selected_time");
        if (str14 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str14)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        this.f4761t = jLongValue;
        String str15 = (String) params.get("is_live_init_when_bind");
        if (str15 == null) {
            str15 = "0";
        }
        this.u = str15;
        View view2 = this.b;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.bytedance.android.format.live.feedcard.AbsFormatLiveFeedCard$setContentView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, AbsFormatLiveFeedCard$setContentView$1.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(AbsFormatLiveFeedCard$setContentView$1 absFormatLiveFeedCard$setContentView$1, View view3) {
                    String simpleName;
                    if (!DoubleClickUtil.isDoubleClick(view.getId(), 1000L)) {
                        this.LJIILIIL();
                        AbstractC2278081DzP abstractC2278081DzP = this;
                        abstractC2278081DzP.LJ(FormatLiveMonitorData.FEED_ENTER_CLICK, null, abstractC2278081DzP.e, abstractC2278081DzP.LJII(), 0, "");
                        this.v = System.currentTimeMillis();
                        AbstractC2278081DzP abstractC2278081DzP2 = this;
                        if (!abstractC2278081DzP2.r) {
                            ToastUtil.centerToast("暂时无法访问该AI分身");
                            AbstractC2278081DzP.LJIIL(this, "feed_video_unrendered");
                            AbstractC2278081DzP abstractC2278081DzP3 = this;
                            abstractC2278081DzP3.LJIJ("feed_video_unrendered", abstractC2278081DzP3.e, abstractC2278081DzP3.LJII());
                        } else {
                            HashMap<String, String> map = new HashMap<>();
                            AbstractC2278081DzP abstractC2278081DzP4 = this;
                            map.put("room_size", String.valueOf(abstractC2278081DzP4.o));
                            map.put("slice_item_id", abstractC2278081DzP4.p);
                            abstractC2278081DzP2.LJIILJJIL("avatar_live_preview_click", map);
                            AbstractC2278081DzP abstractC2278081DzP5 = this;
                            abstractC2278081DzP5.LIZLLL(new ALambdaS985S0100000_49(abstractC2278081DzP5, 1));
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(absFormatLiveFeedCard$setContentView$1.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.for.l.fee73.AbsFormatLiveFeedCard$setContentView$1", "com_bytedance_android_format_live_feedcard_AbsFormatLiveFeedCard$setContentView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        EventBusWrapper.register(this);
    }

    public final void LJ(FormatLiveMonitorData traceData, Map<String, String> map, String ownerId, String roomId, int i, String statusMsg) {
        Intrinsics.checkNotNullParameter(traceData, "traceData");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        if (!this.a.booleanValue()) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        LJIIZILJ(map);
        C928610aAC.LIZIZ(traceData.getEventName(), i, statusMsg, new JSONObject(), new JSONObject(), FormatExtensionKtKt.toJSONObject(map), ownerId, roomId);
    }
}
