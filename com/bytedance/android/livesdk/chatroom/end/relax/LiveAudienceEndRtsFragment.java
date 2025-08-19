package com.bytedance.android.livesdk.chatroom.end.relax;

import X.C04YA;
import X.C071K;
import X.C071L;
import X.C0B29;
import X.C1503405np;
import X.C1615680s2N;
import X.C1631380sRh;
import X.C1634230sWI;
import X.C274780Aj3;
import X.C278480Ap1;
import X.C278650ApI;
import X.C925500a5B;
import X.C929940aCL;
import X.C940820aTt;
import X.C946920adj;
import X.C946930adk;
import X.C947000adr;
import X.C947040adv;
import X.C947050adw;
import X.C947110ae2;
import X.C947120ae3;
import X.C947130ae4;
import X.C947190aeA;
import X.C947650aeu;
import X.C949970aie;
import X.C950020aij;
import X.InterfaceC1129004Mz;
import X.InterfaceC1407340mcL;
import X.InterfaceC1766906pE;
import X.InterfaceC918970Zue;
import X.InterfaceC919620Zvh;
import X.InterfaceC947270aeI;
import X.InterfaceC947430aeY;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment;
import com.bytedance.android.livesdk.chatroom.end.salamander.host.RTSLiveEndFetchService;
import com.bytedance.android.livesdk.chatroom.end.salamander.host.RTSLiveEndLiveService;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.LIVE_CELL_CHANNEL_GUIDE_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_CLOSE_PAGE_XTAB_GUIDE_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_DISABLE_END_PAGE_AUTO_PLAY;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_SERVER_CONTROL_MSEQ_USERS;
import com.bytedance.android.livesdk.config.LIVE_END_DYNAMIC;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_COUNT_DOWN;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_DISABLE_SCREEN_ON;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_WINDOW_CARD_NEW_TYPE;
import com.bytedance.android.livesdk.config.LIVE_FINISH_URGE_LIVE_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_PAID_LIVE_TEMP_WATCH_CONFIG;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.urge.IExternalGiftService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.salamander.endlive.IndexKt;
import com.bytedance.salamander.endlive.LogClass;
import com.google.gson.Gson;
import com.relax.RelaxView;
import com.relax.relaxframework.RelaxInstance;
import com.relax.relaxframework.RxPageImpl;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.TimeZone;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes16.dex */
public final class LiveAudienceEndRtsFragment extends C04YA implements InterfaceC1129004Mz, InterfaceC1766906pE, ILiveAudienceEndFragment, InterfaceC1407340mcL {
    public final C947000adr c;
    public final Map<Integer, View> d;
    public DataCenter e;
    public Room f;
    public Function0<Boolean> g;
    public String h;
    public Bundle j;
    public boolean k;
    public C949970aie l;

    /* renamed from: m, reason: collision with root package name */
    public C947110ae2 f6273m;
    public int n;
    public C947190aeA o;
    public RTSLiveEndLiveService p;
    public RTSLiveEndFetchService q;
    public final CompositeDisposable r;
    public final LinkedList<C940820aTt> s;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/end/relax/LiveAudienceEndRtsFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveAudienceEndRtsFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a206";
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void onHideInteractionFragment() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final Room getCurRoom() {
        return this.f;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final boolean fragmentIsVisible() {
        return isVisible();
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final View backToMainView() {
        View view = getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hp__res_0x7f0a35d0);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void onHideFragment() {
        Function0<Unit> function0;
        RTSLiveEndLiveService rTSLiveEndLiveService = this.p;
        if (rTSLiveEndLiveService != null && (function0 = rTSLiveEndLiveService.LJIIJJI) != null) {
            function0.invoke();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        Function0<Unit> function0;
        super.onResume();
        RTSLiveEndLiveService rTSLiveEndLiveService = this.p;
        if (rTSLiveEndLiveService != null && (function0 = rTSLiveEndLiveService.LJIILIIL) != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void onShowFragment() {
        Function0<Unit> function0;
        RTSLiveEndLiveService rTSLiveEndLiveService = this.p;
        if (rTSLiveEndLiveService != null && (function0 = rTSLiveEndLiveService.LJIIL) != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC1129004Mz
    public final boolean onBackPressed() {
        Function0<Boolean> function0 = this.g;
        if (function0 == null || !function0.invoke().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService != null) {
            iMiddlewareLiveService.unRegisterUgDialog(this);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Long l;
        super.onDestroyView();
        ((LinkedHashMap) this.d).clear();
        this.r.clear();
        RTSLiveEndFetchService rTSLiveEndFetchService = this.q;
        if (rTSLiveEndFetchService != null && (l = rTSLiveEndFetchService.LJ) != null) {
            TypeIntrinsics.asMutableMap(C950020aij.LIZ).remove(l);
            TypeIntrinsics.asMutableMap(C950020aij.LIZIZ).remove(rTSLiveEndFetchService.LJ);
            TypeIntrinsics.asMutableMap(C947040adv.LIZ).remove(rTSLiveEndFetchService.LJ);
            TypeIntrinsics.asMutableMap(C0B29.LIZ).remove(rTSLiveEndFetchService.LJ);
        }
        RTSLiveEndLiveService rTSLiveEndLiveService = this.p;
        if (rTSLiveEndLiveService != null) {
            rTSLiveEndLiveService.LJJIFFI();
        }
        C949970aie c949970aie = this.l;
        if (c949970aie != null) {
            c949970aie.LIZ.destroy();
            c949970aie.LIZIZ.getRendererFunction().LJJJJJL();
            c949970aie.LIZIZ.getMediaQuery().LIZ();
        }
        this.l = null;
        this.q = null;
        this.p = null;
        this.o = null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void hT(int i) {
        this.n = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void setDataCenter(DataCenter dataCenter) {
        this.e = dataCenter;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void setMicRoomNotLoyalUser(boolean z) {
        this.k = z;
    }

    public LiveAudienceEndRtsFragment(C947000adr performanceLogger) {
        Intrinsics.checkNotNullParameter(performanceLogger, "performanceLogger");
        this.c = performanceLogger;
        this.d = new LinkedHashMap();
        this.r = new CompositeDisposable();
        this.s = new LinkedList<>();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        DataCenter dataCenter = this.e;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_live_end_fragment_visible", Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC1407340mcL
    public final void LE(Boolean bool) {
        RTSLiveEndLiveService rTSLiveEndLiveService;
        boolean zBooleanValue = bool.booleanValue();
        if (this.s.isEmpty()) {
            return;
        }
        while (!this.s.isEmpty()) {
            C940820aTt c940820aTtPop = this.s.pop();
            if (c940820aTtPop.LIZJ == 2 && zBooleanValue && (rTSLiveEndLiveService = this.p) != null) {
                rTSLiveEndLiveService.LJJI(c940820aTtPop.LIZIZ, false);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [X.0ae6] */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.0adY] */
    /* JADX WARN: Type inference failed for: r14v1, types: [X.0adm] */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        final String idStr;
        String idStr2;
        String secUid;
        Long l;
        Window window;
        super.onCreate(bundle);
        if (this.f == null) {
            return;
        }
        Boolean value = LIVE_END_PAGE_DISABLE_SCREEN_ON.INSTANCE.getValue();
        if (value != null) {
            value.booleanValue();
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 128);
            }
        }
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(LiveEvent.class);
        C1631380sRh c1631380sRhLIZLLL = C1634230sWI.LIZLLL(this);
        Intrinsics.checkNotNullExpressionValue(c1631380sRhLIZLLL, "bind(...)");
        ((InterfaceC918970Zue) observableLIZIZ.as(c1631380sRhLIZLLL)).LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 153), 53));
        if (this.f != null) {
            String str = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).getMap().get("enter_method");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).getMap().get("enter_from_merge");
            if (str3 != null) {
                str2 = str3;
            }
            this.q = new RTSLiveEndFetchService(this.e, this, getContext(), this.c);
            Room room = this.f;
            Intrinsics.checkNotNull(room);
            final long roomId = room.getRoomId();
            Room room2 = this.f;
            Intrinsics.checkNotNull(room2);
            User owner = room2.getOwner();
            C947110ae2 c947110ae2 = null;
            if (owner != null) {
                idStr = owner.getIdStr();
            } else {
                idStr = null;
            }
            getContext();
            final String str4 = str;
            final String str5 = str2;
            final ?? r13 = new Object(roomId, idStr, str4, str5) { // from class: X.0ae6
                {
                    Intrinsics.checkNotNullParameter(str4, "enterMethod");
                    Intrinsics.checkNotNullParameter(str5, "enterFromMerge");
                }
            };
            boolean z = this.k;
            Room room3 = this.f;
            Intrinsics.checkNotNull(room3);
            long roomId2 = room3.getRoomId();
            Room room4 = this.f;
            Intrinsics.checkNotNull(room4);
            User owner2 = room4.getOwner();
            if (owner2 != null) {
                idStr2 = owner2.getIdStr();
            } else {
                idStr2 = null;
            }
            Room room5 = this.f;
            Intrinsics.checkNotNull(room5);
            User owner3 = room5.getOwner();
            if (owner3 != null) {
                secUid = owner3.getSecUid();
            } else {
                secUid = null;
            }
            long rawOffset = TimeZone.getDefault().getRawOffset() / 1000;
            getContext();
            final C947050adw c947050adw = new C947050adw(idStr2, secUid, str2, roomId2, rawOffset, z);
            final RTSLiveEndFetchService rTSLiveEndFetchService = this.q;
            Intrinsics.checkNotNull(rTSLiveEndFetchService);
            new Object(c947050adw, r13, rTSLiveEndFetchService) { // from class: X.0ae1
                public InterfaceC947090ae0 LIZ;

                {
                    Intrinsics.checkNotNullParameter(c947050adw, "fetchParams");
                    Intrinsics.checkNotNullParameter(r13, "fetchSaasParams");
                    Intrinsics.checkNotNullParameter(rTSLiveEndFetchService, "fetchService");
                    this.LIZ = rTSLiveEndFetchService;
                    InterfaceC947090ae0 interfaceC947090ae0 = this.LIZ;
                    if (interfaceC947090ae0 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fetchService");
                        interfaceC947090ae0 = null;
                    }
                    interfaceC947090ae0.LIZ(c947050adw);
                }
            };
            long jCurrentTimeMillis = System.currentTimeMillis();
            AnnieX annieX = AnnieX.INSTANCE;
            Context applicationContext = requireContext().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            annieX.getClass();
            AnnieX.LIZJ((Application) applicationContext);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.c.getClass();
            C947000adr.LIZIZ(jCurrentTimeMillis2 - jCurrentTimeMillis);
            Room room6 = this.f;
            Intrinsics.checkNotNull(room6);
            C947130ae4 c947130ae4 = new C947130ae4(room6, this.e);
            c947130ae4.LIZLLL = this.k;
            c947130ae4.LJ = this.n;
            Room room7 = this.f;
            Intrinsics.checkNotNull(room7);
            C947110ae2 c947110ae22 = new C947110ae2(room7, this.e);
            this.f6273m = c947110ae22;
            c947110ae22.LIZLLL = c947130ae4;
            Room room8 = this.f;
            Intrinsics.checkNotNull(room8);
            C278650ApI c278650ApI = new C278650ApI(room8);
            C947120ae3 c947120ae3 = new C947120ae3();
            C925500a5B c925500a5B = new C925500a5B();
            C929940aCL c929940aCL = new C929940aCL();
            C947110ae2 c947110ae23 = this.f6273m;
            if (c947110ae23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rtsLiveBaseInfo");
                c947110ae23 = null;
            }
            c947110ae23.getClass();
            c947110ae23.LIZJ = c278650ApI;
            C947110ae2 c947110ae24 = this.f6273m;
            if (c947110ae24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rtsLiveBaseInfo");
                c947110ae24 = null;
            }
            c947110ae24.getClass();
            c947110ae24.LIZIZ = c947120ae3;
            C947110ae2 c947110ae25 = this.f6273m;
            if (c947110ae25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rtsLiveBaseInfo");
                c947110ae25 = null;
            }
            c947110ae25.getClass();
            c947110ae25.LIZ = c925500a5B;
            C947110ae2 c947110ae26 = this.f6273m;
            if (c947110ae26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rtsLiveBaseInfo");
                c947110ae26 = null;
            }
            c947110ae26.getClass();
            c947110ae26.LJ = c929940aCL;
            ?? r132 = new InterfaceC947430aeY() { // from class: X.0adY
                public final Map<String, Object> LIZ;
                public final int LIZIZ;

                @Override // X.InterfaceC947430aeY
                public final Map<String, Object> getSettings() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC947430aeY
                public final int getStatusBarHeight() {
                    return this.LIZIZ;
                }

                {
                    int iRound;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    this.LIZ = linkedHashMap;
                    if (C1503405np.LIZJ()) {
                        iRound = Math.round(C1621630sBy.LJJIJ(ScreenUtils.LIZJ())) + 22;
                    } else {
                        iRound = 35;
                    }
                    this.LIZIZ = iRound;
                    LIVE_FINISH_URGE_LIVE_CONFIG live_finish_urge_live_config = LIVE_FINISH_URGE_LIVE_CONFIG.INSTANCE;
                    linkedHashMap.put("live_finish_urge_live_config", MapsKt__MapsKt.mapOf(TuplesKt.to("live_finish_urge_live_enable", Boolean.valueOf(live_finish_urge_live_config.getValue().getEnable())), TuplesKt.to("live_finish_urge_live_gift_schema", live_finish_urge_live_config.getValue().getSchema())));
                    linkedHashMap.put("live_cell_channel_guide_config", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("finish_tablive_enable", Boolean.valueOf(LIVE_CELL_CHANNEL_GUIDE_CONFIG.INSTANCE.getValue().getFinish_tablive_enable()))));
                    linkedHashMap.put("live_end_page_count_down", LIVE_END_PAGE_COUNT_DOWN.INSTANCE.getValue());
                    linkedHashMap.put("live_close_page_xtab_guide_enable", LIVE_CLOSE_PAGE_XTAB_GUIDE_ENABLE.INSTANCE.getValue());
                    linkedHashMap.put("live_end_dynamic", LIVE_END_DYNAMIC.INSTANCE.getValue());
                    linkedHashMap.put("live_paid_live_temp_watch", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("replay_generating_url", LIVE_PAID_LIVE_TEMP_WATCH_CONFIG.INSTANCE.getValue().LIZJ())));
                    linkedHashMap.put("live_end_page_window_card_new_type", LIVE_END_PAGE_WINDOW_CARD_NEW_TYPE.INSTANCE.getValue());
                    linkedHashMap.put("live_disable_end_page_auto_play", LIVE_DISABLE_END_PAGE_AUTO_PLAY.INSTANCE.getValue());
                    C1131104Nu c1131104Nu = C1131104Nu.LIZ;
                    linkedHashMap.put("live_countdown_config", MapsKt__MapsKt.mapOf(TuplesKt.to("countdown_to_next", Boolean.valueOf(c1131104Nu.getValue().LIZLLL())), TuplesKt.to("action_type_limit", Boolean.valueOf(c1131104Nu.getValue().LIZ())), TuplesKt.to("countdown_delay_time", Long.valueOf(c1131104Nu.getValue().LIZIZ())), TuplesKt.to("countdown_time", Long.valueOf(c1131104Nu.getValue().LIZJ())), TuplesKt.to("live_entrance_list", c1131104Nu.getValue().LJ())));
                    linkedHashMap.put("live_enable_server_control_mseq_users", LIVE_ENABLE_SERVER_CONTROL_MSEQ_USERS.INSTANCE.getValue());
                    linkedHashMap.put("live_announcement_end_page_audience_opt", C946910adi.LIZ.getValue());
                    linkedHashMap.put("live_announcement_push_chek_new", C941000aUB.LIZ.getValue());
                    linkedHashMap.put("live_end_page_guide_opt", C946920adj.LIZ.getValue());
                    linkedHashMap.put("live_initiative_watch_integration_style", C946890adg.LIZ.getValue());
                    linkedHashMap.put("live_appointment_open_push_use_ug_type", C946880adf.LIZ.getValue());
                    linkedHashMap.put("live_end_recommend_log_live_show_new", new SettingKey<Boolean>() { // from class: X.0adh
                        {
                            Boolean bool = Boolean.FALSE;
                            Boolean bool2 = Boolean.TRUE;
                        }
                    }.getValue());
                }
            };
            DataCenter dataCenter = this.e;
            if (dataCenter != null && (l = (Long) dataCenter.get("room_first_frame_time", (String) (-1L))) != null) {
                l.longValue();
            }
            ?? r14 = new InterfaceC947270aeI() { // from class: X.0adm
                @Override // X.InterfaceC947270aeI
                public final void LJII(Context context) {
                    LiveAccessibilityHelper.LJIILL(context, "关注成功");
                }

                @Override // X.InterfaceC947270aeI
                public final void LIZIZ(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    ToastUtil.centerToast(text);
                }

                @Override // X.InterfaceC947270aeI
                public final void LJIIIIZZ(Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(map, "map");
                    C0BTH.LIZJ(map);
                }

                @Override // X.InterfaceC947270aeI
                public final String LJIIIZ(C947240aeF c947240aeF) {
                    String json = GsonProtectorUtils.toJson(new Gson(), c947240aeF);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    return json;
                }

                @Override // X.InterfaceC947270aeI
                public final void LJIIJJI(Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(map, "map");
                    C0BTH.LIZ.getClass();
                    C0BTH.LJ(map);
                }

                @Override // X.InterfaceC947270aeI
                public final boolean LJI(Room room9) {
                    Intrinsics.checkNotNullParameter(room9, "room");
                    IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class);
                    if (iMiddlewareMicRoomService == null || !iMiddlewareMicRoomService.isMicRoom(room9)) {
                        return false;
                    }
                    return true;
                }

                public static Object[] LIZ(ArrayList arrayList) {
                    Object obj;
                    if (arrayList != null) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String value2 = ((LogClass) it.next()).getValue();
                            if (Intrinsics.areEqual(value2, LogClass.Room.getValue())) {
                                obj = Room.class;
                            } else if (Intrinsics.areEqual(value2, LogClass.IRoom.getValue())) {
                                obj = IRoom.class;
                            } else if (Intrinsics.areEqual(value2, LogClass.Follow.getValue())) {
                                obj = FollowLog.class;
                            } else if (Intrinsics.areEqual(value2, LogClass.PageSource.getValue())) {
                                obj = C274780Aj3.class;
                            } else if (Intrinsics.areEqual(value2, LogClass.LiveShare.getValue())) {
                                obj = LiveShareLog.class;
                            } else if (Intrinsics.areEqual(value2, LogClass.PadLoggerData.getValue())) {
                                obj = C1777606qx.class;
                            } else {
                                obj = Unit.INSTANCE;
                            }
                            arrayList2.add(obj);
                        }
                        Object[] array = arrayList2.toArray(new Object[0]);
                        if (array != null) {
                            return array;
                        }
                    }
                    return new Object[0];
                }

                @Override // X.InterfaceC947270aeI
                public final void LIZJ(String appointmentId, Context context) {
                    Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
                    ((IMiddlewareAnnouncementService) ServiceManager.LJIIJ(IMiddlewareAnnouncementService.class)).removeAudienceAnnounceCalendar(context, appointmentId);
                }

                @Override // X.InterfaceC947270aeI
                public final void LJFF(Room room9, Map<String, String> map) {
                    C07P7 c07p7PaidLiveUtils;
                    Intrinsics.checkNotNullParameter(map, "map");
                    InterfaceC18559078o interfaceC18559078o = (InterfaceC18559078o) ServiceManager.getService(InterfaceC18559078o.class);
                    if (interfaceC18559078o != null && (c07p7PaidLiveUtils = interfaceC18559078o.paidLiveUtils()) != null) {
                        c07p7PaidLiveUtils.LJIILJJIL(room9, map);
                    }
                }

                @Override // X.InterfaceC947270aeI
                public final void LIZLLL(long j, String enterFromMerge, boolean z2, Function0 onSuccess) {
                    Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                    Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                    ((IMiddlewareAnnouncementService) ServiceManager.LJIIJ(IMiddlewareAnnouncementService.class)).subscribeAnnouncementOpt(j, enterFromMerge, "live_end", z2, "10042", onSuccess);
                }

                @Override // X.InterfaceC947270aeI
                public final void LJ(String eventName, Map<String, String> params, ArrayList<LogClass> arrayList, Object obj) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                    MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                    SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                    spreadBuilder.add(obj);
                    spreadBuilder.addSpread(LIZ(arrayList));
                    middlewareLiveLoggerInst.sendLog(eventName, params, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
                }

                @Override // X.InterfaceC947270aeI
                public final void LJIIJ(String eventName, Map<String, String> params, ArrayList<LogClass> arrayList, Object obj) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                    MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                    SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                    spreadBuilder.add(obj);
                    spreadBuilder.addSpread(LIZ(arrayList));
                    middlewareLiveLoggerInst.sendLog(eventName, params, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
                }

                /* JADX WARN: Removed duplicated region for block: B:8:0x001e A[PHI: r5
                  0x001e: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:7:0x001c, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.InterfaceC947270aeI
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJIILIIL(int r11, com.bytedance.android.live.base.model.user.User r12, java.util.Map r13, java.util.ArrayList r14, android.content.Context r15) {
                    /*
                        r10 = this;
                        r7 = 18
                        java.lang.String r0 = "logParams"
                        r8 = r13
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.Class<com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService> r0 = com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService.class
                        com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                        com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService r1 = (com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService) r1
                        long r3 = (long) r11
                        java.lang.String r6 = ""
                        if (r12 == 0) goto L1b
                        java.lang.String r5 = r12.getIdStr()
                        if (r5 != 0) goto L1e
                    L1b:
                        r5 = r6
                        if (r12 == 0) goto L25
                    L1e:
                        java.lang.String r0 = r12.getNickName()
                        if (r0 == 0) goto L25
                        r6 = r0
                    L25:
                        java.lang.String r0 = "null cannot be cast to non-null type java.util.ArrayList<kotlin.Int>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r14, r0)
                        java.util.List r9 = kotlin.collections.CollectionsKt.toList(r14)
                        r2 = r15
                        r1.addAudienceAnnounceCalendar(r2, r3, r5, r6, r7, r8, r9)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C946950adm.LJIILIIL(int, com.bytedance.android.live.base.model.user.User, java.util.Map, java.util.ArrayList, android.content.Context):void");
                }

                @Override // X.InterfaceC947270aeI
                public final void LJIIL(String scheme, String title, Room room9, final Function0<Unit> function0, Context context) {
                    String ownerUserIdString;
                    User owner4;
                    String secUid2;
                    Intrinsics.checkNotNullParameter(scheme, "scheme");
                    Intrinsics.checkNotNullParameter(title, "title");
                    IExternalGiftService iExternalGiftService = (IExternalGiftService) ServiceManager.LJIIJ(IExternalGiftService.class);
                    Intrinsics.checkNotNull(context);
                    InterfaceC946940adl interfaceC946940adlCreateLynxUrgeGiftPanel = iExternalGiftService.createLynxUrgeGiftPanel(context, scheme);
                    interfaceC946940adlCreateLynxUrgeGiftPanel.setTitle(title);
                    String currentUserIdStr = C1423605ax.LIZIZ().getCurrentUserIdStr();
                    Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                    interfaceC946940adlCreateLynxUrgeGiftPanel.setUserId(currentUserIdStr);
                    String str6 = "";
                    if (room9 == null || (ownerUserIdString = room9.getOwnerUserIdString()) == null) {
                        ownerUserIdString = "";
                    }
                    interfaceC946940adlCreateLynxUrgeGiftPanel.setToUserId(ownerUserIdString);
                    if (room9 != null && (owner4 = room9.getOwner()) != null && (secUid2 = owner4.getSecUid()) != null) {
                        str6 = secUid2;
                    }
                    interfaceC946940adlCreateLynxUrgeGiftPanel.setToUserSecId(str6);
                    interfaceC946940adlCreateLynxUrgeGiftPanel.setCallback(new InterfaceC647430PKw() { // from class: X.0ado
                        @Override // X.InterfaceC647430PKw
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC647430PKw
                        public final void onCancel() {
                        }

                        @Override // X.InterfaceC647430PKw
                        public final void onSuccess() {
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    });
                    Activity activityLIZ = C1295704vQ.LIZ(context);
                    if (!(activityLIZ instanceof FragmentActivity)) {
                        return;
                    }
                    interfaceC946940adlCreateLynxUrgeGiftPanel.asFragment().show(((FragmentActivity) activityLIZ).getSupportFragmentManager(), "UrgeGiftPanel");
                }
            };
            this.p = new RTSLiveEndLiveService(this.e, this.r, getContext(), this.c, this.s);
            C947110ae2 c947110ae27 = this.f6273m;
            if (c947110ae27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rtsLiveBaseInfo");
            } else {
                c947110ae2 = c947110ae27;
            }
            RTSLiveEndLiveService rTSLiveEndLiveService = this.p;
            Intrinsics.checkNotNull(rTSLiveEndLiveService);
            this.o = new C947190aeA(c947110ae2, r132, r14, rTSLiveEndLiveService, getContext());
        } else {
            new ALambdaS853S0100000_22(this, 358);
        }
        if (C1503405np.LIZIZ && C1503405np.LIZJ) {
            Window window2 = requireActivity().getWindow();
            Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
            C071L c071l = C071K.LIZJ;
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
            if (C1503405np.LIZJ()) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                c071l.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
                window2.setStatusBarColor(0);
            } else {
                Bundle bundle2 = this.j;
                if (bundle2 == null || !bundle2.getBoolean("enter_from_detail_live", false)) {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                    int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2));
                    c071l.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-1025));
                    window2.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                }
            }
        }
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService != null) {
            iMiddlewareLiveService.registerUgDialog(this);
        }
    }

    @Override // X.InterfaceC1766906pE
    public final void TO(ILiveRecordService.PublishStatus status, int i) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == ILiveRecordService.PublishStatus.PUBLISH_FINISH) {
            ToastUtil.centerToast(R.string.__res_0x7f11a440);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (C946920adj.LIZ.getValue().booleanValue()) {
            ImageModel imageModel = new ImageModel();
            imageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf(C946930adk.LIZ.getValue()));
            C1615680s2N.LJIIJJI(view.getContext()).LJII(ImageUtil.LIZ(imageModel));
        }
        ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).onLiveEnd();
        RTSLiveEndLiveService rTSLiveEndLiveService = this.p;
        if (rTSLiveEndLiveService != null) {
            rTSLiveEndLiveService.LJFF = this.j;
            rTSLiveEndLiveService.getClass();
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0ae5] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        RelaxView relaxView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3e67, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.end.relax.LiveCustomRtsViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, new RelativeLayout.LayoutParams(-1, -1));
        Context context = getContext();
        C947650aeu c947650aeu = new C947650aeu();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        c947650aeu.LIZ.addBehaviors(new RelaxUIBehaviorManager(contextRequireContext).create());
        this.l = new C949970aie(context, c947650aeu);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        C949970aie c949970aie = this.l;
        if (c949970aie != null) {
            relaxView = c949970aie.LIZ;
        } else {
            relaxView = null;
        }
        viewGroup2.addView(relaxView, layoutParams);
        C949970aie c949970aie2 = this.l;
        if (c949970aie2 != null) {
            Function2<C947190aeA, RelaxInstance, RxPageImpl> function2 = IndexKt.LIZIZ;
            Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any, com.relax.relaxframework.RelaxInstance, kotlin.Unit>");
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2);
            final Function2<C947190aeA, RelaxInstance, RxPageImpl> function22 = function2;
            ?? r2 = new Object(function22) { // from class: X.0ae5
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(function22, "function");
                    this.LIZ = function22;
                }

                public final /* synthetic */ void LIZ(Object obj, RelaxInstance relaxInstance) {
                    this.LIZ.invoke(obj, relaxInstance);
                }
            };
            C947190aeA c947190aeA = this.o;
            Intrinsics.checkNotNull(c947190aeA);
            r2.LIZ(c947190aeA, c949970aie2.LIZIZ);
        }
        return viewGroup2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void setData(Room room, Function0<Boolean> function0, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.f = room;
        this.g = function0;
        this.h = str;
        this.j = bundle;
        InterfaceC919620Zvh interfaceC919620ZvhBackToRoomDataUtil = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).backToRoomDataUtil();
        Bundle arguments = getArguments();
        interfaceC919620ZvhBackToRoomDataUtil.getClass();
        C278480Ap1.LIZIZ(arguments);
    }
}
