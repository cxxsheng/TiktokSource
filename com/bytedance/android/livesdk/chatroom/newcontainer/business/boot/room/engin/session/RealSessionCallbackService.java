package com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.session;

import X.AbstractC272200Aet;
import X.C04JT;
import X.C04K2;
import X.C04K4;
import X.C04OO;
import X.C04ZW;
import X.C078C;
import X.C0B2A;
import X.C1128904My;
import X.C1161304Zk;
import X.C1184004dP;
import X.C1634230sWI;
import X.C271450Adg;
import X.C271640Adz;
import X.C271670Ae2;
import X.C271890AeO;
import X.C272900Ag1;
import X.C273510Ah0;
import X.C273730AhM;
import X.C277150Ams;
import X.C278500Ap3;
import X.C776450URc;
import X.InterfaceC1121404Kb;
import X.InterfaceC272480AfL;
import X.InterfaceC272500AfN;
import X.InterfaceC272660Afd;
import X.InterfaceC272670Afe;
import X.InterfaceC272850Afw;
import X.InterfaceC275220Ajl;
import X.InterfaceC282640Avj;
import X.InterfaceC918970Zue;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.session.RealSessionCallbackService;
import com.bytedance.android.livesdk.config.LIVE_VERTICAL_PRE_INFLATE;
import com.bytedance.android.livesdk.dislike.LongPressGuideHelper;
import com.bytedance.android.livesdk.landscapeslide.LiveRoomOrientation;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RealSessionCallbackService implements C04JT {
    public static int e;
    public final C1161304Zk a;
    public final C271890AeO b;
    public final C271670Ae2 c;
    public final AbsSessionEngine d;

    @Override // X.InterfaceC282640Avj
    public final InterfaceC282640Avj getRealAction() {
        return this;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void gi(String str) {
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC282640Avj
    public final boolean LJJJJL() {
        return onBackPressed();
    }

    @Override // X.InterfaceC282640Avj
    public final InterfaceC1121404Kb QG() {
        return new C04ZW(this);
    }

    @Override // X.InterfaceC282640Avj
    public final int getCurrentPosition() {
        return this.a.LJIILL;
    }

    @Override // X.InterfaceC282640Avj
    public final Fragment self() {
        return this.a.LJIIL;
    }

    @Override // X.C04JT
    public final Bundle sx() {
        return this.a.LJIILJJIL;
    }

    @Override // X.InterfaceC1128304Ms
    public final void Hc() {
        ((InterfaceC272500AfN) this.a.LIZ(InterfaceC272500AfN.class)).nb1();
    }

    @Override // X.InterfaceC282640Avj
    public final C078C LLJLIL() {
        return ((InterfaceC272660Afd) this.a.LIZ(InterfaceC272660Afd.class)).LLJLIL();
    }

    @Override // X.C04MR
    public final IAutoPageChangeManager Ns() {
        IAutoPageChangeManager iAutoPageChangeManager;
        C271670Ae2 c271670Ae2 = this.c;
        if (c271670Ae2 == null || (iAutoPageChangeManager = c271670Ae2.LJIIIIZZ) == null) {
            return new IAutoPageChangeManager() { // from class: X.0AgF
                public static boolean b = true;

                @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
                public final boolean isAutoPageChange() {
                    return false;
                }

                @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
                public final void reset() {
                }

                @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
                public final int triggerAutoPageChange(Context context, Bundle bundle, String reason, AbstractC904960ZVj abstractC904960ZVj, String str) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    return 3;
                }

                @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
                public final boolean isSlideUp() {
                    return b;
                }

                @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
                public final void notifyPageChange(boolean z) {
                    b = z;
                }

                @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
                public final void setSlideUp(boolean z) {
                    b = z;
                }
            };
        }
        return iAutoPageChangeManager;
    }

    @Override // X.InterfaceC282640Avj
    public final void Td() {
        ((InterfaceC272480AfL) this.a.LIZ(InterfaceC272480AfL.class)).Td();
    }

    @Override // X.InterfaceC282640Avj
    public final boolean bM() {
        Boolean bool = this.a.LJIIIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.C04JT
    public final void bT0() {
        AbsSessionEngine absSessionEngine = this.d;
        if (absSessionEngine != null) {
            absSessionEngine.LIZ(ContainerLifecycle.ON_ROOM_DATA_CHANGED, null);
        }
    }

    @Override // X.InterfaceC282640Avj
    public final C04OO f7() {
        C271890AeO c271890AeO = this.b;
        if (c271890AeO != null) {
            return c271890AeO.LJJ;
        }
        return null;
    }

    @Override // X.InterfaceC282640Avj
    public final void forceSmoothExit() {
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            currentFragment.forceSmoothExit();
        }
    }

    @Override // X.InterfaceC282640Avj
    public final C04K2 g7() {
        C271890AeO c271890AeO = this.b;
        if (c271890AeO != null) {
            return c271890AeO.LJJI;
        }
        return null;
    }

    @Override // X.InterfaceC282640Avj
    public final InterfaceC275220Ajl getCurrentFragment() {
        return ((InterfaceC272500AfN) this.a.LIZ(InterfaceC272500AfN.class)).getCurrentFragment();
    }

    @Override // X.C04JT
    public final LiveRoomOrientation getLiveRoomOrientation() {
        C271890AeO c271890AeO;
        if (!LiveLandscapeSlideConfig.isSettingExtEnable() || (c271890AeO = this.b) == null) {
            return null;
        }
        return c271890AeO.LJIIZILJ;
    }

    @Override // X.C04JT
    public final LiveVerticalViewPager getViewPager() {
        C271670Ae2 c271670Ae2 = this.c;
        if (c271670Ae2 != null) {
            return c271670Ae2.LJ;
        }
        return null;
    }

    @Override // X.InterfaceC282640Avj
    public final void h7() {
        ((InterfaceC272500AfN) this.a.LIZ(InterfaceC272500AfN.class)).jT0();
    }

    @Override // X.InterfaceC282640Avj
    public final boolean isNestedOutside() {
        C271670Ae2 c271670Ae2 = this.c;
        if (c271670Ae2 != null) {
            return c271670Ae2.LJJIFFI;
        }
        C271890AeO c271890AeO = this.b;
        if (c271890AeO != null) {
            return c271890AeO.LJJIII;
        }
        return false;
    }

    @Override // X.InterfaceC282640Avj
    public final void onUserLeaveHint() {
        InterfaceC275220Ajl realAction;
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        if (currentFragment != null && (realAction = currentFragment.getRealAction()) != null) {
            realAction.onUserLeaveHint();
        }
    }

    @Override // X.InterfaceC282640Avj
    public final String JU() {
        InterfaceC272670Afe interfaceC272670Afe;
        C271670Ae2 c271670Ae2 = this.c;
        if (c271670Ae2 != null && c271670Ae2.LJIIJ != null) {
            if (c271670Ae2 == null || (interfaceC272670Afe = c271670Ae2.LJIIJ) == null) {
                return null;
            }
            return interfaceC272670Afe.getLogTag();
        }
        return String.valueOf(hashCode());
    }

    @Override // X.C04JT
    public final void EV0() {
        ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
        if (iLiveUxTracer == null) {
            return;
        }
        if (e <= 0) {
            iLiveUxTracer.setArgument("first_after_app_launch", Boolean.TRUE);
        }
        e++;
        iLiveUxTracer.setArgument("slide_container_create", Boolean.TRUE);
    }

    @Override // X.InterfaceC282640Avj
    public final void Pn() {
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        if (currentFragment != null && currentFragment.getFragment() != null) {
            currentFragment.getRealAction().initLogger(currentFragment.getFragment().getArguments());
        }
        Bundle bundle = this.a.LJIIIIZZ;
        if (bundle != null) {
            String string = bundle.getString("live.intent.extra.ENTER_LIVE_SOURCE");
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
            C271640Adz.LIZ(bundle);
            C271450Adg.LIZ(this.a, this.c, this.b, string, enterLiveExtra);
        }
    }

    @Override // X.C04ZY
    public final void D0() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        Window window2;
        ((InterfaceC272500AfN) this.a.LIZ(InterfaceC272500AfN.class)).updateEnterRoomMonitor();
        IRoomEnterExtensionMonitor iRoomEnterExtensionMonitor = ((C272900Ag1) this.a.LIZIZ("RoomSessionTaskConst_live_room_extension_monitor_data")).LIZJ;
        if (iRoomEnterExtensionMonitor != null) {
            Intrinsics.checkNotNull(iRoomEnterExtensionMonitor);
            iRoomEnterExtensionMonitor.clearExtraEnterRecord();
        }
        Activity activity = this.a.LJIIJJI;
        ViewGroup viewGroup = null;
        if (activity != null && (window2 = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) {
            Activity activity2 = this.a.LJIIJJI;
            if (activity2 != null && (window = activity2.getWindow()) != null) {
                callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            if (callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) {
                viewGroup = (ViewGroup) callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            }
            LongPressGuideHelper.LIZIZ(viewGroup, new ALambdaS888S0100000_4(viewGroup, 44));
        }
    }

    @Override // X.C04ZY
    public final boolean onBackPressed() {
        C271890AeO c271890AeO;
        C0B2A c0b2a;
        Boolean boolValueOf = null;
        if (ServiceManager.getService(IHostCommerceServiceLive.class) != null) {
            IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
            if (iHostCommerceServiceLive != null) {
                boolValueOf = Boolean.valueOf(iHostCommerceServiceLive.onBackPressed());
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return true;
            }
        }
        InterfaceC275220Ajl currentFragment = getCurrentFragment();
        if (currentFragment != null && currentFragment.onBackPressed()) {
            return true;
        }
        if (C278500Ap3.LIZ.getValue().LIZJ != 2 && C273510Ah0.LIZ.getValue().booleanValue() && (c271890AeO = this.b) != null && c271890AeO.LJIILJJIL != null && c271890AeO != null && (c0b2a = c271890AeO.LJIILJJIL) != null && c0b2a.LIZ("draw")) {
            return true;
        }
        return false;
    }

    @Override // X.C04JT
    public final void onWidgetLoaded() {
        int count;
        C1161304Zk c1161304Zk;
        int i;
        C277150Ams c277150Ams;
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        IRoom curRoom;
        C1184004dP c1184004dP;
        C277150Ams c277150Ams2;
        if (LIVE_VERTICAL_PRE_INFLATE.INSTANCE.getValue().innerPreInflateOp == 2) {
            C271670Ae2 c271670Ae2 = this.c;
            IRoom iRoom = null;
            if (c271670Ae2 != null && c271670Ae2.LJFF != null && c271670Ae2 != null && c271670Ae2.LJII != null) {
                int i2 = this.a.LJIILL;
                if (c271670Ae2 != null && (c277150Ams2 = c271670Ae2.LJII) != null) {
                    count = c277150Ams2.getCount();
                } else {
                    count = 0;
                }
                if (i2 < count && (i = (c1161304Zk = this.a).LJIILL) >= 0) {
                    C271890AeO c271890AeO = this.b;
                    if (c271890AeO != null && (c1184004dP = c271890AeO.LJIJ) != null) {
                        c1184004dP.LIZ(c1161304Zk, this.c, i);
                    }
                    C271670Ae2 c271670Ae22 = this.c;
                    if (c271670Ae22 != null && (c277150Ams = c271670Ae22.LJII) != null && (interfaceC275220AjlLJJII = c277150Ams.LJJII(this.a.LJIILL)) != null) {
                        InterfaceC275220Ajl realAction = interfaceC275220AjlLJJII.getRealAction();
                        if (realAction != null) {
                            curRoom = realAction.getCurRoom();
                        } else {
                            curRoom = null;
                        }
                        if (curRoom instanceof Room) {
                            iRoom = curRoom;
                        }
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService != null) {
                            iInteractService.reportNitaInner(iRoom);
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC282640Avj
    public final void jA(C04OO c04oo) {
        C271890AeO c271890AeO = this.b;
        if (c271890AeO != null) {
            c271890AeO.LJJ = c04oo;
        }
    }

    @Override // X.C04JT
    public final void o31(View view) {
        C271890AeO c271890AeO = this.b;
        if (c271890AeO != null) {
            c271890AeO.LJIIIIZZ = view;
        }
    }

    @Override // X.InterfaceC282640Avj
    public final void rw(C273730AhM c273730AhM) {
        this.a.getClass();
    }

    @Override // X.InterfaceC282640Avj
    public final void e7(String str) {
        ((InterfaceC272480AfL) this.a.LIZ(InterfaceC272480AfL.class)).V4(str, false);
    }

    @Override // X.InterfaceC282640Avj
    public final void nc(final C04K2 c04k2) {
        C271890AeO c271890AeO = this.b;
        if (c271890AeO != null) {
            c271890AeO.LJJI = new C04K4(c04k2) { // from class: X.04Py
                @Override // X.C04K4, X.C04K2
                public final void LJIJI(Room room) {
                    AbstractC272200Aet abstractC272200Aet;
                    FeedItem feedItemLJIJI;
                    RealSessionCallbackService realSessionCallbackService;
                    C271670Ae2 c271670Ae2;
                    AbstractC272200Aet abstractC272200Aet2;
                    FeedItem feedItemLJIJI2;
                    C04OV c04ov;
                    AbstractC272200Aet abstractC272200Aet3;
                    FeedItem feedItemLJIJI3;
                    C04OV c04ov2;
                    C04ZS c04zs;
                    Intrinsics.checkNotNullParameter(room, "room");
                    super.LJIJI(room);
                    RealSessionCallbackService realSessionCallbackService2 = this;
                    C271670Ae2 c271670Ae22 = realSessionCallbackService2.c;
                    if (c271670Ae22 != null && (abstractC272200Aet = c271670Ae22.LIZJ) != null && (feedItemLJIJI = abstractC272200Aet.LJIJI(realSessionCallbackService2.a.LJIILL)) != null && feedItemLJIJI.replaceExtra != null && (c271670Ae2 = (realSessionCallbackService = this).c) != null && (abstractC272200Aet2 = c271670Ae2.LIZJ) != null && (feedItemLJIJI2 = abstractC272200Aet2.LJIJI(realSessionCallbackService.a.LJIILL)) != null && (c04ov = feedItemLJIJI2.replaceExtra) != null && c04ov.LIZIZ) {
                        C271670Ae2 c271670Ae23 = this.c;
                        if (c271670Ae23 != null && (c04zs = c271670Ae23.LJJIIJ) != null) {
                            c04zs.b.setValue(Boolean.TRUE);
                        }
                        RealSessionCallbackService realSessionCallbackService3 = this;
                        C271670Ae2 c271670Ae24 = realSessionCallbackService3.c;
                        if (c271670Ae24 != null && (abstractC272200Aet3 = c271670Ae24.LIZJ) != null && (feedItemLJIJI3 = abstractC272200Aet3.LJIJI(realSessionCallbackService3.a.LJIILL)) != null && (c04ov2 = feedItemLJIJI3.replaceExtra) != null) {
                            c04ov2.LIZIZ = false;
                        }
                    }
                }
            };
        }
    }

    @Override // X.InterfaceC282640Avj
    public final void prePrepare(String str) {
        ((InterfaceC272480AfL) this.a.LIZ(InterfaceC272480AfL.class)).prePrepare(str);
    }

    @Override // X.InterfaceC282640Avj
    public final void setNestedOutside(boolean z) {
        C271890AeO c271890AeO = this.b;
        if (c271890AeO != null) {
            c271890AeO.LJJIII = z;
        }
        C271670Ae2 c271670Ae2 = this.c;
        if (c271670Ae2 != null) {
            c271670Ae2.LJJIFFI = z;
        }
    }

    @Override // X.InterfaceC282640Avj
    public final void stopRoom(String str) {
        ((InterfaceC272480AfL) this.a.LIZ(InterfaceC272480AfL.class)).stopRoom(str);
    }

    @Override // X.InterfaceC282640Avj
    public final void updateRoomSession(long j) {
        ((InterfaceC272480AfL) this.a.LIZ(InterfaceC272480AfL.class)).updateRoomSession(j);
    }

    @Override // X.InterfaceC282640Avj
    public final void updateStartTimeForLog(long j) {
        ((InterfaceC272480AfL) this.a.LIZ(InterfaceC272480AfL.class)).updateStartTimeForLog(j);
    }

    @Override // X.C04JT
    public final void Bp(boolean z) {
        C271890AeO c271890AeO = this.b;
        if (c271890AeO != null) {
            c271890AeO.LJIIL = z;
        }
        ((InterfaceC272500AfN) this.a.LIZ(InterfaceC272500AfN.class)).IR0();
    }

    @Override // X.InterfaceC282640Avj
    public final void tN(Room room) {
        C271670Ae2 c271670Ae2;
        AbstractC272200Aet abstractC272200Aet;
        if (room != null && (c271670Ae2 = this.c) != null && (abstractC272200Aet = c271670Ae2.LIZJ) != null) {
            abstractC272200Aet.LJJIZ(room.getId());
        }
    }

    @Override // X.C04OQ
    public final IRoom uF(int i) {
        AbstractC272200Aet abstractC272200Aet;
        List<Room> listLJJIIJ;
        C271670Ae2 c271670Ae2 = this.c;
        if (c271670Ae2 != null && (abstractC272200Aet = c271670Ae2.LIZJ) != null && (listLJJIIJ = abstractC272200Aet.LJJIIJ()) != null && listLJJIIJ.size() > i && i >= 0) {
            return listLJJIIJ.get(i);
        }
        return null;
    }

    @Override // X.C04JT
    public final void RG(ILivePlayerClient iLivePlayerClient) {
        C277150Ams c277150Ams;
        Collection collectionValues;
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        C271670Ae2 c271670Ae2 = this.c;
        if (c271670Ae2 != null && c271670Ae2.LJII != null) {
            ArrayList arrayList = new ArrayList();
            C271670Ae2 c271670Ae22 = this.c;
            if (c271670Ae22 != null && (c277150Ams = c271670Ae22.LJII) != null && (collectionValues = c277150Ams.g.values()) != null) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    InterfaceC275220Ajl realAction = ((InterfaceC275220Ajl) it.next()).getRealAction();
                    if (realAction != null) {
                        iLivePlatformPlayerRoomPlayerContext = realAction.roomPlayerContext();
                    } else {
                        iLivePlatformPlayerRoomPlayerContext = null;
                    }
                    arrayList.add(iLivePlatformPlayerRoomPlayerContext);
                }
            }
            LivePlatformPlayerManager.releaseOtherRoomPlayer(iLivePlayerClient, arrayList);
        }
    }

    @Override // X.InterfaceC282640Avj
    public final void G6(Bundle bundle, Bundle bundle2) {
        ((InterfaceC272850Afw) this.a.LIZ(InterfaceC272850Afw.class)).G6(bundle, null);
    }

    @Override // X.InterfaceC282640Avj
    public final void H8(long j, ExternalRoomExitReason externalRoomExitReason) {
        ((InterfaceC272500AfN) this.a.LIZ(InterfaceC272500AfN.class)).H8(j, externalRoomExitReason);
    }

    @Override // X.InterfaceC282640Avj
    public final void d7(C776450URc c776450URc, String str) {
        ((InterfaceC272660Afd) this.a.LIZ(InterfaceC272660Afd.class)).d7(c776450URc, str);
    }

    @Override // X.C04JT
    public final void V4(String logLiveSource, boolean z) {
        Intrinsics.checkNotNullParameter(logLiveSource, "logLiveSource");
        ((InterfaceC272480AfL) this.a.LIZ(InterfaceC272480AfL.class)).V4(logLiveSource, z);
    }

    @Override // X.InterfaceC282640Avj
    public final void prePullStream(boolean z, String str) {
        ((InterfaceC272480AfL) this.a.LIZ(InterfaceC272480AfL.class)).prePullStream(false, "detail_scroll");
    }

    public RealSessionCallbackService(C1161304Zk sessionContext, AbsSessionEngine absSessionEngine) {
        Intrinsics.checkNotNullParameter(sessionContext, "sessionContext");
        this.a = sessionContext;
        this.d = absSessionEngine;
        this.b = (C271890AeO) sessionContext.LIZIZ("RoomSessionTaskConst_live_room_container_data");
        try {
            this.c = (C271670Ae2) sessionContext.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.new2.bu.boo2.r.engin.ses.RealSessionCallbackService", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C04JT
    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this.a.LJIIL))).LIZ(consumer);
    }

    @Override // X.C04JT
    public final void hp0(ContainerScrollLifecycle containerScrollLifecycle, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(containerScrollLifecycle, "containerScrollLifecycle");
        AbsSessionEngine absSessionEngine = this.d;
        if (absSessionEngine != null) {
            absSessionEngine.LJ(containerScrollLifecycle, new C1128904My(num, num2));
        }
    }
}
