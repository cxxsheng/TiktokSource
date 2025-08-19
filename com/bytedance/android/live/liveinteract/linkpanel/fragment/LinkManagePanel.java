package com.bytedance.android.live.liveinteract.linkpanel.fragment;

import X.C0BQQ;
import X.C0BSW;
import X.C0BTM;
import X.C0BUS;
import X.C0BZ7;
import X.C0C7H;
import X.C0C8B;
import X.C1627510sLS;
import X.C292460BRp;
import X.C292580BSb;
import X.C292620BSf;
import X.C292630BSg;
import X.C292670BSk;
import X.C295180Bar;
import X.C297630Beo;
import X.C307660Buz;
import X.C309360Bxj;
import X.C313420CAf;
import X.C313810CBs;
import X.C315150CGw;
import X.C671040QDr;
import X.InterfaceC1250204o5;
import X.InterfaceC292650BSi;
import X.InterfaceC297550Beg;
import X.InterfaceC309910Byc;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.LinkManagePanel;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.RoomModeFragment;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.widget.LinkInviteListWidget;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.LinkNoScrollViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkManagePanel extends C0BSW {
    public static final /* synthetic */ int x = 0;
    public View f;
    public LinkNoScrollViewPager g;
    public C292460BRp h;
    public C292620BSf j;
    public C292580BSb k;
    public RoomModeFragment l;

    /* renamed from: m, reason: collision with root package name */
    public C0BTM f5890m;
    public boolean n;
    public int o;
    public DataCenter q;
    public C1627510sLS r;
    public String p = "";
    public int s = -1;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5891t = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 91));
    public final Function1<Integer, Unit> u = new ALambdaS890S0100000_6(this, 189);
    public final Function1<Integer, Unit> v = new ALambdaS890S0100000_6(this, 188);
    public final C292630BSg w = new InterfaceC1250204o5<Integer>() { // from class: X.0BSg
        @Override // X.InterfaceC1250204o5
        public final void run(Integer num) throws Resources.NotFoundException {
            Integer num2 = num;
            if (num2 != null) {
                LinkManagePanel linkManagePanel = this.a;
                linkManagePanel.CV().setCurrentItem(num2.intValue());
            }
        }
    };

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    public final LinkNoScrollViewPager CV() {
        LinkNoScrollViewPager linkNoScrollViewPager = this.g;
        if (linkNoScrollViewPager != null) {
            return linkNoScrollViewPager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        return null;
    }

    @Override // X.C0BW2
    public final ViewGroup zV() {
        C0BTM c0btm = this.f5890m;
        if (c0btm != null) {
            return c0btm.Jg();
        }
        return null;
    }

    @Override // X.C0BW2
    public final void AV() throws NoSuchMethodException, SecurityException {
        RoomModeFragment roomModeFragment = this.l;
        if (roomModeFragment != null) {
            roomModeFragment.onResume();
        }
        C292620BSf c292620BSf = this.j;
        if (c292620BSf != null) {
            c292620BSf.onResume();
        }
        C292580BSb c292580BSb = this.k;
        if (c292580BSb != null) {
            c292580BSb.onResume();
        }
    }

    @Override // X.C0BW2
    public final void BV() throws NoSuchMethodException, SecurityException {
        RoomModeFragment roomModeFragment = this.l;
        if (roomModeFragment != null) {
            roomModeFragment.onPause();
        }
        C292620BSf c292620BSf = this.j;
        if (c292620BSf != null) {
            c292620BSf.onPause();
        }
        C292580BSb c292580BSb = this.k;
        if (c292580BSb != null) {
            c292580BSb.onPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        C0BTM c0btm = this.f5890m;
        if (c0btm != null) {
            C0C7H.LJIIJ().LJIIIZ(c0btm.p);
            c0btm.e = null;
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() throws Resources.NotFoundException {
        super.onDestroy();
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.dA0(this.u);
        }
        InterfaceC292650BSi interfaceC292650BSiLIZ2 = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ2 != null) {
            interfaceC292650BSiLIZ2.Lg1(this.v);
        }
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LJI()) {
            CV().removeOnPageChangeListener((C0BQQ) this.f5891t.getValue());
            CV().setAdapter(null);
            this.j = null;
            this.k = null;
            this.f5890m = null;
            this.c = null;
            this.h = null;
        }
    }

    public final void EV(int i) {
        String idString;
        Object obj;
        Object obj2;
        String idString2;
        String functionTypeForLog;
        if ((LinkPanelUtilKt.LJJIJ() && i > 0) || !LinkPanelUtilKt.LJJIJ()) {
            C315150CGw.LJI(i, "apply_panel");
            C315150CGw.LJI(i, "invite_panel");
        }
        if (LinkPanelUtilKt.LJJIJ()) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        C292620BSf c292620BSf = this.j;
                        if (c292620BSf != null) {
                            c292620BSf.uV(false);
                        }
                        C292580BSb c292580BSb = this.k;
                        if (c292580BSb != null) {
                            c292580BSb.f1397m = true;
                            LinkInviteListWidget linkInviteListWidget = c292580BSb.f;
                            if (linkInviteListWidget != null) {
                                linkInviteListWidget.q = true;
                                linkInviteListWidget.th();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                C292620BSf c292620BSf2 = this.j;
                if (c292620BSf2 != null) {
                    c292620BSf2.uV(true);
                }
                C292580BSb c292580BSb2 = this.k;
                if (c292580BSb2 == null) {
                    return;
                }
                c292580BSb2.f1397m = false;
                LinkInviteListWidget linkInviteListWidget2 = c292580BSb2.f;
                if (linkInviteListWidget2 == null) {
                    return;
                }
                linkInviteListWidget2.q = false;
                linkInviteListWidget2.th();
                return;
            }
            RoomModeFragment roomModeFragment = this.l;
            if (roomModeFragment == null) {
                return;
            }
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null) {
                HashMap map = new HashMap();
                if (currentRoom.isLiveTypeAudio()) {
                    obj2 = "voice_live";
                } else {
                    obj2 = "video_live";
                }
                map.put("live_type", obj2);
                IBaseUser owner = currentRoom.getOwner();
                if (owner == null || (idString2 = owner.getIdString()) == null) {
                    idString2 = "";
                }
                map.put("anchor_id", idString2);
                map.put("room_id", String.valueOf(currentRoom.getId()));
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService == null || (functionTypeForLog = iInteractService.getFunctionTypeForLog()) == null) {
                    functionTypeForLog = "";
                }
                map.put("function_type2", functionTypeForLog);
                map.put("play_mode", C295180Bar.LIZLLL());
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_room_mode_panel_show", map, new Object[0]);
            }
            Iterator it = ((List) roomModeFragment.e.getValue()).iterator();
            while (it.hasNext()) {
                RoomModeFragment.RoomMode roomMode = ((C292670BSk) it.next()).LJ;
                Room currentRoom2 = C309360Bxj.LJIIJ().getCurrentRoom();
                if (currentRoom2 != null) {
                    HashMap map2 = new HashMap();
                    map2.put("request_page", "room_mode_panel");
                    IBaseUser owner2 = currentRoom2.getOwner();
                    if (owner2 == null || (idString = owner2.getIdString()) == null) {
                        idString = "";
                    }
                    map2.put("anchor_id", idString);
                    map2.put("room_id", String.valueOf(currentRoom2.getId()));
                    if (currentRoom2.isLiveTypeAudio()) {
                        obj = "voice_live";
                    } else {
                        obj = "video_live";
                    }
                    map2.put("live_type", obj);
                    map2.put("play_mode", C295180Bar.LIZLLL());
                    map2.put("playmode_type", RoomModeFragment.uV(roomMode));
                    map2.put("room_mode", RoomModeFragment.vV(roomMode));
                    MiddlewareLiveLogger.inst().sendLog("livesdk_live_link_interact_playmode_panel_item_show", map2, new Object[0]);
                }
            }
            return;
        }
        if (i != 0) {
            if (i != 1) {
                return;
            }
            C292620BSf c292620BSf3 = this.j;
            if (c292620BSf3 != null) {
                c292620BSf3.uV(false);
            }
            C292580BSb c292580BSb3 = this.k;
            if (c292580BSb3 == null) {
                return;
            }
            c292580BSb3.f1397m = true;
            LinkInviteListWidget linkInviteListWidget3 = c292580BSb3.f;
            if (linkInviteListWidget3 == null) {
                return;
            }
            linkInviteListWidget3.q = true;
            linkInviteListWidget3.th();
            return;
        }
        C292620BSf c292620BSf4 = this.j;
        if (c292620BSf4 != null) {
            c292620BSf4.uV(true);
        }
        C292580BSb c292580BSb4 = this.k;
        if (c292580BSb4 == null) {
            return;
        }
        c292580BSb4.f1397m = false;
        LinkInviteListWidget linkInviteListWidget4 = c292580BSb4.f;
        if (linkInviteListWidget4 == null) {
            return;
        }
        linkInviteListWidget4.q = false;
        linkInviteListWidget4.th();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0BRp] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        List<T> listLIZ;
        InterfaceC292650BSi interfaceC292650BSiLIZ;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter3;
        List<T> listLIZ2;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter4;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter5;
        List<T> listLIZ3;
        InterfaceC292650BSi interfaceC292650BSiLIZ2;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter6;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter7;
        List<T> listLIZ4;
        InterfaceC292650BSi interfaceC292650BSiLIZ3;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter8;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39a4, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zyd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinkNoScrollViewPager linkNoScrollViewPager = (LinkNoScrollViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(linkNoScrollViewPager, "<set-?>");
        this.g = linkNoScrollViewPager;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.f5890m = new C0BTM(contextRequireContext, this.q, this.r, CV(), this.c, this.s, this.n, this.p);
        if (LinkPanelUtilKt.LJJIJ()) {
            this.l = new RoomModeFragment();
        }
        C0BUS c0bus = this.c;
        int i2 = this.s;
        C292630BSg callback = this.w;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C292620BSf c292620BSf = new C292620BSf();
        c292620BSf.d = c0bus;
        c292620BSf.c = callback;
        c292620BSf.g = i2;
        this.j = c292620BSf;
        C0BUS c0bus2 = this.c;
        DataCenter dataCenter = this.q;
        int i3 = this.s;
        String str = this.p;
        C292580BSb c292580BSb = new C292580BSb();
        c292580BSb.h = dataCenter;
        c292580BSb.c = c0bus2;
        c292580BSb.k = i3;
        c292580BSb.l = str;
        this.k = c292580BSb;
        DataCenter dataCenter2 = this.q;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_audio_talk_dot_with_number_show", "");
        }
        DataCenter dataCenter3 = this.q;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("data_video_talk_dot_with_number_show", "");
        }
        final FragmentManager childFragmentManager = getChildFragmentManager();
        this.h = new FragmentPagerAdapter(childFragmentManager) { // from class: X.0BRp
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                if (LinkPanelUtilKt.LJJIJ()) {
                    return 3;
                }
                return 2;
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i4) {
                if (LinkPanelUtilKt.LJJIJ()) {
                    if (i4 != 0) {
                        if (i4 != 1) {
                            C292580BSb c292580BSb2 = this.a.k;
                            Intrinsics.checkNotNull(c292580BSb2);
                            return c292580BSb2;
                        }
                        C292620BSf c292620BSf2 = this.a.j;
                        Intrinsics.checkNotNull(c292620BSf2);
                        return c292620BSf2;
                    }
                    RoomModeFragment roomModeFragment = this.a.l;
                    Intrinsics.checkNotNull(roomModeFragment);
                    return roomModeFragment;
                }
                if (i4 == 0) {
                    C292620BSf c292620BSf3 = this.a.j;
                    Intrinsics.checkNotNull(c292620BSf3);
                    return c292620BSf3;
                }
                C292580BSb c292580BSb3 = this.a.k;
                Intrinsics.checkNotNull(c292580BSb3);
                return c292580BSb3;
            }
        };
        CV().addOnPageChangeListener((C0BQQ) this.f5891t.getValue());
        LinkNoScrollViewPager linkNoScrollViewPagerCV = CV();
        if (LinkPanelUtilKt.LJJIJ()) {
            i = 3;
        } else {
            i = 2;
        }
        linkNoScrollViewPagerCV.setOffscreenPageLimit(i);
        CV().setAdapter(this.h);
        if (LinkPanelUtilKt.LJJIJ() && !Intrinsics.areEqual(this.p, "room_mode_panel")) {
            this.o++;
        }
        CV().setCurrentItem(this.o);
        EV(this.o);
        if (LinkPanelUtilKt.LJIIJJI()) {
            InterfaceC292650BSi interfaceC292650BSiLIZ4 = C0C8B.LIZ();
            if (interfaceC292650BSiLIZ4 != null) {
                interfaceC292650BSiLIZ4.wg1(this.u);
            }
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() != null) {
                IVoiceChatAdminService.Companion.getClass();
                IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
                if (iVoiceChatAdminServiceLIZ != null && (linkUserInfoCenter8 = iVoiceChatAdminServiceLIZ.getLinkUserInfoCenter()) != null) {
                    linkUserInfoCenter8.E();
                }
                IVoiceChatAdminService iVoiceChatAdminServiceLIZ2 = C313810CBs.LIZ();
                if (iVoiceChatAdminServiceLIZ2 != null && (linkUserInfoCenter7 = iVoiceChatAdminServiceLIZ2.getLinkUserInfoCenter()) != null && (listLIZ4 = linkUserInfoCenter7.LIZ()) != 0 && (interfaceC292650BSiLIZ3 = C0C8B.LIZ()) != null) {
                    interfaceC292650BSiLIZ3.P01(listLIZ4.size());
                }
                IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                if (iKtvService != null && (linkUserInfoCenter6 = iKtvService.getLinkUserInfoCenter()) != null) {
                    linkUserInfoCenter6.E();
                }
                IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
                if (iKtvService2 != null && (linkUserInfoCenter5 = iKtvService2.getLinkUserInfoCenter()) != null && (listLIZ3 = linkUserInfoCenter5.LIZ()) != 0 && (interfaceC292650BSiLIZ2 = C0C8B.LIZ()) != null) {
                    interfaceC292650BSiLIZ2.P01(listLIZ3.size());
                }
            }
        } else if (C307660Buz.LIZLLL()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null && (linkUserInfoCenter4 = interfaceC309910BycLIZ.getLinkUserInfoCenter()) != null) {
                linkUserInfoCenter4.E();
            }
            InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ2 != null && (linkUserInfoCenter3 = interfaceC309910BycLIZ2.getLinkUserInfoCenter()) != null && (listLIZ2 = linkUserInfoCenter3.LIZ()) != 0 && listLIZ2.size() == 0) {
                CV().setCurrentItem(1);
            }
        } else {
            InterfaceC292650BSi interfaceC292650BSiLIZ5 = C0C8B.LIZ();
            if (interfaceC292650BSiLIZ5 != null) {
                interfaceC292650BSiLIZ5.mz(this.v);
            }
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() != null) {
                InterfaceC297550Beg.U3.getClass();
                InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                if (interfaceC297550BegLIZ != null && (linkUserInfoCenter2 = interfaceC297550BegLIZ.getLinkUserInfoCenter()) != null) {
                    linkUserInfoCenter2.E();
                }
                InterfaceC297550Beg interfaceC297550BegLIZ2 = C297630Beo.LIZ();
                if (interfaceC297550BegLIZ2 != null && (linkUserInfoCenter = interfaceC297550BegLIZ2.getLinkUserInfoCenter()) != null && (listLIZ = linkUserInfoCenter.LIZ()) != 0 && (interfaceC292650BSiLIZ = C0C8B.LIZ()) != null) {
                    interfaceC292650BSiLIZ.di1(listLIZ.size());
                }
            }
        }
        C0BTM c0btm = this.f5890m;
        if (c0btm != null) {
            c0btm.th();
        }
        View view = this.f;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }
}
