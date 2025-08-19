package com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session;

import X.C04K2;
import X.C04OO;
import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C271470Adi;
import X.C271480Adj;
import X.C271670Ae2;
import X.C271810AeG;
import X.C271890AeO;
import X.InterfaceC272480AfL;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.utils.DrawToNextReason;
import com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.config.ENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_LINKMIC_APPLY_FLOAT_WINDOW;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS280S0300000_6;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class SessionContainerContextInitBusiness extends C04Q7<C271890AeO> {
    @Override // X.C04Q5
    public final String LIZ() {
        return "RoomSessionTaskConst_live_room_container_data";
    }

    @Override // X.C04Q5
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C271890AeO();
    }

    @Override // X.C04Q7
    public List<C0BC0<C1161304Zk, ?>> LJII(final C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final C271670Ae2 c271670Ae2 = (C271670Ae2) context.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
        final C271890AeO c271890AeO = (C271890AeO) this.a;
        C271470Adi c271470Adi = new C271470Adi(c271670Ae2, c271890AeO, context) { // from class: X.0Adj
            public final C271670Ae2 c;

            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final void mI() {
            }

            @Override // X.C271470Adi, X.InterfaceC1117404In
            /* renamed from: do */
            public final int mo1do() {
                return this.c.LJJ;
            }

            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final void Mg() {
                C1161304Zk c1161304Zk = this.b;
                C271890AeO c271890AeO2 = this.a;
                C271530Ado.LIZIZ(c1161304Zk, c271890AeO2.LJIILLIIL, c271890AeO2.LJIIIZ);
            }

            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final boolean PS() {
                C0B2A c0b2a;
                if (C278500Ap3.LIZ.getValue().LIZJ != 2 && C273510Ah0.LIZ.getValue().booleanValue() && (c0b2a = this.a.LJIILJJIL) != null && c0b2a.LIZ("draw")) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final boolean dl() {
                IRoom curRoom;
                final C1161304Zk c1161304Zk = this.b;
                final C271890AeO c271890AeO2 = this.a;
                C271670Ae2 c271670Ae22 = this.c;
                String str = C1534205sn.LIZ;
                InterfaceC275220Ajl currentFragment = ((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).getCurrentFragment();
                if (currentFragment != null) {
                    curRoom = currentFragment.getRealAction().getCurRoom();
                } else {
                    curRoom = null;
                }
                if (curRoom == null || ((Integer) C0C7H.LJIIJ().LIZIZ).intValue() != 1 || (!LIVE_ENABLE_LINKMIC_APPLY_FLOAT_WINDOW.INSTANCE.getValue().booleanValue() && !ENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY.INSTANCE.getValue().booleanValue())) {
                    InterfaceC272660Afd interfaceC272660Afd = (InterfaceC272660Afd) c1161304Zk.LIZ(InterfaceC272660Afd.class);
                    if (!C272450AfI.LIZ(currentFragment) && C285200Azr.LIZIZ(curRoom) && !C274600Ail.LJFF() && !ClearScreenHelper.LIZ() && interfaceC272660Afd.c81(EXTERNAL_CONFIG_TYPE.Gesture, "leftScroll") && interfaceC272660Afd.c81(EXTERNAL_CONFIG_TYPE.Guide, "leftScrollGuide")) {
                        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(c1161304Zk.LJIILIIL);
                        if (sharedPrefHelperLIZIZ.LJFF("live.pref.SHOW_ENTRANCE_GUIDE", 1) == 2) {
                            sharedPrefHelperLIZIZ.LJIIIZ(3, "live.pref.SHOW_ENTRANCE_GUIDE");
                            sharedPrefHelperLIZIZ.LIZ();
                            if (C06XA.LIZ.getValue().booleanValue() && !c271890AeO2.LJIJJLI && !LiveMultiTabHandler.LJIIIZ()) {
                                C1638706Na c1638706Na = c271890AeO2.LJIILLIIL.LIZJ;
                                if (c1638706Na != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c271890AeO2.LJIIIZ, c1638706Na);
                                }
                                Context context2 = c1161304Zk.LJIILIIL;
                                if (context2 != null) {
                                    c271890AeO2.LJIILLIIL.LIZJ = new C1638706Na(context2);
                                    c271890AeO2.LJIILLIIL.LIZJ.LIZJ("ttlive_dy_drawer_hand_guide.json", "entranceguideimages");
                                    c271890AeO2.LJIILLIIL.LIZJ.setDestText(C1621630sBy.LJJIII(R.string.__res_0x7f11af6b));
                                    c271890AeO2.LJIILLIIL.LIZJ.LIZLLL();
                                    c271890AeO2.LJIILLIIL.LIZJ.setClickable(false);
                                    c271890AeO2.LJIILLIIL.LIZJ.setEnabled(false);
                                    c271890AeO2.LJIIIZ.addView(c271890AeO2.LJIILLIIL.LIZJ);
                                    C1774606qT.LIZIZ().LIZ();
                                    Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
                                    if (currentRoom != null && currentRoom.author() != null) {
                                        HashMap map = new HashMap();
                                        map.put("room_id", String.valueOf(currentRoom.getId()));
                                        map.put("anchor_id", currentRoom.author().getIdString());
                                        C2359291HGy.LIZLLL().sendLog("livesdk_guide_draw_show", map, new Object[0]);
                                    }
                                    List<String> list = C276610Am0.LIZ;
                                    Runnable runnable = new Runnable() { // from class: X.0AfE
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C1161304Zk c1161304Zk2 = c1161304Zk;
                                            C271890AeO c271890AeO3 = c271890AeO2;
                                            C271530Ado.LIZIZ(c1161304Zk2, c271890AeO3.LJIILLIIL, c271890AeO3.LJIIIZ);
                                        }
                                    };
                                    C276610Am0.LIZJ = true;
                                    C276610Am0.LIZLLL = runnable;
                                    return true;
                                }
                                return true;
                            }
                            return true;
                        }
                    }
                    if (!C271970AeW.LIZ()) {
                        C277940Ao9 c277940Ao9 = C277940Ao9.LIZ;
                        if ((c277940Ao9.getValue() == null || c277940Ao9.getValue().size() <= 0) && !interfaceC272660Afd.f6(EXTERNAL_CONFIG_TYPE.Gesture, "upDownScroll") && ((((InterfaceC272660Afd) c1161304Zk.LIZ(InterfaceC272660Afd.class)).LLJLIL() == null || !interfaceC272660Afd.f6(EXTERNAL_CONFIG_TYPE.Guide, "upDownScrollGuide")) && c271670Ae22.LIZJ.size() > 1 && !c271670Ae22.LJIILIIL)) {
                            SharedPrefHelper sharedPrefHelperLIZIZ2 = SharedPrefHelper.LIZIZ(c1161304Zk.LJIILIIL);
                            if (!sharedPrefHelperLIZIZ2.LJ("live.pref.SHOW_SCROLL_TIPS", true)) {
                                C271530Ado.LIZIZ(c1161304Zk, c271890AeO2.LJIILLIIL, c271890AeO2.LJIIIZ);
                                return false;
                            }
                            sharedPrefHelperLIZIZ2.LJIIIZ(Boolean.FALSE, "live.pref.SHOW_SCROLL_TIPS");
                            sharedPrefHelperLIZIZ2.LIZ();
                            C271530Ado.LIZJ(c1161304Zk, c271890AeO2.LJIILLIIL, c271670Ae22.LJ, c271890AeO2.LJIIIZ, SlideUpTipsTriggerSource.USER_CLOSE);
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final void Bi(FeedItem feedItem) {
                ((InterfaceC272500AfN) this.b.LIZ(InterfaceC272500AfN.class)).Bi(feedItem);
            }

            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final void e1(boolean z) {
                this.a.LJIIJJI = z;
                ((InterfaceC272500AfN) this.b.LIZ(InterfaceC272500AfN.class)).IR0();
            }

            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final void oS(Room room) {
                if (room != null) {
                    ((InterfaceC272480AfL) this.b.LIZ(InterfaceC272480AfL.class)).BS0(Long.valueOf(room.getRoomId()));
                }
            }

            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final void playNext(boolean z) {
                if (this.c.LJ.getCurrentItem() >= this.c.LJII.getCount() - 1) {
                    return;
                }
                LiveVerticalViewPager liveVerticalViewPager = this.c.LJ;
                liveVerticalViewPager.LJJII(liveVerticalViewPager.getCurrentItem() + 1, true);
            }

            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final void enableViewPagerCache(long j, String str) {
                C275150Aje.LIZ(this.c.LJ, str, j);
            }

            {
                super(c271890AeO, context);
                this.c = c271670Ae2;
            }

            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final void gK(Room room, Long l, Long l2) {
                long id;
                AbstractC272200Aet abstractC272200Aet;
                String str;
                OfficialChannelInfo officialChannelInfo;
                if (room == null) {
                    return;
                }
                if (ServiceManager.getService(IMicRoomService.class) != null && ((IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class)).isMicRoom(room) && !((IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class)).isLoyalAudience() && (officialChannelInfo = room.officialChannelInfo) != null) {
                    id = officialChannelInfo.backupRoomId;
                } else {
                    id = room.getId();
                }
                enableViewPagerCache(id, "dislike");
                C04OO c04oo = this.a.LJJ;
                if (c04oo != null && c04oo.LIZIZ(id)) {
                    return;
                }
                C271670Ae2 c271670Ae22 = this.c;
                if (!c271670Ae22.LJJIFFI && (abstractC272200Aet = c271670Ae22.LIZJ) != null && abstractC272200Aet.size() > 1) {
                    if (C2359291HGy.LIZLLL().getFilter(C274780Aj3.class) != null && C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("action_type") != null) {
                        str = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("action_type");
                    } else {
                        str = "";
                    }
                    this.c.LIZJ.LJJIZ(id);
                    IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                    if (iHostBusiness != null) {
                        if (C04PS.LIZ.getValue().LIZ()) {
                            C1161304Zk c1161304Zk = this.b;
                            iHostBusiness.showLiveDisLikePopView(room, c1161304Zk.LJIIJJI, c1161304Zk.LJ, c1161304Zk.LJFF, "2", l, l2, str);
                        }
                        iHostBusiness.onDislikeRoom(id);
                    }
                }
                C271670Ae2 c271670Ae23 = this.c;
                DrawToNextReason drawToNextReason = DrawToNextReason.DISLIKE;
                c271670Ae23.getClass();
                Intrinsics.checkNotNullParameter(drawToNextReason, "<set-?>");
                c271670Ae23.LJJIL = drawToNextReason;
                if (this.a.LJJI != null) {
                    this.a.LJJI.LJIIZILJ(room.getIdStr());
                }
                if (this.a.LJJI != null) {
                    this.a.LJJI.LJIIZILJ(room.getIdStr());
                }
            }

            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final void JM(FeedItem feedItem, Room room, Bundle bundle, Long l) {
                ((InterfaceC272500AfN) this.b.LIZ(InterfaceC272500AfN.class)).pf1(feedItem, room, bundle, l.longValue());
            }

            @Override // X.C271470Adi, X.InterfaceC1117404In
            public final void H5(FeedItem feedItem, Room room, Bundle bundle, Long l, int i, Function1<Boolean, Unit> function1) {
                ((InterfaceC272500AfN) this.b.LIZ(InterfaceC272500AfN.class)).H5(feedItem, room, bundle, l, i, function1);
            }
        };
        context.LIZJ(C271480Adj.class, c271470Adi);
        C271890AeO c271890AeO2 = (C271890AeO) this.a;
        if (c271890AeO2 != null) {
            c271890AeO2.LJJIIJZLJL = c271470Adi;
        }
        context.LIZJ(InterfaceC272480AfL.class, new C271810AeG(c271670Ae2, c271890AeO2, context));
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(final C1161304Zk context) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bundle bundle2 = context.LJIILJJIL;
        if (bundle2 != null && bundle2.getLong("live.intent.extra.EXTRA_LIVE_ROOM_FRAGMENT_CREATE", 0L) == 0 && (bundle = context.LJIILJJIL) != null) {
            bundle.putLong("live.intent.extra.EXTRA_LIVE_ROOM_FRAGMENT_CREATE", jCurrentTimeMillis);
        }
        Bundle bundle3 = context.LJIILJJIL;
        if (bundle3 != null) {
            C271890AeO c271890AeO = (C271890AeO) this.a;
            if (c271890AeO != null) {
                c271890AeO.LJIL = bundle3.getBoolean("extra_longer_video_with_live", false);
            }
            C271890AeO c271890AeO2 = (C271890AeO) this.a;
            if (c271890AeO2 != null) {
                c271890AeO2.LJIJJLI = bundle3.getBoolean("extra_enter_from_preview_live_mix", false);
            }
        }
        final C271890AeO c271890AeO3 = (C271890AeO) this.a;
        if (c271890AeO3.LJJ == null) {
            c271890AeO3.LJJ = new C04OO() { // from class: X.0AgQ
                @Override // X.C04OO
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.C04OO
                public final /* synthetic */ boolean LIZIZ(long j) {
                    return false;
                }

                @Override // X.C04OO
                public final /* synthetic */ boolean LIZJ(String str, boolean z) {
                    return false;
                }

                @Override // X.C04OO
                public final void exitRoom() {
                    IHostPerformanceHelper iHostPerformanceHelperLJII;
                    if (c271890AeO3.LJIJJLI) {
                        C278020AoH.LJIILL().LIZ((FragmentActivity) context.LJIIJJI);
                        if (ServiceManager.getService(IHostBusiness.class) != null) {
                            ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).callRemoveRoom("empty");
                        }
                    } else {
                        Activity activity = context.LJIIJJI;
                        if (activity != null) {
                            activity.finish();
                        }
                    }
                    C273130AgO c273130AgO = C273590Ah8.LIZIZ;
                    if (c273130AgO.LIZ) {
                        ALogger.i("LiveBufferUtil", "exit room buffer数量恢复");
                        Activity context2 = context.LJIIJJI;
                        int i = c273130AgO.LIZJ;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        C273590Ah8.LIZ.submit(new RunnableC273170AgS(context2, i));
                    }
                    if (C273360Agl.LIZ.getValue().LIZ) {
                        ALogger.i("LiveAnimDelay", "close animation delay when exitting room");
                        C04QB hostService = TTLiveSDKContext.getHostService();
                        if (hostService != null && (iHostPerformanceHelperLJII = ((C1486070ofK) hostService).LJII()) != null) {
                            iHostPerformanceHelperLJII.closeAnimDelay();
                        }
                    }
                    IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                    if (iStrategyService != null) {
                        iStrategyService.releaseCache();
                    }
                }
            };
        }
        if (c271890AeO3.LJJI == null) {
            c271890AeO3.LJJI = new C04K2() { // from class: X.0Awf
                @Override // X.C04K2
                public final void LIZ(long j) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LIZIZ(int i, String str) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LIZJ(int i, String str) {
                }

                @Override // X.C04K2
                public final void LIZLLL(boolean z) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJ(int i, String str) {
                }

                @Override // X.C04K2
                public final void LJFF() {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJI() {
                }

                @Override // X.C04K2
                public final void LJII() {
                }

                @Override // X.C04K2
                public final void LJIIIIZZ() {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIIJ(String str, String str2) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIIJJI() {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIILIIL() {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIILJJIL(long j, EndReason endReason) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIILL(long j) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIILLIIL(Boolean bool) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIIZILJ(String str) {
                }

                @Override // X.C04K2
                public final void LJIJ(Room room) {
                }

                @Override // X.C04K2
                public final void LJIJI(Room room) {
                }

                @Override // X.C04K2
                public final /* synthetic */ void LJIJJ(long j, EndReason endReason) {
                }

                @Override // X.C04K2
                public final void onConfigurationChanged(Configuration configuration) {
                }

                @Override // X.C04K2
                public /* bridge */ /* synthetic */ void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent) {
                    C282610Avg.LIZ(this, liveRoomHostEvent);
                }

                @Override // X.C04K2
                public final void LJIIIZ(View view, View view2) {
                    if (!C1503405np.LIZIZ || !C1503405np.LIZJ) {
                        C1503405np.LIZIZ(context.LJIIJJI);
                    }
                }

                @Override // X.C04K2
                public final void LJIIL(boolean z, View view, View view2, View view3) {
                    Window window;
                    Activity activity = context.LJIIJJI;
                    if (activity == null || (window = activity.getWindow()) == null) {
                        return;
                    }
                    if (z) {
                        if (C1503405np.LIZIZ && C1503405np.LIZJ) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                            return;
                        } else {
                            if (!DigHoleScreenUtil.LIZIZ(activity, z, false)) {
                                return;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                            return;
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(activity.getWindow(), 1024, 1024);
                }
            };
            return null;
        }
        return null;
    }

    @Override // X.C04Q7
    public List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (containerLifecycle != null) {
            C04QA.LIZJ(containerLifecycle, new ALambdaS531S0200000_6((List) arrayList, (List<C0BC0<C1161304Zk, ?>>) this, (SessionContainerContextInitBusiness) 32));
            C04QA.LIZ(containerLifecycle, new ALambdaS280S0300000_6(this, (SessionContainerContextInitBusiness) context, (C1161304Zk) arrayList, (List<C0BC0<C1161304Zk, ?>>) 0));
            C04QA.LJII(containerLifecycle, new ALambdaS833S0100000_2(context, 87));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS280S0300000_6((List) arrayList, (List<C0BC0<C1161304Zk, ?>>) this, (SessionContainerContextInitBusiness) context, (C1161304Zk) 1));
        }
        return arrayList;
    }
}
