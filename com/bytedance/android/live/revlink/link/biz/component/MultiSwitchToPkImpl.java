package com.bytedance.android.live.revlink.link.biz.component;

import X.AbstractC20907416kv;
import X.C0AYN;
import X.C17AR;
import X.C20887416hh;
import X.C20893216id;
import X.C20894016il;
import X.C20894116im;
import X.C20899516je;
import X.C20900316jm;
import X.C20906116ki;
import X.C20907816kz;
import X.C20914216m1;
import X.C20940616qH;
import X.C20961316tc;
import X.C20991716yW;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1162204Zt;
import X.InterfaceC1487320ohL;
import X.InterfaceC20887716hk;
import X.InterfaceC20888816hv;
import X.InterfaceC20893416if;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20907116ks;
import X.InterfaceC20913616lv;
import X.InterfaceC20920216mz;
import X.InterfaceC20923716nY;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS2S0200100_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.control.launchcontext.PkAnchorLaunchType;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService;
import com.bytedance.android.livesdk.link.model.IAnchorLayoutInfo;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiSwitchToPkImpl implements InterfaceC20888816hv, InterfaceC20913616lv {
    public final InterfaceC20900716jq a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC20923716nY c;
    public final C20899516je d;
    public final C20893216id e;
    public final C20894116im f;
    public final MultiRTCBizComponent g;
    public final AnchorUILayoutManager h;
    public final PushModeManagerService i;
    public final String j;
    public final CompositeDisposable k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6138m;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.k.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    public final IRoom LIZ() {
        IRoomBase iRoomBaseSF0 = this.b.getRoomContext().sF0();
        if (iRoomBaseSF0 instanceof IRoom) {
            return (IRoom) iRoomBaseSF0;
        }
        return null;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(this.a.getMessageService().i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new MultiSwitchToPkImpl$attach$1(this), 539)), this.k);
    }

    @Override // X.InterfaceC20913616lv
    public final void p(C20914216m1 c20914216m1) {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20920216mz interfaceC20920216mzLIZJ = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ != null) {
            long channelID = this.a.getChannelID();
            long roomID = this.a.getRoomID();
            if (c20914216m1.LJIIL) {
                i = 30;
            } else if (c20914216m1.LIZLLL != null) {
                i = 27;
            } else {
                IBattleShellConfig iBattleShellConfig = c20914216m1.LJIIIIZZ;
                if (iBattleShellConfig != null && iBattleShellConfig.getType() > 0) {
                    i = 28;
                } else {
                    IBattleConfigSetting iBattleConfigSetting = c20914216m1.LJIILIIL;
                    if (iBattleConfigSetting != null) {
                        iBattleConfigSetting.getModType();
                        PkBaseDataContext.PKModType.Custom.getType();
                    }
                    i = 0;
                }
            }
            String json = GsonProtectorUtils.toJson(Json.getGson(), c20914216m1.LJIILIIL);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            interfaceC20920216mzLIZJ.a00(new C20961316tc(channelID, roomID, i, json), new AObjectS2S0200100_43(jCurrentTimeMillis, c20914216m1, this, 10), new AObjectS2S0200100_43(jCurrentTimeMillis, c20914216m1, this, 11));
        }
    }

    public final void LIZJ(C20914216m1 c20914216m1) {
        IAnchorLayoutInfo layoutInfo;
        IBattleAttachedInfo iBattleAttachedInfo;
        String eventTrackingInfo;
        ISwitchSceneData iSwitchSceneData;
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL;
        InterfaceC1162204Zt<AbstractC20907416kv> interfaceC1162204ZtDY0;
        C20914216m1 c20914216m12;
        int iIntValue;
        boolean z;
        InterfaceC1162204Zt<Integer> inviteType;
        String str;
        String idString;
        String ownerUserIdString;
        this.d.r = true;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) C20900316jm.LJJIIZ(this).LJ;
        Iterator it = copyOnWriteArrayList.iterator();
        long j = 0;
        boolean z2 = false;
        long jLIZ = 0;
        int i = 0;
        IAnchorLinkUser iAnchorLinkUser = null;
        while (it.hasNext()) {
            IAnchorLinkUser iAnchorLinkUser2 = (IAnchorLinkUser) it.next();
            IBaseUser user = iAnchorLinkUser2.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            IRoom iRoomLIZ = LIZ();
            if (iRoomLIZ != null) {
                ownerUserIdString = iRoomLIZ.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            if (!Intrinsics.areEqual(idString, ownerUserIdString)) {
                C20991716yW c20991716yWLJIIIIZZ = this.c.LJJIFFI().LJIIIIZZ(iAnchorLinkUser2.getLinkMicIdStr());
                if (c20991716yWLJIIIIZZ != null && c20991716yWLJIIIIZZ.LJFF) {
                    i = 1;
                }
                IBaseUser user2 = iAnchorLinkUser2.getUser();
                Intrinsics.checkNotNull(user2);
                jLIZ = C0AYN.LIZ(user2);
                iAnchorLinkUser = iAnchorLinkUser2;
            }
        }
        if (copyOnWriteArrayList.size() != 2) {
            C20900316jm.LJJJJI(this).LJJJJJL();
        }
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL2 = C20900316jm.LJJJLL(this);
        if (iPKLinkBizDataServiceLJJJLL2 != null) {
            if (c20914216m1 != null) {
                c20914216m1.LIZIZ = iAnchorLinkUser;
                String strLIZJ = C20900316jm.LJJIJLIJ(this).LIZJ();
                String str2 = "";
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                c20914216m1.LJFF = strLIZJ;
                C20906116ki c20906116kiLJIILJJIL = C20900316jm.LJIILJJIL(this);
                if (c20906116kiLJIILJJIL != null && (str = c20906116kiLJIILJJIL.LJIIJJI) != null) {
                    str2 = str;
                }
                c20914216m1.LJI = str2;
                InterfaceC20893416if interfaceC20893416ifLJJIJL = C20900316jm.LJJIJL(this);
                if (interfaceC20893416ifLJJIJL != null && (inviteType = interfaceC20893416ifLJJIJL.getInviteType()) != null) {
                    iIntValue = inviteType.getValue().intValue();
                } else {
                    iIntValue = 0;
                }
                c20914216m1.LJII = iIntValue;
                C20906116ki c20906116kiLJIILJJIL2 = C20900316jm.LJIILJJIL(this);
                if (c20906116kiLJIILJJIL2 != null && c20906116kiLJIILJJIL2.LJIIZILJ > 0) {
                    C20906116ki c20906116kiLJIILJJIL3 = C20900316jm.LJIILJJIL(this);
                    if (c20906116kiLJIILJJIL3 != null) {
                        j = c20906116kiLJIILJJIL3.LJIIZILJ;
                    }
                } else {
                    j = this.d.p;
                }
                c20914216m1.LJIIIZ = j;
                C20906116ki c20906116kiLJIILJJIL4 = C20900316jm.LJIILJJIL(this);
                if (c20906116kiLJIILJJIL4 != null && c20906116kiLJIILJJIL4.LIZJ != 1) {
                    z = c20906116kiLJIILJJIL4.LJIJI;
                } else {
                    z = false;
                }
                c20914216m1.LJIIJ = z;
                C20906116ki c20906116kiLJIILJJIL5 = C20900316jm.LJIILJJIL(this);
                if (c20906116kiLJIILJJIL5 != null) {
                    z2 = c20906116kiLJIILJJIL5.LJI;
                }
                c20914216m1.LJIIJJI = z2;
                c20914216m1.LJIILJJIL = this.d.l;
                c20914216m12 = c20914216m1;
            } else {
                c20914216m12 = null;
            }
            iPKLinkBizDataServiceLJJJLL2.wU(c20914216m12);
        }
        this.c.LIZJ(C20900316jm.LJJLL(this).LJ());
        if (((CopyOnWriteArrayList) C20900316jm.LJJIIZ(this).LJ).size() == 2) {
            int i2 = this.d.f4312m;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCrossRoomStats targetRoomId=");
            sb.append(jLIZ);
            sb.append(" guestIsBackground=");
            sb.append(i2);
            C21223317um.LIZLLL("ttlive_anchor_link", StringBuilderCache.release(sb));
            DisposableKt.bind(C17AR.LIZ(this.a.LLZ().LIZJ(C20900316jm.LJJIJLIJ(this).LIZ(), this.a.getRoomID(), jLIZ, i, i2)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(141), 536), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(142), 538)), this.k);
        }
        C20907816kz c20907816kz = C20907816kz.LIZIZ;
        InterfaceC20893416if interfaceC20893416ifLJJIJL2 = C20900316jm.LJJIJL(this);
        if (interfaceC20893416ifLJJIJL2 != null && (interfaceC1162204ZtDY0 = interfaceC20893416ifLJJIJL2.dY0()) != null) {
            interfaceC1162204ZtDY0.setValue(c20907816kz);
        }
        InterfaceC20907116ks interfaceC20907116ksLJJIJIIJI = C20900316jm.LJJIJIIJI(this);
        if (interfaceC20907116ksLJJIJIIJI != null) {
            interfaceC20907116ksLJJIJIIJI.C9("switchToPk", c20907816kz);
        }
        C20887416hh c20887416hh = C20887416hh.LIZ;
        c20887416hh.getClass();
        if (((Boolean) C20887416hh.LJIILJJIL.getValue(c20887416hh, C20887416hh.LIZIZ[12])).booleanValue() && (iPKLinkBizDataServiceLJJJLL = C20900316jm.LJJJLL(this)) != null) {
            iPKLinkBizDataServiceLJJJLL.ks();
        }
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
        if (interfaceC20887716hkLJJIFFI != null) {
            long channelId = C20900316jm.LIZLLL(this).getChannelId();
            String strLJIILIIL = C20900316jm.LJJLIIIIJ(this).LJIILIIL();
            String strLIZLLL = C20900316jm.LJJLIIIIJ(this).LIZLLL();
            PkAnchorLaunchType pkAnchorLaunchType = PkAnchorLaunchType.SWITCH_FROM_LINK;
            IMultiRtcInfoBridge iMultiRtcInfoBridgeLJIIIIZZ = C20900316jm.LJJLIIIIJ(this).LJIIIIZZ();
            IMultiLiveCoreInfo iMultiLiveCoreInfoLJII = C20900316jm.LJJLIIIIJ(this).LJII();
            if (c20914216m1 != null && (iSwitchSceneData = c20914216m1.LIZ) != null) {
                layoutInfo = iSwitchSceneData.getLayoutInfo();
            } else {
                layoutInfo = null;
                if (c20914216m1 == null) {
                    iBattleAttachedInfo = null;
                }
                eventTrackingInfo = null;
                interfaceC20887716hkLJJIFFI.Od(4, C20894016il.LIZJ(channelId, strLJIILIIL, strLIZLLL, pkAnchorLaunchType, false, iMultiRtcInfoBridgeLJIIIIZZ, iMultiLiveCoreInfoLJII, layoutInfo, iBattleAttachedInfo, eventTrackingInfo));
            }
            iBattleAttachedInfo = c20914216m1.LJIILL;
            ISwitchSceneData iSwitchSceneData2 = c20914216m1.LIZ;
            if (iSwitchSceneData2 != null) {
                eventTrackingInfo = iSwitchSceneData2.getEventTrackingInfo();
            } else {
                eventTrackingInfo = null;
            }
            interfaceC20887716hkLJJIFFI.Od(4, C20894016il.LIZJ(channelId, strLJIILIIL, strLIZLLL, pkAnchorLaunchType, false, iMultiRtcInfoBridgeLJIIIIZZ, iMultiLiveCoreInfoLJII, layoutInfo, iBattleAttachedInfo, eventTrackingInfo));
        }
        this.d.l = null;
    }

    public MultiSwitchToPkImpl(InterfaceC20900716jq context, InterfaceC1487320ohL roomService, InterfaceC20923716nY rtcManager, C20899516je bizDataContext, C20893216id linkContext, C20894116im pkContextHolder, MultiRTCBizComponent multiRTCBizComponent, AnchorUILayoutManager uiLayoutManager, PushModeManagerService pushModeManagerService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(linkContext, "linkContext");
        Intrinsics.checkNotNullParameter(pkContextHolder, "pkContextHolder");
        Intrinsics.checkNotNullParameter(multiRTCBizComponent, "multiRTCBizComponent");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(pushModeManagerService, "pushModeManagerService");
        this.a = context;
        this.b = roomService;
        this.c = rtcManager;
        this.d = bizDataContext;
        this.e = linkContext;
        this.f = pkContextHolder;
        this.g = multiRTCBizComponent;
        this.h = uiLayoutManager;
        this.i = pushModeManagerService;
        this.j = "MultiSwitchToPkImpl";
        this.k = new CompositeDisposable();
        this.l = C20940616qH.LJFF();
        this.f6138m = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }
}
