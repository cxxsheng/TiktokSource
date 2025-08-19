package com.bytedance.android.live.revlink.impl.pk.linkout;

import X.AbstractC20995716zA;
import X.AnonymousClass1768;
import X.C0POP;
import X.C1486800ogV;
import X.C15979067i;
import X.C1627510sLS;
import X.C172L;
import X.C183P;
import X.C183Q;
import X.C20867916eY;
import X.C20868316ec;
import X.C20868716eg;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903816kL;
import X.C20905416kb;
import X.C20905716ke;
import X.C20926116nw;
import X.C20931316om;
import X.C20932316ow;
import X.C20934616pJ;
import X.C20939916qA;
import X.C20940316qE;
import X.C20940916qK;
import X.C20982616x3;
import X.C20984016xH;
import X.C20984216xJ;
import X.C20984316xK;
import X.C20985716xY;
import X.C20991216yR;
import X.C21198317qk;
import X.C21248617yr;
import X.C951570alE;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1616790s4A;
import X.InterfaceC1641590siA;
import X.InterfaceC1642330sjM;
import X.InterfaceC1644100smD;
import X.InterfaceC1702506eq;
import X.InterfaceC20862416df;
import X.InterfaceC20862716di;
import X.InterfaceC20897816jN;
import X.InterfaceC20901816k1;
import X.InterfaceC20905916kg;
import X.InterfaceC20920216mz;
import X.InterfaceC20941316qO;
import X.InterfaceC20945616r5;
import X.InterfaceC20948216rV;
import X.InterfaceC20949716rk;
import X.InterfaceC20960816tX;
import X.InterfaceC20961816th;
import X.InterfaceC20983316xA;
import X.InterfaceC210069172i;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS285S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import Y.AObjectS752S0100000_43;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenuelink.connect.ConnectAutoRejectType;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.live.revlink.impl.pk.linkout.PkAnchorControlService;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchManager;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessage;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class PkAnchorControlService extends AbstractC20995716zA implements InterfaceC210069172i, InterfaceC20983316xA {
    public final InterfaceC20862416df a;
    public final RevLinkInfraAnchorScope b;
    public IRoom d;
    public RevLinkDialog e;
    public PkLinkBizDataContext f;
    public C20931316om g;
    public C20926116nw h;
    public PkAutoMatchManager i;
    public C20934616pJ j;
    public C20985716xY k;
    public final CompositeDisposable c = new CompositeDisposable();
    public final AObjectS285S0000000_43 l = new AObjectS285S0000000_43(0);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS180S0100000_43 f6112m = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 55);

    @Override // X.InterfaceC20983316xA
    public final void LLD() {
    }

    @Override // X.InterfaceC20983316xA
    public final void LLILZ() {
    }

    @Override // X.InterfaceC20983316xA
    public final void LLLFZ() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a114";
    }

    @Override // X.AbstractC20995716zA, X.C0QCL, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC20983316xA
    public final void LLLJIL() {
        C20985716xY c20985716xY = this.k;
        if (c20985716xY != null) {
            c20985716xY.LLLJIL();
        }
    }

    @Override // X.InterfaceC20983316xA
    public final void LLLZIIL() {
        C20985716xY c20985716xY = this.k;
        if (c20985716xY != null) {
            c20985716xY.LLLZIIL();
        }
    }

    @Override // X.InterfaceC20983316xA
    public final void LLZL() {
        C20985716xY c20985716xY = this.k;
        if (c20985716xY != null) {
            c20985716xY.LLZL();
        }
    }

    @Override // X.InterfaceC210069172i
    public final InterfaceC20941316qO getLinkUserCenter() {
        return th().i;
    }

    @Override // X.InterfaceC210069172i
    public final InterfaceC20961816th B9() {
        return th().Ej();
    }

    public final PkLinkBizDataContext th() {
        PkLinkBizDataContext pkLinkBizDataContext = this.f;
        if (pkLinkBizDataContext != null) {
            return pkLinkBizDataContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pkLinkBizDataContext");
        return null;
    }

    @Override // X.InterfaceC210069172i
    public final List<IAnchorLinkUser> eB0() {
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> listLIZ;
        InterfaceC20905916kg interfaceC20905916kgLJII;
        MutableLiveData mutableLiveDataR3;
        IBaseUser iBaseUser;
        IRoom room;
        String strLJ;
        ArrayList arrayList = new ArrayList();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        String strLIZJ = null;
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) ((FlexModel) C21248617yr.LIZLLL(IAnchorLinkUser.class));
            iAnchorLinkUser.setUser(room.getOwner());
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                strLJ = c20903816kLLJIIIZ.LJ();
            } else {
                strLJ = null;
            }
            iAnchorLinkUser.setLinkMicIdStr(strLJ);
            iAnchorLinkUser.setStatus(2);
            arrayList.add(iAnchorLinkUser);
        }
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (interfaceC20905916kgLJII = c20905416kbLJJJJL.LJII()) != null && (mutableLiveDataR3 = interfaceC20905916kgLJII.R3()) != null && (iBaseUser = (IBaseUser) mutableLiveDataR3.getValue()) != null) {
            IAnchorLinkUser iAnchorLinkUser2 = (IAnchorLinkUser) ((FlexModel) C21248617yr.LIZLLL(IAnchorLinkUser.class));
            iAnchorLinkUser2.setUser(iBaseUser);
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null) {
                strLIZJ = c20903316kGLJJJJIZL.LIZJ();
            }
            iAnchorLinkUser2.setLinkMicIdStr(strLIZJ);
            iAnchorLinkUser2.setStatus(2);
            arrayList.add(iAnchorLinkUser2);
        }
        InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
        if (interfaceC210069172iLJJIZ != null && (linkUserCenter = interfaceC210069172iLJJIZ.getLinkUserCenter()) != null && (listLIZ = linkUserCenter.LIZ()) != null) {
            arrayList.addAll(listLIZ);
        }
        return arrayList;
    }

    @Override // X.C0QCL, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        MutableLiveData<ILinkMicBattlePrecisionMatchMessage> mutableLiveData;
        C20905716ke pkService;
        super.onDestroy();
        C20931316om c20931316om = this.g;
        if (c20931316om != null) {
            Disposable disposable = c20931316om.LJIILJJIL;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = c20931316om.LJIIZILJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            c20931316om.LJIILLIIL.dispose();
            Disposable disposable3 = c20931316om.LJIJI;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            Disposable disposable4 = c20931316om.LJIJ;
            if (disposable4 != null) {
                disposable4.dispose();
            }
            c20931316om.LJIJ("Destroy");
            InterfaceC20897816jN interfaceC20897816jN = c20931316om.LJI;
            if (interfaceC20897816jN != null && (pkService = interfaceC20897816jN.getPkService()) != null) {
                pkService.LJII(c20931316om.LJIJJLI);
            }
            c20931316om.LIZIZ.I.removeObserver(c20931316om.LJIJJ);
        }
        C20926116nw c20926116nw = this.h;
        if (c20926116nw != null) {
            c20926116nw.LJI.dispose();
            PkPrecisionMatchDataContext pkPrecisionMatchDataContext = c20926116nw.LJII;
            if (pkPrecisionMatchDataContext != null) {
                pkPrecisionMatchDataContext.onCleared();
            }
            PkPrecisionMatchDataContext pkPrecisionMatchDataContext2 = c20926116nw.LJII;
            if (pkPrecisionMatchDataContext2 != null && (mutableLiveData = pkPrecisionMatchDataContext2.w) != null) {
                mutableLiveData.removeObserver(c20926116nw.LJIIIIZZ);
            }
        }
        PkAutoMatchManager pkAutoMatchManager = this.i;
        if (pkAutoMatchManager != null) {
            pkAutoMatchManager.LJIIL();
        }
        C20934616pJ c20934616pJ = this.j;
        if (c20934616pJ != null) {
            c20934616pJ.LIZ();
        }
        this.c.dispose();
        th().F.removeObserver(this.l);
        th().P1.removeObserver(this.f6112m);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C20991216yR c20991216yRLJLJLJ;
        super.onCreate();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        IRoom room = null;
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        }
        this.d = room;
        Pair pairLIZ = C183P.LIZ(PkAnchorControlService$onCreate$pair$1.INSTANCE);
        C0POP c0pop = (C0POP) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c0pop.b.LIZ(c0pop, C0POP.c[0])).LIZLLL(this);
        C183Q.LIZ("IPKControlService", (C1627510sLS) pairLIZ.getFirst());
        this.c.add((Disposable) pairLIZ.getSecond());
        Pair pairLIZ2 = C183P.LIZ(new AObjectS521S0100000_43(this, 97));
        PkLinkBizDataContext pkLinkBizDataContext = (PkLinkBizDataContext) pairLIZ2.getFirst();
        Intrinsics.checkNotNullParameter(pkLinkBizDataContext, "<set-?>");
        this.f = pkLinkBizDataContext;
        th().k = this.a;
        C183Q.LIZ("IPKLinkDataService", th());
        C183Q.LIZ("IPKLinkBizDataService", th());
        this.c.add((Disposable) pairLIZ2.getSecond());
        Pair pairLIZ3 = C183P.LIZ(PkAnchorControlService$onCreate$customizePkPair$1.INSTANCE);
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ3.getFirst();
        Intrinsics.checkNotNullParameter(c1627510sLS, "<set-?>");
        C183Q.LIZ("IPKCustomizePlayDataService", c1627510sLS);
        this.c.add((Disposable) pairLIZ3.getSecond());
        if (this.g == null) {
            IRoom iRoom = this.d;
            if (iRoom == null) {
                iRoom = (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class));
            }
            this.g = new C20931316om(iRoom, th(), C20868716eg.LIZ(), (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class)), (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class)), (InterfaceC1641590siA) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class)), (InterfaceC20897816jN) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20897816jN.class)));
        }
        this.h = new C20926116nw(C20868716eg.LIZ(), (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class)), (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class)), (InterfaceC1641590siA) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class)), (InterfaceC20897816jN) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20897816jN.class)), new AObjectS332S0100000_43(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.i = new PkAutoMatchManager(this, C20868716eg.LIZ(), (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class)), (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class)), (InterfaceC1641590siA) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class)));
        this.j = new C20934616pJ((InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class)), (InterfaceC1641590siA) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class)), C20868716eg.LIZ(), (InterfaceC1644100smD) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1644100smD.class)), (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class)), new AObjectS752S0100000_43(this, 31), new AObjectS752S0100000_43(this, 32));
        th().F.observeForever(this.l);
        th().P1.observeForever(this.f6112m);
        PkLinkBizDataContext pkLinkBizDataContextTh = th();
        C951570alE c951570alE = pkLinkBizDataContextTh.T1;
        KProperty<?>[] kPropertyArr = PkLinkBizDataContext.H3;
        Disposable disposableSubscribe = ((InterfaceC1616790s4A) c951570alE.LIZ(pkLinkBizDataContextTh, kPropertyArr[0])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 148), 330));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
        PkLinkBizDataContext pkLinkBizDataContextTh2 = th();
        Disposable disposableSubscribe2 = ((InterfaceC1616790s4A) pkLinkBizDataContextTh2.V1.LIZ(pkLinkBizDataContextTh2, kPropertyArr[1])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 149), 331));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.c);
        }
        PkLinkBizDataContext pkLinkBizDataContextTh3 = th();
        Disposable disposableSubscribe3 = ((InterfaceC1616790s4A) pkLinkBizDataContextTh3.P.LIZ(pkLinkBizDataContextTh3, C20940316qE.U[8])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 150), 332));
        if (disposableSubscribe3 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.c);
        }
        InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
        if (interfaceC20862716diLIZLLL != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null) {
            c20991216yRLJLJLJ.LJJJLIIL(LiveTracingMonitorKt.EventModule.PK, new InterfaceC20949716rk() { // from class: X.16p0
                @Override // X.InterfaceC20949716rk
                public final void LIZ(String sdkApiName, JSONObject extra) throws JSONException {
                    C20924716ni c20924716niVv;
                    IUserVersionInfo iUserVersionInfo;
                    IRoom iRoomLJIILJJIL;
                    String secUid;
                    Intrinsics.checkNotNullParameter(sdkApiName, "sdkApiName");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                    if (c20903316kGLJJJJIZL != null && (iRoomLJIILJJIL = c20903316kGLJJJJIZL.LJIILJJIL()) != null) {
                        BaseMonitor.LJIILIIL(extra, "to_room_id", iRoomLJIILJJIL.getId());
                        if (iRoomLJIILJJIL.getOwner() != null) {
                            IBaseUser owner = iRoomLJIILJJIL.getOwner();
                            if (owner != null) {
                                secUid = owner.getSecUid();
                            } else {
                                secUid = null;
                            }
                            BaseMonitor.LJIILJJIL(extra, "set_to_user_id", secUid);
                        }
                    }
                    IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
                    if (iPKLinkBizDataServiceLJJJI != null && (c20924716niVv = iPKLinkBizDataServiceLJJJI.Vv()) != null && (iUserVersionInfo = c20924716niVv.LJFF) != null) {
                        BaseMonitor.LJIILIIL(extra, "opposite_webcast_version", iUserVersionInfo.getWebcastVersion());
                        BaseMonitor.LJIILJJIL(extra, "opposite_device_platform", iUserVersionInfo.getDevicePlatform());
                    }
                    C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
                    if (c20924616nhLJIILLIIL != null) {
                        c20924616nhLJIILLIIL.LIZLLL(extra);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
                @Override // X.InterfaceC20949716rk
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(java.lang.String r6, java.lang.String r7, java.lang.String r8, org.json.JSONObject r9, boolean r10) throws org.json.JSONException {
                    /*
                        r5 = this;
                        java.lang.String r0 = "rtcCallBackName"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.String r0 = "linkmicId"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        java.lang.String r0 = "statusMsg"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.String r0 = "extra"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        boolean r0 = android.text.TextUtils.isEmpty(r7)
                        r4 = 0
                        if (r0 != 0) goto Lb6
                        X.16di r0 = X.C20901916k2.LIZLLL()
                        if (r0 == 0) goto Lb3
                        X.16yR r0 = r0.LJLJLJ()
                        if (r0 == 0) goto Lb3
                        java.lang.String r0 = r0.LLJJJJ()
                    L2b:
                        boolean r0 = android.text.TextUtils.equals(r7, r0)
                        if (r0 != 0) goto Lb6
                        X.16kG r0 = X.C20901916k2.LJJJJIZL()
                        if (r0 == 0) goto Lb1
                        java.lang.String r0 = r0.LIZJ()
                    L3b:
                        boolean r0 = android.text.TextUtils.equals(r7, r0)
                        if (r0 != 0) goto Lb6
                        r1 = 1
                    L42:
                        java.lang.String r0 = "interact_has_guest"
                        r9.put(r0, r1)
                        X.16kG r0 = X.C20901916k2.LJJJJIZL()
                        if (r0 == 0) goto L71
                        com.bytedance.android.livesdkapi.depend.model.live.IRoom r3 = r0.LJIILJJIL()
                        if (r3 == 0) goto L71
                        java.lang.String r2 = "to_room_id"
                        long r0 = r3.getId()
                        com.bytedance.android.live.core.monitor.BaseMonitor.LJIILIIL(r9, r2, r0)
                        com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.getOwner()
                        if (r0 == 0) goto L71
                        com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.getOwner()
                        if (r0 == 0) goto L6c
                        java.lang.String r4 = r0.getSecUid()
                    L6c:
                        java.lang.String r0 = "set_to_user_id"
                        com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r9, r0, r4)
                    L71:
                        java.lang.String r0 = "first_remote_video_frame_render"
                        boolean r0 = android.text.TextUtils.equals(r6, r0)
                        if (r0 == 0) goto Lb8
                        X.16fw r0 = X.C20901916k2.LJJIIJ()
                        if (r0 == 0) goto Lb8
                        X.16qZ r1 = r0.f4302m
                        if (r1 == 0) goto Lb8
                        java.util.HashMap r0 = new java.util.HashMap
                        r0.<init>()
                        java.util.Map r3 = r1.LIZIZ(r7, r0)
                        java.util.Set r0 = r3.keySet()
                        java.util.Iterator r2 = r0.iterator()
                    L94:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto Lb8
                        java.lang.Object r1 = r2.next()
                        java.lang.String r0 = "next(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        java.lang.String r1 = (java.lang.String) r1
                        java.lang.Object r0 = r3.get(r1)
                        java.lang.String r0 = java.lang.String.valueOf(r0)
                        r9.put(r1, r0)
                        goto L94
                    Lb1:
                        r0 = r4
                        goto L3b
                    Lb3:
                        r0 = r4
                        goto L2b
                    Lb6:
                        r1 = 0
                        goto L42
                    Lb8:
                        X.16nh r0 = X.C20901916k2.LJIILLIIL()
                        if (r0 == 0) goto Lc1
                        r0.LIZLLL(r9)
                    Lc1:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20932716p0.LIZIZ(java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject, boolean):void");
                }
            });
        }
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
        if (interfaceC20920216mzLIZ != null) {
            final DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            interfaceC20920216mzLIZ.zO(1, new InterfaceC20960816tX(dataCenter) { // from class: X.16re
                {
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                }

                public final void LIZIZ(ConnectAutoRejectType connectAutoRejectType, ILinkerMessage iLinkerMessage) {
                    InterfaceC20952416sB interfaceC20952416sBLJLILLLLZI;
                    C20899316jc c20899316jcLJJJLL = C20901916k2.LJJJLL();
                    if (c20899316jcLJJJLL != null) {
                        C20899316jc.LJI(c20899316jcLJJJLL, "connect_auto_reject_invite", connectAutoRejectType.ordinal(), connectAutoRejectType.name(), (int) iLinkerMessage.getScene(), 0, null, null, null, ReportExperiment.MASK_REPORT);
                    }
                    InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
                    if (interfaceC20901816k1LJIIJ != null && (interfaceC20952416sBLJLILLLLZI = interfaceC20901816k1LJIIJ.LJLILLLLZI()) != null) {
                        interfaceC20952416sBLJLILLLLZI.LIZ(connectAutoRejectType, iLinkerMessage);
                    }
                }

                @Override // X.InterfaceC20960816tX
                public final int LIZ(ILinkerMessage _linkerMessage, AbstractC20956016sl abstractC20956016sl) {
                    int iLIZ;
                    boolean z;
                    boolean z2;
                    String strJv0;
                    String str;
                    InterfaceC20949216rf interfaceC20949216rfK;
                    MutableLiveData mutableLiveDataLA;
                    InterfaceC20915016m9 interfaceC20915016m9LJJJIL;
                    ILinkerInviteContent invite;
                    List<IAnchorLinkUserBridge> inviterUsers;
                    C317130COm c317130COmUQ0;
                    InterfaceC20946916rI interfaceC20946916rILJJIL;
                    Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
                    ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
                    if (((IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class)).isPlayingGame()) {
                        LIZIZ(ConnectAutoRejectType.IS_PLAYING_GAME, iLinkerMessage);
                        return 9;
                    }
                    C20982416x1 c20982416x1 = C20982416x1.LIZ;
                    c20982416x1.getClass();
                    if (((Boolean) C20982416x1.LJIIIIZZ.getValue(c20982416x1, C20982416x1.LIZIZ[6])).booleanValue() && (interfaceC20946916rILJJIL = C20901916k2.LJJIL()) != null && interfaceC20946916rILJJIL.LJII(iLinkerMessage)) {
                        InterfaceC20946916rI interfaceC20946916rILJJIL2 = C20901916k2.LJJIL();
                        if (interfaceC20946916rILJJIL2 != null) {
                            interfaceC20946916rILJJIL2.LIZJ(iLinkerMessage);
                            return -1;
                        }
                        return -1;
                    }
                    C20867916eY c20867916eYLJIJ = C20901916k2.LJIJ();
                    if (c20867916eYLJIJ != null) {
                        iLIZ = c20867916eYLJIJ.LIZ();
                    } else {
                        iLIZ = 0;
                    }
                    if (C270180Abd.LIZ(iLIZ, 8)) {
                        LIZIZ(ConnectAutoRejectType.MODE_IN_ROOM_AUDIO_INTERACT, iLinkerMessage);
                        return 6;
                    }
                    boolean zDynamicFromAudience = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dynamicFromAudience();
                    C210137174y c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
                    if (c210137174yNj != null && c210137174yNj.LJIILLIIL() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (C270180Abd.LIZ(iLIZ, 32) && ((!zDynamicFromAudience || z) && (((int) iLinkerMessage.getScene()) != 1 || ((c317130COmUQ0 = ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).UQ0()) != null && !c317130COmUQ0.LIZIZ())))) {
                        if (((int) iLinkerMessage.getScene()) == 7 && (invite = iLinkerMessage.getInvite()) != null && invite.getInviteSource() == 2 && (inviterUsers = invite.getInviterUsers()) != null && !inviterUsers.isEmpty() && abstractC20956016sl != null && abstractC20956016sl.LIZLLL == 4) {
                            ALogger.e("ttlive_anchor_link", "linking receive multi invite, no auto reject");
                        } else {
                            LIZIZ(ConnectAutoRejectType.MODE_VIDEO_TALK, iLinkerMessage);
                            return 6;
                        }
                    }
                    InterfaceC20915016m9 interfaceC20915016m9LJJJIL2 = C20901916k2.LJJJIL();
                    if (interfaceC20915016m9LJJJIL2 != null && interfaceC20915016m9LJJJIL2.oV0()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Object value = null;
                    if (z2 || ((interfaceC20915016m9LJJJIL = C20901916k2.LJJJIL()) != null && interfaceC20915016m9LJJJIL.uS0())) {
                        InterfaceC20915016m9 interfaceC20915016m9LJJJIL3 = C20901916k2.LJJJIL();
                        if (interfaceC20915016m9LJJJIL3 != null) {
                            strJv0 = interfaceC20915016m9LJJJIL3.Jv0();
                        } else {
                            strJv0 = null;
                        }
                        ILinkerInviteContent invite2 = iLinkerMessage.getInvite();
                        if (invite2 != null) {
                            str = invite2.get_fromUid();
                        } else {
                            str = null;
                        }
                        if (!Intrinsics.areEqual(strJv0, str)) {
                            LIZIZ(ConnectAutoRejectType.PRECISION_MATCHING, iLinkerMessage);
                            return 4;
                        }
                    }
                    InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
                    if (interfaceC20901816k1LJIIJ != null && (interfaceC20949216rfK = interfaceC20901816k1LJIIJ.K()) != null && (mutableLiveDataLA = interfaceC20949216rfK.LA()) != null) {
                        value = mutableLiveDataLA.getValue();
                    }
                    if (Intrinsics.areEqual(value, C20949516ri.LIZ)) {
                        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
                        anonymousClass1701.getClass();
                        if (((Boolean) AnonymousClass1701.LJI.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[4])).booleanValue()) {
                            return 4;
                        }
                    }
                    InterfaceC20946916rI interfaceC20946916rILJJIL3 = C20901916k2.LJJIL();
                    if (interfaceC20946916rILJJIL3 == null || !interfaceC20946916rILJJIL3.LJ()) {
                        return 0;
                    }
                    LIZIZ(ConnectAutoRejectType.REJECT_IN_MATCHING_INVITE, iLinkerMessage);
                    return 4;
                }
            });
            interfaceC20920216mzLIZ.li1().LJIIIZ(new InterfaceC20945616r5() { // from class: X.16p1
                @Override // X.InterfaceC20945616r5
                public final void LJ(C20987816xt params, IAnchorPermitData permitData, long j, JSONObject extra) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(permitData, "permitData");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                }

                @Override // X.InterfaceC20945616r5
                public final void LIZJ(JSONObject extra, LiveTracingMonitorKt.EventModule eventModule) throws JSONException {
                    C20924716ni c20924716niVv;
                    IUserVersionInfo iUserVersionInfo;
                    IRoom iRoomLJIILJJIL;
                    String secUid;
                    C20924616nh c20924616nhLJIILLIIL;
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    Intrinsics.checkNotNullParameter(eventModule, "eventModule");
                    if (eventModule == LiveTracingMonitorKt.EventModule.PK && (c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL()) != null) {
                        c20924616nhLJIILLIIL.LIZLLL(extra);
                    }
                    C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                    if (c20903316kGLJJJJIZL != null && (iRoomLJIILJJIL = c20903316kGLJJJJIZL.LJIILJJIL()) != null) {
                        extra.put("to_room_id", iRoomLJIILJJIL.getId());
                        if (iRoomLJIILJJIL.getOwner() != null) {
                            IBaseUser owner = iRoomLJIILJJIL.getOwner();
                            if (owner != null) {
                                secUid = owner.getSecUid();
                            } else {
                                secUid = null;
                            }
                            extra.put("set_to_user_id", secUid);
                        }
                    }
                    IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
                    if (iPKLinkBizDataServiceLJJJI != null && (c20924716niVv = iPKLinkBizDataServiceLJJJI.Vv()) != null && (iUserVersionInfo = c20924716niVv.LJFF) != null) {
                        BaseMonitor.LJIILIIL(extra, "opposite_webcast_version", iUserVersionInfo.getWebcastVersion());
                        BaseMonitor.LJIILJJIL(extra, "opposite_device_platform", iUserVersionInfo.getDevicePlatform());
                    }
                }

                @Override // X.InterfaceC20945616r5
                public final void LIZLLL(ILinkerMessageBridge _message, JSONObject extra) throws JSONException {
                    String str;
                    String str2;
                    String str3;
                    Intrinsics.checkNotNullParameter(_message, "_message");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    ILinkerMessage iLinkerMessage = (ILinkerMessage) _message.castTo(ILinkerMessage.class);
                    ILinkerInviteContent invite = iLinkerMessage.getInvite();
                    String str4 = ProfileManager.VERSION;
                    if (invite != null) {
                        ILinkerInviteContent invite2 = iLinkerMessage.getInvite();
                        if (invite2 == null || !invite2.getSupportMultiInvite()) {
                            str = "0";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        BaseMonitor.LJIILJJIL(extra, "support_multi_invite", str);
                        ILinkerInviteContent invite3 = iLinkerMessage.getInvite();
                        if (invite3 == null || ((int) invite3.getCurInviteNum()) != 1) {
                            str2 = "0";
                        } else {
                            str2 = ProfileManager.VERSION;
                        }
                        BaseMonitor.LJIILJJIL(extra, "is_first_invite", str2);
                        C20982316x0 c20982316x0LJI = C20901916k2.LJI();
                        if (c20982316x0LJI == null || !c20982316x0LJI.LJI) {
                            str3 = "0";
                        } else {
                            str3 = ProfileManager.VERSION;
                        }
                        BaseMonitor.LJIILJJIL(extra, "is_matching", str3);
                    }
                    ILinkerReplyContent reply = iLinkerMessage.getReply();
                    if (reply != null) {
                        if (((int) iLinkerMessage.getScene()) != 1 || reply.getSwitchToScene() != 7) {
                            str4 = "0";
                        }
                        BaseMonitor.LJIILJJIL(extra, "pk_to_anchor_by_multi_invite", str4);
                    }
                }

                @Override // X.InterfaceC20945616r5
                public final void LIZIZ(C20986916xk params, ILinkInviteResult _result, JSONObject extra) throws JSONException {
                    String str;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(_result, "_result");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    if (((ILinkInviteResult) _result.castTo(ILinkInviteResult.class)).getSupportMultiInvite()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    BaseMonitor.LJIILJJIL(extra, "support_multi_invite", str);
                }

                @Override // X.InterfaceC20945616r5
                public final void LIZ(C20987116xm params, ILinkReplyResult _replyResult, long j, JSONObject extra) throws JSONException {
                    String str;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(_replyResult, "_replyResult");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    ILinkReplyResult iLinkReplyResult = (ILinkReplyResult) _replyResult.castTo(ILinkReplyResult.class);
                    if (params.LIZ == 1) {
                        int switchToScene = iLinkReplyResult.getSwitchToScene();
                        String str2 = ProfileManager.VERSION;
                        if (switchToScene != 7) {
                            str = "0";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        BaseMonitor.LJIILJJIL(extra, "pk_to_anchor_by_multi_invite", str);
                        if (!iLinkReplyResult.getBizJoinChannel()) {
                            str2 = "0";
                        }
                        BaseMonitor.LJIILJJIL(extra, "remove_business_join_channel", str2);
                    }
                }
            });
        }
        InterfaceC20941316qO interfaceC20941316qO = th().i;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJIJ(new C20868316ec() { // from class: X.16g6
                @Override // X.C20868316ec, X.InterfaceC20939616q7
                public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) {
                    String strLIZ;
                    Intrinsics.checkNotNullParameter(list, "list");
                    if (C1419620mw9.LIZ(this.a.th().T2)) {
                        PkAnchorControlService pkAnchorControlService = this.a;
                        ArrayList arrayList = new ArrayList();
                        for (IAnchorLinkUser iAnchorLinkUser : list) {
                            IBaseUser user = iAnchorLinkUser.getUser();
                            if (user != null) {
                                strLIZ = C1639270seQ.LIZ(user);
                            } else {
                                strLIZ = null;
                            }
                            if (strLIZ == pkAnchorControlService.th().T2) {
                                arrayList.add(iAnchorLinkUser);
                            }
                        }
                        if (arrayList.size() > 0) {
                            return;
                        }
                    }
                    PkLinkBizDataContext pkLinkBizDataContextTh4 = this.a.th();
                    pkLinkBizDataContextTh4.getClass();
                    pkLinkBizDataContextTh4.T2 = "";
                }

                @Override // X.C20868316ec, X.InterfaceC20939616q7
                public final void LJIIIIZZ(int i, List<? extends IAnchorLinkUser> list) {
                    String strLIZ;
                    if (C1419620mw9.LIZ(this.a.th().T2) && list != null) {
                        PkAnchorControlService pkAnchorControlService = this.a;
                        ArrayList arrayList = new ArrayList();
                        for (IAnchorLinkUser iAnchorLinkUser : list) {
                            IBaseUser user = iAnchorLinkUser.getUser();
                            if (user != null) {
                                strLIZ = C1639270seQ.LIZ(user);
                            } else {
                                strLIZ = null;
                            }
                            if (strLIZ == pkAnchorControlService.th().T2) {
                                arrayList.add(iAnchorLinkUser);
                            }
                        }
                        if (arrayList.size() > 0) {
                            return;
                        }
                    }
                    PkLinkBizDataContext pkLinkBizDataContextTh4 = this.a.th();
                    pkLinkBizDataContextTh4.getClass();
                    pkLinkBizDataContextTh4.T2 = "";
                }
            });
        }
        Context context = getContext();
        DataCenter dataCenter2 = this.dataCenter;
        if (context != null && dataCenter2 != null) {
            this.k = new C20985716xY(context, this, dataCenter2);
        }
    }

    @Override // X.InterfaceC20983316xA
    public final void LLLIIL(C20984016xH dismissListener) {
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        C20985716xY c20985716xY = this.k;
        if (c20985716xY != null) {
            c20985716xY.LLLIIL(dismissListener);
        }
    }

    @Override // X.InterfaceC20983316xA
    public final void LLLLLLL(C20982616x3 startParams) {
        Intrinsics.checkNotNullParameter(startParams, "startParams");
        C20985716xY c20985716xY = this.k;
        if (c20985716xY != null) {
            c20985716xY.LLLLLLL(startParams);
        }
    }

    @Override // X.InterfaceC20983316xA
    public final void LLZIL(PkAutoMatchDataContext pkAutoMatchDataContext) {
        Intrinsics.checkNotNullParameter(pkAutoMatchDataContext, "pkAutoMatchDataContext");
        C20985716xY c20985716xY = this.k;
        if (c20985716xY != null) {
            c20985716xY.LLZIL(pkAutoMatchDataContext);
        }
    }

    public PkAnchorControlService(InterfaceC20862416df interfaceC20862416df, RevLinkInfraAnchorScope revLinkInfraAnchorScope) {
        this.a = interfaceC20862416df;
        this.b = revLinkInfraAnchorScope;
    }

    @Override // X.InterfaceC20983316xA
    public final void LLJILJILJ(IBattleMatchInviteBridge data, C20984216xJ dismissListener) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        C20985716xY c20985716xY = this.k;
        if (c20985716xY != null) {
            c20985716xY.LLJILJILJ(data, dismissListener);
        }
    }

    @Override // X.InterfaceC20983316xA
    public final void w(IBattleMatchInviteBridge data, C20984316xK dismissListener) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        C20985716xY c20985716xY = this.k;
        if (c20985716xY != null) {
            c20985716xY.w(data, dismissListener);
        }
    }

    @Override // X.InterfaceC210069172i
    public final void cz(long j, String str, String str2, int i, String signExtra, String battleConfigSetting, C172L callback) {
        C20867916eY c20867916eYLLJJJJ;
        Integer numValueOf;
        C20939916qA c20939916qAR1;
        int iLJII = i;
        Intrinsics.checkNotNullParameter(signExtra, "signExtra");
        Intrinsics.checkNotNullParameter(battleConfigSetting, "battleConfigSetting");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PkLinkBizDataContext pkLinkBizDataContextTh = th();
        pkLinkBizDataContextTh.getClass();
        pkLinkBizDataContextTh.f6127X = callback;
        if (pkLinkBizDataContextTh.r) {
            InterfaceC20901816k1 interfaceC20901816k1 = pkLinkBizDataContextTh.e;
            IClientAttachedInfo iClientAttachedInfoLIZIZ = null;
            if (interfaceC20901816k1 != null && (c20867916eYLLJJJJ = interfaceC20901816k1.LLJJJJ()) != null && (numValueOf = Integer.valueOf(c20867916eYLLJJJJ.LIZ())) != null && (numValueOf.intValue() == 0 || (numValueOf.intValue() == 2 && !pkLinkBizDataContextTh.dx()))) {
                C20903316kG c20903316kGLLLIIII = pkLinkBizDataContextTh.LLLIIII();
                if (c20903316kGLLLIIII != null && c20903316kGLLLIIII.LJIJ()) {
                    C21198317qk.LIZ(R.string.__res_0x7f11b104, 0);
                    InterfaceC20948216rV interfaceC20948216rV = pkLinkBizDataContextTh.f6127X;
                    if (interfaceC20948216rV != null) {
                        interfaceC20948216rV.LIZIZ();
                        return;
                    }
                    return;
                }
                IBattleConfigSetting iBattleConfigSetting = (IBattleConfigSetting) GsonProtectorUtils.fromJson(Json.getGson(), battleConfigSetting, TypesJVMKt.getJavaType(Reflection.typeOf(IBattleConfigSetting.class)));
                if (iLJII <= 0) {
                    iLJII = AnonymousClass1768.LJII();
                }
                InterfaceC20901816k1 interfaceC20901816k12 = pkLinkBizDataContextTh.e;
                if (interfaceC20901816k12 != null && (c20939916qAR1 = interfaceC20901816k12.R1()) != null) {
                    iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qAR1, C20932316ow.LIZJ, null, null, null, null, null, 124);
                }
                pkLinkBizDataContextTh.mK(null, j, str2, str, 0, 2, new C20940916qK(null, null, iLJII, null, 0, iBattleConfigSetting, null, 0, 0L, iClientAttachedInfoLIZIZ, null, null, 7099));
                return;
            }
        }
        C21198317qk.LIZ(R.string.__res_0x7f11b012, 0);
        InterfaceC20948216rV interfaceC20948216rV2 = pkLinkBizDataContextTh.f6127X;
        if (interfaceC20948216rV2 == null) {
            return;
        }
        interfaceC20948216rV2.LIZIZ();
    }
}
