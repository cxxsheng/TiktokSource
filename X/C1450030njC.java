package X;

import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0njC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1450030njC extends C1296504vY implements InterfaceC1454110npm {
    public static long o = -1;
    public static final /* synthetic */ int p = 0;
    public FrameLayout c;
    public View d;
    public View e;
    public Room f;
    public long g;
    public long h;
    public HybridCard j;
    public AnnieXWebKit k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3338m = new SSettingKey<Boolean>() { // from class: X.0OnI
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue().booleanValue();
    public final CompositeDisposable n = new CompositeDisposable();

    @Override // X.C1296504vY, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/end/NewLiveBroadcastEndFragment";
    }

    @Override // X.C1296504vY, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NewLiveBroadcastEndFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a208";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.h += SystemClock.elapsedRealtime() - this.g;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.g = SystemClock.elapsedRealtime();
    }

    public final void vV() {
        MobLogger.with(getActivity()).send("audience_live_over", "back", 0L, 0L);
        RxBus.LIZJ().LIZ(new LiveEvent(5));
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(this.h));
        C2359291HGy.LIZLLL().sendLog("live_end_duration", map, C274780Aj3.class, Room.class);
        HybridCard hybridCard = this.j;
        if (hybridCard != null) {
            hybridCard.release();
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        filter.put("enter_from_merge", null);
        ((C274770Aj2) filter).LJI = null;
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        CompositeDisposable compositeDisposable = this.n;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    public final void uV() {
        HybridCard hybridCard = this.j;
        if (hybridCard != null && hybridCard.getHybridView() != null) {
            View hybridView = this.j.getHybridView();
            hybridView.setBackgroundColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridView, this.c.getLayoutParams());
            this.c.addView(this.j);
            return;
        }
        AnnieXWebKit annieXWebKit = this.k;
        if (annieXWebKit == null || annieXWebKit.getWebView() == null) {
            return;
        }
        SSWebView webView = this.k.getWebView();
        webView.setBackgroundColor(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(webView, this.c.getLayoutParams());
        this.c.addView(webView);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void setArguments(Bundle bundle) {
        super.setArguments(bundle);
    }

    public static void AV(HashMap map) {
        if (o > 0) {
            map.put("duration", String.valueOf(System.currentTimeMillis() - o));
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_perf_monitor", map, Room.class, C274780Aj3.class);
        }
    }

    public final void CV(Uri uri) {
        if (uri != null && !TextUtils.isEmpty(uri.getQueryParameter("web_bg_color")) && getView() != null) {
            try {
                getView().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(uri.getQueryParameter("web_bg_color")));
                View view = this.e;
                if (view != null) {
                    view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(uri.getQueryParameter("status_bar_bg_color")));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.new33", "ubgcol", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void onEvent(C0B9R c0b9r) {
        JSONObject jSONObject;
        if (c0b9r != null && (jSONObject = c0b9r.LIZ) != null) {
            try {
                if (TextUtils.equals("endlive_backbtn_style", jSONObject.optString("eventName", ""))) {
                    if (JSONObjectProtectorUtils.getBoolean(JSONObjectProtectorUtils.getJSONObject(jSONObject, "data"), "btnFloat")) {
                        this.d.getBackground().setAlpha(255);
                    } else {
                        this.d.getBackground().setAlpha(0);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.new33", "oe", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("NewLiveBroadcastEndFragment", e);
            }
        }
    }

    public final Uri wV(String str) {
        String idStr;
        String str2;
        List<String> urls;
        String str3 = "";
        if (TextUtils.isEmpty(str)) {
            return Uri.parse("");
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        if (this.f.getOwner() == null) {
            idStr = "";
        } else {
            ImageModel avatarLarge = this.f.getOwner().getAvatarLarge();
            if (avatarLarge != null && (urls = avatarLarge.getUrls()) != null && urls.size() > 0) {
                str3 = urls.get(0);
            }
            idStr = this.f.getOwner().getIdStr();
        }
        if (!TextUtils.isEmpty(str3)) {
            builderBuildUpon.appendQueryParameter("anchor_avatar", str3);
        }
        builderBuildUpon.appendQueryParameter("user_id", idStr);
        builderBuildUpon.appendQueryParameter("room_id", String.valueOf(this.f.getId()));
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("record_panel_show")) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        builderBuildUpon.appendQueryParameter("record_panel_show", str2);
        return builderBuildUpon.build();
    }

    public final void zV(Context context, Uri uri) {
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null) {
            HybridCard hybridCard = iBaseBrowserService.getHybridCard(context, uri, new CommonLifecycle() { // from class: X.0njD
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadSuccess(View view) {
                    super.onLoadSuccess(view);
                    HashMap map = new HashMap();
                    if (RoomContext.vo1() != null) {
                        map.put(Scene.SCENE_SERVICE, RoomContext.vo1().Yl1().getValue().getSceneName());
                    }
                    map.put("stage", "close_page_show_time");
                    map.put("status_code", ProfileManager.VERSION);
                    this.LIZ.getClass();
                    C1450030njC.AV(map);
                }

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadFail(View view, String str, String str2) {
                    super.onLoadFail(view, str, str2);
                    HashMap map = new HashMap();
                    if (RoomContext.vo1() != null) {
                        map.put(Scene.SCENE_SERVICE, RoomContext.vo1().Yl1().getValue().getSceneName());
                    }
                    map.put("stage", "close_page_show_time");
                    map.put("status_code", "0");
                    this.LIZ.getClass();
                    C1450030njC.AV(map);
                }
            });
            this.j = hybridCard;
            if (this.f3338m && hybridCard != null) {
                hybridCard.load(null, null);
            }
        }
    }

    public final void BV(FragmentActivity fragmentActivity, Room room) {
        AnchorData anchorData;
        Uri uri;
        String queryParameter;
        this.f = room;
        this.l = room.finish_url;
        if (this.f3338m && (anchorData = room.anchorData) != null && !TextUtils.isEmpty(anchorData.getFinishSchema())) {
            String finishSchema = this.f.anchorData.getFinishSchema();
            this.l = finishSchema;
            try {
                try {
                    if (this.f.visibilityRange == 11 && (queryParameter = (uri = Uri.parse(finishSchema)).getQueryParameter("url")) != null) {
                        C1440650nU4 c1440650nU4 = new C1440650nU4(queryParameter);
                        c1440650nU4.LIZIZ("is_try_live", 1);
                        this.l = C5789027k.LIZIZ(uri, c1440650nU4.LJ()).toString();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.new33", "sed", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("NewLiveBroadcastEndFragment", "parse finish_schema error", e);
                }
            } finally {
                xV(fragmentActivity, this.l, true);
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        InterfaceC1450060njF interfaceC1450060njFBroadcastFloatWindowManager;
        boolean z;
        super.onViewCreated(view, bundle);
        if (this.f != null && !TextUtils.isEmpty(this.l)) {
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C0B9R.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30(this, 462));
            this.c = (FrameLayout) findViewById(R.id._3q_res_0x7f0a04f9);
            this.e = findViewById(R.id.y0n);
            View viewFindViewById = findViewById(R.id.ong);
            this.d = viewFindViewById;
            viewFindViewById.getBackground().setAlpha(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS67S0100000_30(this, 50));
            this.d.setVisibility(0);
            LiveAccessibilityHelper.LIZ(this.d, C1621630sBy.LJJIII(R.string.__res_0x7f119181));
            if (this.f3338m && (this.j != null || (this.k != null && C634230OnS.LIZ.getValue().booleanValue()))) {
                uV();
            } else {
                xV(getContext(), this.f.finish_url, false);
                uV();
                HybridCard hybridCard = this.j;
                if (hybridCard != null) {
                    hybridCard.load(null, null);
                }
            }
            if (ServiceManager.getService(IBrowserService.class) != null) {
                this.n.add(((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).registerJsEventSubscriber("live_broadcast_end_event").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 463)));
            }
            if (ServiceManager.getService(IBrowserService.class) != null) {
                this.n.add(((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).registerJsEventSubscriber("live_close_page_loaded").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 464)));
            }
            HashMap map = new HashMap();
            if (C07S2.LIZ.getValue().booleanValue() && (interfaceC1450060njFBroadcastFloatWindowManager = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).broadcastFloatWindowManager()) != null) {
                if (interfaceC1450060njFBroadcastFloatWindowManager.LIZ() && LivePluginProperties.LIVE_BROADCAST_WINDOW_CLICK.LIZ().booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && System.currentTimeMillis() - LivePluginProperties.LIVE_BROADCAST_WINDOW_ENABLE_TIME.LIZ().longValue() > new SSettingKey<Integer>() { // from class: X.0njE
                }.getValue().intValue()) {
                    map.put("is_valid_mini_window_switch_on", ProfileManager.VERSION);
                } else {
                    map.put("is_valid_mini_window_switch_on", "0");
                }
                map.put("mini_window_live_times", String.valueOf(interfaceC1450060njFBroadcastFloatWindowManager.LIZJ()));
                map.put("mini_window_live_duration_ms", String.valueOf(interfaceC1450060njFBroadcastFloatWindowManager.LIZLLL()));
            }
            PaidLiveData paidLiveData = this.f.paidLiveData;
            if (paidLiveData != null) {
                i = paidLiveData.paidType;
            } else {
                i = 0;
            }
            map.put("is_paidlive", String.valueOf(i));
            if (this.f.isPaidRoom() && this.f.paidLiveData.getTicketSession() != null) {
                map.put("ticket_id", String.valueOf(this.f.paidLiveData.getTicketSession().getTicketId()));
                map.put("ticket_name", String.valueOf(this.f.paidLiveData.getTicketSession().getTitle()));
            }
            C2359291HGy.LIZLLL().sendLog("live_over", map, Room.class);
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("close_anchor_live_room");
            C1773706qK.LIZIZ();
            this.f.getOwner().getIdStr();
            String.valueOf(this.f.getId());
            this.f.getStreamType();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bce, viewGroup, false);
    }

    public final void xV(Context context, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        Room room = this.f;
        if (room != null) {
            map.put(Scene.SCENE_SERVICE, room.getStreamType().getSceneName());
        }
        map.put("stage", "close_page_start_load_time");
        String queryParameter = Uri.parse(str).getQueryParameter("url");
        boolean zIsEmpty = TextUtils.isEmpty(queryParameter);
        if (z && !zIsEmpty) {
            Uri uriLIZIZ = C5790027l.LIZIZ(Uri.parse(str), "url", wV(queryParameter).toString());
            CV(uriLIZIZ);
            AV(map);
            if (C634230OnS.LIZ.getValue().booleanValue()) {
                IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                if (iBroadcastService != null) {
                    this.k = iBroadcastService.loadAnnieXWebKit(context, uriLIZIZ, "live_broadcast_end", null, null, null, null);
                    return;
                }
                return;
            }
            zV(context, uriLIZIZ);
            return;
        }
        Uri uriWV = wV(str);
        CV(uriWV);
        Uri uriCreateH5SchemeByUrl = AnnieHelper.createH5SchemeByUrl(uriWV.toString());
        AV(map);
        if (C634230OnS.LIZ.getValue().booleanValue()) {
            IBroadcastService iBroadcastService2 = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
            if (iBroadcastService2 == null) {
                return;
            }
            this.k = iBroadcastService2.loadAnnieXWebKit(context, uriCreateH5SchemeByUrl, "live_broadcast_end", null, null, null, null);
            return;
        }
        zV(context, uriCreateH5SchemeByUrl);
    }
}
