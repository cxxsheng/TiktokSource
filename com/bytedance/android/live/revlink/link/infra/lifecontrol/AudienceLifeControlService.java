package com.bytedance.android.live.revlink.link.infra.lifecontrol;

import X.C07VH;
import X.C0AX5;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1627510sLS;
import X.C17AR;
import X.C183P;
import X.C1989707k4;
import X.C20863616dr;
import X.C20864816e3;
import X.C20871116f4;
import X.C20871216f5;
import X.C20871916fC;
import X.C20872016fD;
import X.C20876016fr;
import X.C20887516hi;
import X.C20892816iZ;
import X.C20894016il;
import X.C20900316jm;
import X.C20936016pX;
import X.C20974516vk;
import X.C21000716zy;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.C658270Pl8;
import X.InterfaceC1487320ohL;
import X.InterfaceC1628390sMs;
import X.InterfaceC1641590siA;
import X.InterfaceC20867216eR;
import X.InterfaceC20872216fF;
import X.InterfaceC20873516fS;
import X.InterfaceC20880116gW;
import X.InterfaceC20887716hk;
import X.InterfaceC20896116j6;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20941316qO;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AudienceLifeControlService implements C07VH, InterfaceC20873516fS, InterfaceC20872216fF {
    public final InterfaceC1487320ohL a;
    public final InterfaceC1641590siA b;
    public final InterfaceC1628390sMs c;
    public final InterfaceC20896516jA d;
    public final InterfaceC20901816k1 e;
    public final CompositeDisposable f;
    public final PKLongBizHandler g;
    public boolean h;

    @Override // X.InterfaceC20872216fF
    public final void Fg(int i, Function0<Unit> function0, boolean z, String reqSrc, boolean z2) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.e;
    }

    @Override // X.InterfaceC20872216fF
    public final InterfaceC20941316qO getLinkUserCenter() {
        InterfaceC20941316qO interfaceC20941316qOI0 = this.e.I0();
        if (interfaceC20941316qOI0 == null) {
            return C20872016fD.LIZ();
        }
        return interfaceC20941316qOI0;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.f.clear();
        PKLongBizHandler pKLongBizHandler = this.g;
        if (pKLongBizHandler != null) {
            pKLongBizHandler.LJ.clear();
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        long id;
        if (!C20864816e3.LIZ()) {
            return;
        }
        IRoom iRoom = (IRoom) this.a.getRoomContext().sF0();
        DisposableKt.bind(C17AR.LJ(this.d.E21(), false, new AObjectS332S0100000_43(this, BalanceExecutionNormalLow.ID)), this.f);
        LIZ(iRoom, false);
        InterfaceC1641590siA interfaceC1641590siA = this.b;
        C2482709hO c2482709hO = C2482709hO.LJFF;
        DisposableKt.bind(interfaceC1641590siA.i91(C2482809hP.LIZ(c2482709hO), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 349)), this.f);
        DisposableKt.bind(this.b.i91(C2482809hP.LIZJ(c2482709hO), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass3(this), 350)), this.f);
        ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).syncMultiAnchorList();
        PKLongBizHandler pKLongBizHandler = this.g;
        if (pKLongBizHandler != null) {
            pKLongBizHandler.LIZ();
        }
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 101));
        ((C20876016fr) pairLIZ.getFirst()).Zk1().LIZLLL(this);
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        C20871916fC.LIZ(C20876016fr.d);
        C20974516vk.LIZ(c1627510sLS, "MultiLinkControlContext", this.e);
        C20876016fr c20876016fr = (C20876016fr) pairLIZ.getFirst();
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        c20876016fr.al1(id);
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.f);
    }

    /* renamed from: com.bytedance.android.live.revlink.link.infra.lifecontrol.AudienceLifeControlService$onStart$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<ILinkerMessage, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, AudienceLifeControlService.class, "onLinkerMessage", "onLinkerMessage(Lcom/bytedance/android/livesdk/link/model/ILinkerMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ILinkerMessage iLinkerMessage) {
            invoke2(iLinkerMessage);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ILinkerMessage p0) {
            List<IAnchorLinkUserBridge> linkUsers;
            Intrinsics.checkNotNullParameter(p0, "p0");
            AudienceLifeControlService audienceLifeControlService = (AudienceLifeControlService) this.receiver;
            audienceLifeControlService.getClass();
            if (((int) p0.getScene()) == 7 && ((int) p0.getType()) == 6) {
                Integer numValueOf = null;
                if (!C20900316jm.LJJJJIZL(audienceLifeControlService).LJ()) {
                    C21223317um.LJ("ttlive_anchor_link", "audience loadMultiAnchorLinkWidget by enter message", null);
                }
                if (!C20900316jm.LJJJJIZL(audienceLifeControlService).LJ()) {
                    C20900316jm.LJJJIL(audienceLifeControlService).LIZLLL(MultiEnterRoomTracer.MultiLoadSource.LinkerEnter);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadRevLinkAudienceWidget from onLinkerMessage, channelId=");
                sb.append(p0.getLinkerId());
                C21223317um.LIZLLL("AudienceLifeControlManager", StringBuilderCache.release(sb));
                InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(audienceLifeControlService);
                if (interfaceC20887716hkLJJIFFI != null) {
                    interfaceC20887716hkLJJIFFI.Od(64, C20894016il.LIZIZ(7, p0.getLinkerId(), C20871216f5.LIZIZ, "", C20887516hi.LIZIZ(p0)));
                }
                ILinkerEnterContentBridge enter = p0.getEnter();
                if (enter != null && (linkUsers = enter.getLinkUsers()) != null) {
                    numValueOf = Integer.valueOf(linkUsers.size());
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("connection_type", "anchor");
                linkedHashMap.put("anchor_connect_status", String.valueOf(numValueOf));
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                C20900316jm.LJIJJ(audienceLifeControlService).LJIIL(c20936016pX);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_transform", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.link.infra.lifecontrol.AudienceLifeControlService$onStart$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<ILinkMicBattleMessageBridge, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, AudienceLifeControlService.class, "onBattleMessage", "onBattleMessage(Lcom/bytedance/android/livesdk/link/model/bridge/ILinkMicBattleMessageBridge;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ILinkMicBattleMessageBridge iLinkMicBattleMessageBridge) {
            invoke2(iLinkMicBattleMessageBridge);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ILinkMicBattleMessageBridge p0) {
            int iLIZJ;
            long channelId;
            IBattleMessageSetting battleSetting;
            String strLJ;
            Intrinsics.checkNotNullParameter(p0, "p0");
            AudienceLifeControlService audienceLifeControlService = (AudienceLifeControlService) this.receiver;
            audienceLifeControlService.getClass();
            ILinkMicBattleMessage iLinkMicBattleMessage = (ILinkMicBattleMessage) p0.castTo(ILinkMicBattleMessage.class);
            InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(audienceLifeControlService);
            if (interfaceC20887716hkLJJIFFI != null) {
                iLIZJ = interfaceC20887716hkLJJIFFI.LIZJ();
            } else {
                iLIZJ = 0;
            }
            boolean zLIZ = C20863616dr.LIZ(iLIZJ, 4);
            boolean zLIZ2 = C20863616dr.LIZ(iLIZJ, 64);
            C20900316jm.LJJIIJZLJL(audienceLifeControlService).LJ(iLinkMicBattleMessage, zLIZ, zLIZ2);
            if (!zLIZ && !zLIZ2) {
                C21000716zy c21000716zy = C21000716zy.LIZ;
                c21000716zy.getClass();
                if (((Boolean) C21000716zy.LJJJJL.getValue(c21000716zy, C21000716zy.LIZIZ[46])).booleanValue() && (battleSetting = iLinkMicBattleMessage.getBattleSetting()) != null && battleSetting.getBattleType() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receive multi pk battle in live ");
                    IBattleMessageSetting battleSetting2 = iLinkMicBattleMessage.getBattleSetting();
                    if (battleSetting2 != null) {
                        strLJ = C20892816iZ.LJ(battleSetting2);
                    } else {
                        strLJ = null;
                    }
                    sb.append(strLJ);
                    C21223317um.LIZJ(4, "AudienceLifeControlManager", StringBuilderCache.release(sb), null);
                    return;
                }
                IBattleMessageSetting battleSetting3 = iLinkMicBattleMessage.getBattleSetting();
                if (battleSetting3 != null) {
                    channelId = battleSetting3.getChannelId();
                } else {
                    channelId = 0;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadRevLinkAudienceWidget from battleMsg, channelId=");
                sb2.append(channelId);
                C21223317um.LIZLLL("AudienceLifeControlManager", StringBuilderCache.release(sb2));
                InterfaceC20887716hk interfaceC20887716hkLJJIFFI2 = C20900316jm.LJJIFFI(audienceLifeControlService);
                if (interfaceC20887716hkLJJIFFI2 == null) {
                    return;
                }
                interfaceC20887716hkLJJIFFI2.Od(4, C20894016il.LIZIZ(1, channelId, C20871216f5.LIZIZ, null, null));
            }
        }
    }

    public final void LIZ(IRoom iRoom, boolean z) {
        Map map;
        int i;
        int iLIZJ;
        Map<String, Long> mapLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncRoomState with linkerMap: ");
        if (iRoom != null && (mapLIZ = C0AX5.LIZ(iRoom)) != null) {
            map = MapsKt__MapsKt.toMap(mapLIZ);
        } else {
            map = null;
        }
        sb.append(map);
        int i2 = 4;
        C21223317um.LIZJ(4, "AudienceLifeControlManager", StringBuilderCache.release(sb), null);
        if (iRoom != null) {
            Long l = C0AX5.LIZ(iRoom).get("7");
            if (l != null || (l = C0AX5.LIZ(iRoom).get(ProfileManager.VERSION)) != null) {
                long jLongValue = l.longValue();
                if (C0AX5.LIZ(iRoom).containsKey("7")) {
                    i = 7;
                } else {
                    i = 1;
                }
                C1989707k4 c1989707k4 = new C1989707k4(jLongValue, i);
                long j = c1989707k4.LIZ;
                InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
                if (interfaceC20887716hkLJJIFFI != null) {
                    iLIZJ = interfaceC20887716hkLJJIFFI.LIZJ();
                } else {
                    iLIZJ = 0;
                }
                if (!z || (!C20863616dr.LIZ(iLIZJ, 64) && !C20863616dr.LIZ(iLIZJ, 4))) {
                    C20900316jm.LJJJIL(this).LIZLLL(MultiEnterRoomTracer.MultiLoadSource.RoomEnter);
                }
                int i3 = c1989707k4.LIZIZ;
                if (i3 != 1) {
                    if (i3 != 7) {
                        C21223317um.LIZJ(4, "AudienceLifeControlManager", "oooooooops expect scene", null);
                        return;
                    }
                    i2 = 64;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadRevLinkAudienceWidget, channelId=");
                sb2.append(j);
                sb2.append(", scene=");
                sb2.append(c1989707k4.LIZIZ);
                C21223317um.LIZLLL("AudienceLifeControlManager", StringBuilderCache.release(sb2));
                if (!this.h && C20900316jm.LJFF(this).LIZ() && j > 0) {
                    this.h = true;
                    InterfaceC20941316qO interfaceC20941316qOI0 = getLinkInstanceService().I0();
                    if (interfaceC20941316qOI0 != null) {
                        interfaceC20941316qOI0.LJIIZILJ(7, 4, j, "enter_room_preload");
                    }
                }
                ((InterfaceC20880116gW) C20900316jm.LJFF(this).LIZIZ.getValue()).getDelayLoadLinkWidget();
                InterfaceC20887716hk interfaceC20887716hkLJJIFFI2 = C20900316jm.LJJIFFI(this);
                if (interfaceC20887716hkLJJIFFI2 != null) {
                    interfaceC20887716hkLJJIFFI2.Od(i2, C20894016il.LIZIZ(c1989707k4.LIZIZ, j, C20871116f4.LIZIZ, null, null));
                }
            }
        }
    }

    public AudienceLifeControlService(InterfaceC1487320ohL revRoomService, InterfaceC1641590siA messageService, InterfaceC1628390sMs messageManagerService, InterfaceC20896516jA linkDataSet, InterfaceC20901816k1 linkInstanceService) {
        PKLongBizHandler pKLongBizHandler;
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        Intrinsics.checkNotNullParameter(linkDataSet, "linkDataSet");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.a = revRoomService;
        this.b = messageService;
        this.c = messageManagerService;
        this.d = linkDataSet;
        this.e = linkInstanceService;
        this.f = new CompositeDisposable();
        if (C20864816e3.LIZ()) {
            pKLongBizHandler = new PKLongBizHandler(false, messageService, messageManagerService, revRoomService);
        } else {
            pKLongBizHandler = null;
        }
        this.g = pKLongBizHandler;
    }
}
