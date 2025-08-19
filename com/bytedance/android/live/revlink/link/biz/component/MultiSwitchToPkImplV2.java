package com.bytedance.android.live.revlink.link.biz.component;

import X.AbstractC20907416kv;
import X.AbstractC20930516oe;
import X.AnonymousClass1768;
import X.C0AKV;
import X.C0AYN;
import X.C0QCX;
import X.C17AR;
import X.C20523015Cf;
import X.C20864816e3;
import X.C20870016et;
import X.C20874416fb;
import X.C20887416hh;
import X.C20893216id;
import X.C20894016il;
import X.C20894116im;
import X.C20899516je;
import X.C20900316jm;
import X.C20906116ki;
import X.C20906916kq;
import X.C20907816kz;
import X.C20910316lO;
import X.C20914216m1;
import X.C20914516m4;
import X.C20915116mA;
import X.C20915316mC;
import X.C20915516mE;
import X.C20916416mN;
import X.C20917516mY;
import X.C20918016md;
import X.C20918116me;
import X.C20918316mg;
import X.C20918416mh;
import X.C20918816ml;
import X.C20926716o2;
import X.C20927116o6;
import X.C20940616qH;
import X.C20956516sq;
import X.C20974716vm;
import X.C20975216vr;
import X.C20991716yW;
import X.C21223317um;
import X.C21244217y9;
import X.C2482709hO;
import X.C2482809hP;
import X.C658270Pl8;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1487320ohL;
import X.InterfaceC20887716hk;
import X.InterfaceC20888816hv;
import X.InterfaceC20893416if;
import X.InterfaceC20894716is;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20905216kZ;
import X.InterfaceC20907116ks;
import X.InterfaceC20912116lg;
import X.InterfaceC20913616lv;
import X.InterfaceC20919616mt;
import X.InterfaceC20923716nY;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.control.launchcontext.PkAnchorLaunchType;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.link.core.UILayoutServerIndex;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService;
import com.bytedance.android.livesdk.link.model.IAnchorLayoutInfo;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfData;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.MapKt;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiSwitchToPkImplV2 implements InterfaceC20888816hv, InterfaceC20913616lv {
    public final C20974716vm a;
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

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.k.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return getContext();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        LiveData<AbstractC20930516oe> liveDataN61;
        Disposable disposableLIZLLL;
        DisposableKt.bind(this.a.getMessageService().i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new MultiSwitchToPkImplV2$attach$1(this), 526)), this.k);
        DisposableKt.bind(C17AR.LIZLLL(this.a.getUiLayout(), new MultiSwitchToPkImplV2$attach$2(this)), this.k);
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && (liveDataN61 = interfaceC20912116lgLJJL.n61()) != null && (disposableLIZLLL = C17AR.LIZLLL(liveDataN61, new MultiSwitchToPkImplV2$attach$3(this))) != null) {
            DisposableKt.bind(disposableLIZLLL, this.k);
        }
        DisposableKt.bind(C20900316jm.LJJIIZ(this).LJ(new MultiSwitchToPkImplV2$attach$4(this)), this.k);
    }

    @Override // X.InterfaceC20913616lv
    public final void p(C20914216m1 c20914216m1) {
        IBattleAttachedInfo value;
        BizType bizType;
        IBattleSelfData iBattleSelfData;
        ISpecifyGiftConfig specifyGiftConfig;
        long jLJII;
        C20926716o2 c20926716o2;
        String str;
        PkAnchorLauncher pkAnchorLauncherZk1;
        C20914516m4 c20914516m4Qw0;
        IAnchorLayoutInfo layoutInfo;
        String eventTrackingInfo;
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL;
        InterfaceC1162204Zt<AbstractC20907416kv> interfaceC1162204ZtDY0;
        String str2;
        int iIntValue;
        boolean z;
        boolean z2;
        InterfaceC1162204Zt<Integer> inviteType;
        String idString;
        String ownerUserIdString;
        IRoom iRoom;
        InterfaceC1162704Zy<IBattleAttachedInfo> interfaceC1162704ZyGn;
        c20914216m1.LIZ = c20914216m1.LIZ;
        c20914216m1.LIZJ = false;
        InterfaceC20893416if interfaceC20893416ifLJJIJL = C20900316jm.LJJIJL(this);
        IRoom iRoom2 = null;
        if (interfaceC20893416ifLJJIJL != null && (interfaceC1162704ZyGn = interfaceC20893416ifLJJIJL.Gn()) != null) {
            value = interfaceC1162704ZyGn.getValue();
        } else {
            value = null;
        }
        c20914216m1.LJIILL = value;
        this.d.r = true;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) C20900316jm.LJJIIZ(this).LJ;
        Iterator it = copyOnWriteArrayList.iterator();
        long j = 0;
        int i = 0;
        IAnchorLinkUser iAnchorLinkUser = null;
        long jLIZ = 0;
        while (it.hasNext()) {
            IAnchorLinkUser iAnchorLinkUser2 = (IAnchorLinkUser) it.next();
            IBaseUser user = iAnchorLinkUser2.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            IRoomBase iRoomBaseSF0 = this.b.getRoomContext().sF0();
            if ((iRoomBaseSF0 instanceof IRoom) && (iRoom = (IRoom) iRoomBaseSF0) != null) {
                ownerUserIdString = iRoom.getOwnerUserIdString();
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
        String strLIZ = "";
        if (iPKLinkBizDataServiceLJJJLL2 != null) {
            c20914216m1.LIZIZ = iAnchorLinkUser;
            String strLIZJ = C20900316jm.LJJIJLIJ(this).LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            c20914216m1.LJFF = strLIZJ;
            C20906116ki c20906116kiLJIILJJIL = C20900316jm.LJIILJJIL(this);
            if (c20906116kiLJIILJJIL == null || (str2 = c20906116kiLJIILJJIL.LJIIJJI) == null) {
                str2 = "";
            }
            c20914216m1.LJI = str2;
            InterfaceC20893416if interfaceC20893416ifLJJIJL2 = C20900316jm.LJJIJL(this);
            if (interfaceC20893416ifLJJIJL2 != null && (inviteType = interfaceC20893416ifLJJIJL2.getInviteType()) != null) {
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
            } else {
                z2 = false;
            }
            c20914216m1.LJIIJJI = z2;
            c20914216m1.LJIILJJIL = this.d.l;
            iPKLinkBizDataServiceLJJJLL2.wU(c20914216m1);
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
            DisposableKt.bind(C17AR.LIZ(this.a.LLZ().LIZJ(C20900316jm.LJJIJLIJ(this).LIZ(), this.a.getRoomID(), jLIZ, i, i2)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(136), 521), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(137), 524)), this.k);
        }
        C20907816kz c20907816kz = C20907816kz.LIZIZ;
        InterfaceC20893416if interfaceC20893416ifLJJIJL3 = C20900316jm.LJJIJL(this);
        if (interfaceC20893416ifLJJIJL3 != null && (interfaceC1162204ZtDY0 = interfaceC20893416ifLJJIJL3.dY0()) != null) {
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
            ISwitchSceneData iSwitchSceneData = c20914216m1.LIZ;
            if (iSwitchSceneData != null) {
                layoutInfo = iSwitchSceneData.getLayoutInfo();
            } else {
                layoutInfo = null;
            }
            IBattleAttachedInfo iBattleAttachedInfo = c20914216m1.LJIILL;
            ISwitchSceneData iSwitchSceneData2 = c20914216m1.LIZ;
            if (iSwitchSceneData2 != null) {
                eventTrackingInfo = iSwitchSceneData2.getEventTrackingInfo();
            } else {
                eventTrackingInfo = null;
            }
            interfaceC20887716hkLJJIFFI.Od(4, C20894016il.LIZJ(channelId, strLJIILIIL, strLIZLLL, pkAnchorLaunchType, false, iMultiRtcInfoBridgeLJIIIIZZ, iMultiLiveCoreInfoLJII, layoutInfo, iBattleAttachedInfo, eventTrackingInfo));
        }
        if (this.d.l == null) {
            bizType = BizType.PK;
        } else {
            bizType = BizType.OpenGame;
        }
        bizType.ordinal();
        this.d.l = null;
        C20916416mN c20916416mN = c20914216m1.LIZLLL;
        InterfaceC20919616mt interfaceC20919616mtLJJJLIIL = C20900316jm.LJJJLIIL(this);
        if (interfaceC20919616mtLJJJLIIL != null && (c20914516m4Qw0 = interfaceC20919616mtLJJJLIIL.Qw0()) != null) {
            iBattleSelfData = c20914516m4Qw0.LIZ;
        } else {
            iBattleSelfData = null;
        }
        IBattleShellConfig iBattleShellConfig = c20914216m1.LJIIIIZZ;
        boolean z3 = c20914216m1.LJIIL;
        IBattleConfigSetting iBattleConfigSetting = c20914216m1.LJIILIIL;
        if (iBattleConfigSetting != null) {
            specifyGiftConfig = iBattleConfigSetting.getSpecifyGiftConfig();
        } else {
            specifyGiftConfig = null;
        }
        IBattleConfigSetting iBattleConfigSetting2 = c20914216m1.LJIILIIL;
        if (c20916416mN != null) {
            jLJII = c20916416mN.LIZ;
        } else if (iBattleSelfData != null) {
            jLJII = iBattleSelfData.getPkCustomDuration();
        } else {
            jLJII = AnonymousClass1768.LJII();
        }
        int i3 = c20914216m1.LJII;
        if (C0QCX.LIZ.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C20900316jm.LIZLLL(this).getChannelId());
            sb2.append(C20900316jm.LJJLIIIIJ(this).LIZ());
            sb2.append('0');
            sb2.append(i3);
            strLIZ = C21244217y9.LIZ(StringBuilderCache.release(sb2));
        }
        C20915516mE c20915516mEC1 = getContext().c1();
        int i4 = c20914216m1.LJ;
        c20915516mEC1.getClass();
        C20927116o6 c20927116o6 = new C20927116o6(jLJII, 1, null, C20915516mE.LIZLLL(i4), null, strLIZ, null, c20914216m1.LJIILIIL, 212);
        if (c20916416mN != null && c20916416mN.LIZIZ != null) {
            c20926716o2 = new C20926716o2(c20927116o6, new C20918416mh(1, c20916416mN.LIZIZ), "Vote");
        } else if (iBattleSelfData != null) {
            c20926716o2 = new C20926716o2(c20927116o6, new C20917516mY(1, PlayMode.PERSONAL_PK, iBattleSelfData, null), "CustomPlay");
        } else if (iBattleShellConfig != null) {
            c20926716o2 = new C20926716o2(c20927116o6, new C20918116me(1, PlayMode.PERSONAL_PK, iBattleShellConfig), "ShellPk");
        } else if (z3) {
            c20926716o2 = new C20926716o2(c20927116o6, new C20915316mC(1, null), "BreakThrough");
        } else if (specifyGiftConfig != null) {
            c20926716o2 = new C20926716o2(c20927116o6, new C20918316mg(1, PlayMode.PERSONAL_PK, specifyGiftConfig), "SpecifyGiftPk");
        } else if (iBattleConfigSetting2 != null && iBattleConfigSetting2.getModType() == PkBaseDataContext.PKModType.Custom.getType()) {
            c20926716o2 = new C20926716o2(c20927116o6, new C20918016md(1, PlayMode.PERSONAL_PK, iBattleConfigSetting2.getCustomConfig()), "NewCustomPlay");
        } else if (iBattleConfigSetting2 != null && iBattleConfigSetting2.getModType() == PkBaseDataContext.PKModType.SeasonRank.getType()) {
            c20926716o2 = new C20926716o2(c20927116o6, C20915116mA.LIZIZ, "NormalPk");
        } else {
            c20926716o2 = new C20926716o2(c20927116o6, new C20918816ml(1, PlayMode.PERSONAL_PK), "NormalPk");
        }
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && (pkAnchorLauncherZk1 = interfaceC20912116lgLJJL.zk1()) != null) {
            pkAnchorLauncherZk1.LJ(c20926716o2, null, null);
        }
        C20956516sq c20956516sq = C20956516sq.LIZ;
        c20956516sq.getClass();
        if (((Boolean) C20956516sq.LJIIIIZZ.getValue(c20956516sq, C20956516sq.LIZIZ[6])).booleanValue() && C20864816e3.LIZ()) {
            LIZ(1, false);
        }
        if (c20914216m1.LIZLLL != null) {
            C20910316lO c20910316lOLJJII = C20900316jm.LJJII(this);
            IRoomBase iRoomBaseSF02 = this.b.getRoomContext().sF0();
            if (iRoomBaseSF02 instanceof IRoom) {
                iRoom2 = (IRoom) iRoomBaseSF02;
            }
            if (c20914216m1.LJ == ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_MultipleMatches3.ordinal()) {
                str = "2in3pk";
            } else {
                str = "routine_pk";
            }
            C20910316lO.LIZ(c20910316lOLJJII, iRoom2, true, str, false, false, 56);
        }
    }

    public final void LIZ(int i, boolean z) {
        boolean z2;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            if (this.a.getScene() == 1) {
                C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "refreshClassicScene  switch to multi", null);
                this.d.g = true;
                InterfaceC20919616mt interfaceC20919616mtLJJJLIIL = C20900316jm.LJJJLIIL(this);
                if (interfaceC20919616mtLJJJLIIL != null) {
                    interfaceC20919616mtLJJJLIIL.reset();
                }
                ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).markSwitchToMulti(true);
                this.c.LIZJ(C20900316jm.LJJLL(this).LJ());
                InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
                if (interfaceC20887716hkLJJIFFI != null) {
                    InterfaceC20894716is interfaceC20894716isLJIIJ = C20900316jm.LJJLIIIIJ(this).LJIIJ();
                    if (interfaceC20894716isLJIIJ != null) {
                        interfaceC20894716isLJIIJ.S81(C20906916kq.LIZJ);
                    }
                    interfaceC20887716hkLJJIFFI.o4(4, true, false);
                }
                InterfaceC20887716hk interfaceC20887716hkLJJIFFI2 = C20900316jm.LJJIFFI(this);
                if (interfaceC20887716hkLJJIFFI2 != null) {
                    interfaceC20887716hkLJJIFFI2.Od(64, new C20870016et(null, null, null, null, C20874416fb.LIZ(7, this.a.getChannelID(), true), null, 47));
                    return;
                }
                return;
            }
            return;
        }
        if (this.a.getScene() != 7) {
            return;
        }
        C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "refreshClassicScene  switch to double", null);
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI3 = C20900316jm.LJJIFFI(this);
        if (interfaceC20887716hkLJJIFFI3 != null) {
            interfaceC20887716hkLJJIFFI3.Od(4, new C20870016et(null, null, null, null, C20874416fb.LIZ(1, this.a.getChannelID(), !z), null, 47));
        }
        AnchorUILayoutManager anchorUILayoutManager = this.h;
        int iOrdinal = UILayoutServerIndex.Normal.ordinal();
        int iOrdinal2 = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown.ordinal();
        int iOrdinal3 = IAnchorUpdateLayoutContent.AnchorUIOperationType.OperationUnknown.ordinal();
        C0AKV value = this.a.LIZIZ().getValue();
        if (value == null) {
            value = new C0AKV(MapKt.kmpMapOf(new Pair[0]));
        }
        anchorUILayoutManager.LJFF(new C20975216vr(iOrdinal, iOrdinal2, iOrdinal3, false, "", value), "switch_to_pk");
    }

    public MultiSwitchToPkImplV2(C20974716vm context, InterfaceC1487320ohL roomService, InterfaceC20923716nY rtcManager, C20899516je bizDataContext, C20893216id linkContext, C20894116im pkContextHolder, MultiRTCBizComponent multiRTCBizComponent, AnchorUILayoutManager uiLayoutManager, PushModeManagerService pushModeManagerService, AutoStartPKComponent autoStartPKComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(linkContext, "linkContext");
        Intrinsics.checkNotNullParameter(pkContextHolder, "pkContextHolder");
        Intrinsics.checkNotNullParameter(multiRTCBizComponent, "multiRTCBizComponent");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(pushModeManagerService, "pushModeManagerService");
        Intrinsics.checkNotNullParameter(autoStartPKComponent, "autoStartPKComponent");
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
    }
}
