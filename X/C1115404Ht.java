package X;

import Y.AConsumerS90S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS151S0300000_2;
import Y.AObjectS281S0000000_2;
import Y.AObjectS485S0100000_2;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.widget.RevFeedViewHandleWidget;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.04Ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1115404Ht extends AbstractC1132304Og<C1120204Jp> {
    public FrameLayout b;
    public ImageView c;
    public long d;
    public long e;
    public boolean f;
    public String g;
    public String h;
    public String i;
    public String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1178m;
    public String n;
    public String o;
    public boolean p;
    public boolean q;
    public C04IW r;
    public C1116504Ie s;

    @Override // X.C04Q5
    public final String LIZ() {
        return "RoomDataConst_live_room_rev_container_context";
    }

    @Override // X.C04Q5
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C1120204Jp();
    }

    public final boolean LJIILL(String str) {
        RevFeedViewHandleWidget revFeedViewHandleWidget = ((C1120204Jp) this.a).LIZLLL;
        if (revFeedViewHandleWidget == null) {
            return false;
        }
        return revFeedViewHandleWidget.LIZ(str);
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib context) {
        this.r = C04IU.LIZJ(context);
        this.s = C04IU.LJFF(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIL(C1116204Ib c1116204Ib) {
        RevFeedViewHandleWidget revFeedViewHandleWidget = ((C1120204Jp) this.a).LIZLLL;
        if (revFeedViewHandleWidget != null) {
            revFeedViewHandleWidget.LIZLLL.clear();
        }
        DataCenter dataCenter = c1116204Ib.LJIIZILJ;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_enter_room_pop_type", "");
            this.j = null;
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(C1116204Ib c1116204Ib) {
        if (!this.r.LJIIIZ) {
            ((InterfaceC1116404Id) c1116204Ib.LIZ(InterfaceC1116404Id.class)).registerRxBus(LiveEvent.class, new AConsumerS90S0100000_2(this, 40));
        }
        c1116204Ib.LJ("data_rev_enter_room_status_view_mock", new AObjectS142S0100000_2(this, 21));
        c1116204Ib.LJ("cmd_video_gift_start", new AObjectS142S0100000_2(this, 22));
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJ(C1116204Ib c1116204Ib) {
        long j;
        C04S6 c04s6;
        C04IW c04iwLIZJ = C04IU.LIZJ(c1116204Ib);
        C04S7 c04s7 = ((C1120204Jp) this.a).LIZJ;
        RoomSession roomSession = c04iwLIZJ.LIZLLL;
        c04s7.LIZIZ = true;
        c04s7.LIZLLL = null;
        if (roomSession != null) {
            j = roomSession.LJIIL;
        } else {
            j = 0;
        }
        if (!c04s7.LIZJ && (c04s6 = c04s7.LIZ) != null) {
            c04s7.LIZJ = true;
            c04s6.LIZ(j);
        }
        RoomContext roomContextLIZJ = C04IB.LIZJ(c1116204Ib);
        if (c1116204Ib.LJIIJ != null) {
            roomContextLIZJ.mo1().LIZJ(new AObjectS151S0300000_2(this, roomContextLIZJ, c1116204Ib, 0));
            roomContextLIZJ.to1().LIZJ(new AObjectS485S0100000_2(roomContextLIZJ, 11));
            if (ServiceManager.getService(IHostGameCP.class) != null) {
                Object objLLLL = ((IHostGameCP) ServiceManager.getService(IHostGameCP.class)).LLLL(roomContextLIZJ.mo1().getValue());
                if (objLLLL instanceof C04N0) {
                    roomContextLIZJ.ho1().LIZJ(new AObjectS485S0100000_2(objLLLL, 12));
                }
            }
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJ(C1116204Ib c1116204Ib) {
        String str;
        if (c1116204Ib.LJIILL.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - c1116204Ib.LJIILL.longValue();
            long j = this.e;
            this.e = 0L;
            c1116204Ib.LJIILL = 0L;
            if (j > 0) {
                HashMap map = new HashMap();
                map.put("duration_room", String.valueOf(jCurrentTimeMillis));
                map.put("duration_gift_effect", String.valueOf(j));
                double d = j * 1.0d;
                double d2 = jCurrentTimeMillis;
                map.put("gift_effect_live_ratio", String.valueOf(d / d2));
                if (((Boolean) c1116204Ib.LJIIZILJ.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_anchor", str);
                map.put("room_type", LivePerformanceManager.convertRoomType(this.r.LIZLLL.LJIILLIIL));
                map.put("effect_gift_duration_sum", String.valueOf(0L));
                map.put("effect_gift_live_ratio", String.valueOf((0 * 1.0d) / d2));
                C2359291HGy.LIZLLL().sendLog("livesdk_gift_effect_show_summary", map, Room.class, C274780Aj3.class);
            }
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        this.s.LJIIIZ = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).enterLivePlay(c1116204Ib.LJIIZILJ);
        RoomContext roomContextLIZJ = C04IB.LIZJ(c1116204Ib);
        ((InterfaceC1162304Zu) roomContextLIZJ.L.LIZ(roomContextLIZJ, MiddlewareRoomContext.z8[29])).setValue(c1116204Ib.LIZLLL.getString("feed_resp_from", ""));
        C04S1 c04s1 = new C04S1();
        c04s1.LIZIZ(c1116204Ib.LIZLLL);
        c1116204Ib.LJIIZILJ.lambda$put$1("feed_enter_room_launch_panel", c04s1);
        Bundle bundle = c1116204Ib.LJ;
        if (bundle != null) {
            this.f = bundle.getBoolean("live.intent.extra.OPEN_GIFT_PANEL");
            this.h = bundle.getString("live.intent.extra.OPEN_GIFT_PAGE_TYPE");
            this.g = bundle.getString("live.intent.extra.OPEN_GIFT_PANEL_TYPE");
            this.i = bundle.getString("live.intent.extra.OPEN_GIFT_PANEL_GIFT_ID");
            this.k = bundle.getBoolean("live.intent.extra.OPEN_PROP_PANEL");
            this.l = bundle.getBoolean("live.intent.extra.OPEN_FOLLOW_GUIDE");
            this.f1178m = bundle.getBoolean("live.intent.extra.OPEN_FANS_CLUB_GUIDE");
            this.n = bundle.getString("live.intent.extra.FANS_CLUB_GUIDE_MSG");
            this.o = bundle.getString("live.intent.extra.FANS_CLUB_GUIDE_SOURCE");
            this.j = bundle.getString("pop_type");
            this.p = bundle.getBoolean("live.intent.extra.OPEN_PICK_PROFILE_PANEL");
            this.q = bundle.getBoolean("live.intent.extra.OPEN_PICK_TOP");
        }
        bundle.remove("pop_type");
        bundle.remove("live.intent.extra.FANS_CLUB_GUIDE_SOURCE");
        bundle.remove("live.intent.extra.FANS_CLUB_GUIDE_MSG");
        bundle.remove("live.intent.extra.OPEN_FANS_CLUB_GUIDE");
        bundle.remove("live.intent.extra.OPEN_FOLLOW_GUIDE");
        bundle.remove("live.intent.extra.OPEN_GIFT_PANEL_GIFT_ID");
        bundle.remove("live.intent.extra.OPEN_GIFT_PANEL_TYPE");
        bundle.remove("live.intent.extra.OPEN_GIFT_PAGE_TYPE");
        bundle.remove("live.intent.extra.OPEN_GIFT_PANEL");
        bundle.remove("live.intent.extra.OPEN_PROP_PANEL");
        bundle.remove("live.intent.extra.OPEN_PICK_PROFILE_PANEL");
        bundle.remove("live.intent.extra.OPEN_PICK_TOP");
        c1116204Ib.LJIIZILJ.lambda$put$1("data_enter_room_pop_type", this.j);
        PluginProperty<String> pluginProperty = LivePluginProperties.HAS_SHOW_GIFT_GUIDE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, "");
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) throws NumberFormatException {
        Activity activity;
        long j;
        String strValueOf;
        if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
            this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LJIIJJI, R.id.l3f);
            this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LJIIJJI, R.id.l3g);
            ((C1120204Jp) this.a).LIZLLL = new RevFeedViewHandleWidget(context.LJIIZILJ, this.b, this.c);
            Bundle bundle = context.LIZLLL;
            RevFeedViewHandleWidget revFeedViewHandleWidget = ((C1120204Jp) this.a).LIZLLL;
            if (revFeedViewHandleWidget != null && revFeedViewHandleWidget.LIZIZ(bundle, bundle.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE"))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleRevFeedViewFrameView roomId");
                sb.append(this.r.LIZLLL);
                if (StringBuilderCache.release(sb) == null) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(this.r.LIZLLL.LJIIL);
                }
                ALogger.d("RoomRevBusiness", strValueOf);
            }
            C1116504Ie c1116504IeLJFF = C04IU.LJFF(context);
            ((C1120204Jp) this.a).LIZJ.LIZIZ(context.LJIIJ, context.LJIIZILJ, this.r.LIZLLL, c1116504IeLJFF.LJI, c1116504IeLJFF.LJIIL);
        }
        if (containerLifecycle == ContainerLifecycle.ON_PAUSE) {
            LJIILL("pause");
        }
        int iConvertPageTypeFromString = 0;
        if (containerLifecycle == ContainerLifecycle.ROOM_DISPOSE_CONTEXT) {
            C04S7 c04s7 = ((C1120204Jp) this.a).LIZJ;
            DataCenter dataCenter = context.LJIIZILJ;
            c04s7.LIZIZ = false;
            C04S6 c04s6 = c04s7.LIZ;
            if (c04s6 != null) {
                c04s7.LIZJ = false;
                c04s6.detach();
            }
            if (dataCenter != null) {
                dataCenter.lambda$put$1("DATA_MULTI_REVENUE_PRELOAD_INFO", null);
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            this.f = false;
            this.k = false;
            this.l = false;
            this.f1178m = false;
            this.n = null;
            this.o = null;
            ((C1120204Jp) this.a).LIZJ.LIZ(context.LJIIZILJ);
            if (C1124904Lk.LIZ.getValue().booleanValue()) {
                RevFeedViewHandleWidget revFeedViewHandleWidget2 = ((C1120204Jp) this.a).LIZLLL;
                if (revFeedViewHandleWidget2 != null) {
                    revFeedViewHandleWidget2.LIZLLL.clear();
                }
                DataCenter dataCenter2 = context.LJIIZILJ;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("data_enter_room_pop_type", "");
                    this.j = null;
                }
            }
            ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).removeFastGiftFromMap(this.r.LIZLLL.LJIIL);
            LJIILL("destroy");
            ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).leaveLivePlay(this.s.LJIIIZ);
        }
        if (containerLifecycle == ContainerLifecycle.ON_BACK_PRESSED) {
            LJIILL("leave");
        }
        if (containerLifecycle == ContainerLifecycle.ON_VIEW_MODULE_PREPARED) {
            if (this.k) {
                User user = new User();
                user.setUserId(this.r.LIZLLL.LJIILJJIL);
                ((IGiftCoreService) ServiceManager.getService(IGiftCoreService.class)).openGiftDialog(0, user);
                this.k = false;
            } else if (this.f) {
                Bundle bundle2 = new Bundle();
                Bundle bundle3 = context.LIZLLL;
                if (bundle3 != null && RoomBundleUtilsKt.getEnterLiveExtra(bundle3) != null && !TextUtils.isEmpty(RoomBundleUtilsKt.getEnterLiveExtra(context.LIZLLL).getString("live.intent.extra.extra_GIFT_SHOW_FROM"))) {
                    bundle2.putString("gift_show_from", RoomBundleUtilsKt.getEnterLiveExtra(context.LIZLLL).getString("live.intent.extra.extra_GIFT_SHOW_FROM"));
                }
                User user2 = new User();
                user2.setUserId(this.r.LIZLLL.LJIILJJIL);
                ((IMiddlewareGiftCoreService) ServiceManager.getService(IGiftCoreService.class)).openGiftDialog(user2, bundle2);
                this.f = false;
            } else if (this.p) {
                InterfaceC1123804Kz interfaceC1123804Kz = (InterfaceC1123804Kz) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC1123804Kz.class);
                if (interfaceC1123804Kz != null && (activity = context.LJIIIZ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(interfaceC1123804Kz.LIZ(activity, context.LJIJ, this.q));
                }
                this.q = false;
                this.p = false;
            } else if (this.l) {
                if (context.LJIIIZ != null) {
                    C2536209q1 c2536209q1 = new C2536209q1();
                    c2536209q1.setContent(context.LJIIIZ.getString(R.string.__res_0x7f11a153));
                    RxBus.LIZJ().LIZ(new C1132504Oi(c2536209q1));
                    this.l = false;
                }
            } else if (this.f1178m) {
                if (!TextUtils.isEmpty(this.n)) {
                    RxBus.LIZJ().LIZ(new C1140104Rg(this.n, this.o));
                }
                this.f1178m = false;
                this.n = null;
                this.o = null;
            }
            if (TextUtils.equals(this.j, "gift_panel")) {
                if (!TextUtils.isEmpty(this.i)) {
                    if (!TextUtils.isEmpty(this.h)) {
                        iConvertPageTypeFromString = Integer.parseInt(this.h);
                    } else if (!TextUtils.isEmpty(this.g)) {
                        iConvertPageTypeFromString = GiftPage.convertPageTypeFromString(this.g);
                    }
                    try {
                        j = Long.parseLong(this.i);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.rev31.roo54", "con4sta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        j = 0;
                    }
                    ((IGiftCoreService) ServiceManager.getService(IGiftCoreService.class)).openGiftDialog(iConvertPageTypeFromString, j, this.r.LIZLLL.LJIILJJIL, (Bundle) null, (JSONObject) null);
                    this.i = "";
                    this.h = "";
                    this.g = "";
                } else {
                    User user3 = new User();
                    user3.setUserId(this.r.LIZLLL.LJIILJJIL);
                    ((IGiftCoreService) ServiceManager.getService(IGiftCoreService.class)).openGiftDialog(0, user3);
                }
                this.j = null;
            } else if (TextUtils.equals(this.j, "package_panel")) {
                User user4 = new User();
                user4.setUserId(this.r.LIZLLL.LJIILJJIL);
                ((IGiftCoreService) ServiceManager.getService(IGiftCoreService.class)).openGiftDialog(5, user4);
                this.j = null;
            } else if (TextUtils.equals(this.j, "screen_record")) {
                context.LJ("cmd_widget_loaded", new AObjectS281S0000000_2(3));
                this.j = null;
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
