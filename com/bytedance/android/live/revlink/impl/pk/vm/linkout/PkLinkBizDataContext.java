package com.bytedance.android.live.revlink.impl.pk.vm.linkout;

import X.AbstractC20930616of;
import X.AbstractC20947716rQ;
import X.AbstractC643800P6x;
import X.AnonymousClass1768;
import X.C0AHR;
import X.C1606450rnU;
import X.C1614380s0H;
import X.C1621630sBy;
import X.C173U;
import X.C17G4;
import X.C20863616dr;
import X.C20870416ex;
import X.C20875916fq;
import X.C20877616g7;
import X.C20880916ge;
import X.C20881816gn;
import X.C20887516hi;
import X.C20891516iM;
import X.C20892516iW;
import X.C20902216k5;
import X.C20902716kA;
import X.C20902916kC;
import X.C20903316kG;
import X.C20903816kL;
import X.C20904016kN;
import X.C20905416kb;
import X.C20914216m1;
import X.C20916416mN;
import X.C20924616nh;
import X.C20924716ni;
import X.C20925416np;
import X.C20931116ok;
import X.C20933016p3;
import X.C20934316pG;
import X.C20940316qE;
import X.C20940416qF;
import X.C20940816qJ;
import X.C20940916qK;
import X.C20941016qL;
import X.C20941516qQ;
import X.C20944816qx;
import X.C20945016qz;
import X.C20945816r7;
import X.C20946116rA;
import X.C20947616rP;
import X.C20948016rT;
import X.C20948516rY;
import X.C20948816rb;
import X.C20962016tj;
import X.C20982316x0;
import X.C20986916xk;
import X.C20987116xm;
import X.C20991216yR;
import X.C20997916zW;
import X.C21000516zw;
import X.C210148175j;
import X.C21041517Fq;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.C2517209mx;
import X.C267520ATr;
import X.C630860Oi1;
import X.C658270Pl8;
import X.C951570alE;
import X.InterfaceC1487320ohL;
import X.InterfaceC1616790s4A;
import X.InterfaceC1628390sMs;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC1702406ep;
import X.InterfaceC20862716di;
import X.InterfaceC20887716hk;
import X.InterfaceC20888916hw;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20901816k1;
import X.InterfaceC20905216kZ;
import X.InterfaceC20912116lg;
import X.InterfaceC20920216mz;
import X.InterfaceC20932116ou;
import X.InterfaceC20938116ps;
import X.InterfaceC20938316pu;
import X.InterfaceC20941316qO;
import X.InterfaceC20946016r9;
import X.InterfaceC20946216rB;
import X.InterfaceC20946916rI;
import X.InterfaceC20948216rV;
import X.InterfaceC20961816th;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.control.launchcontext.PkAnchorLaunchType;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAudioPunishInfo;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.IRoomLinkerContent;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.core.MapKt;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes39.dex */
public final class PkLinkBizDataContext extends C20940316qE implements IPKLinkBizDataService, Observer<KVData> {
    public static final /* synthetic */ KProperty<Object>[] H3;
    public int C1;
    public boolean C2;
    public C20945816r7 C3;
    public boolean G2;
    public final C20940416qF G3;
    public long H0;
    public IVoteSetting H1;
    public IBattleConfigSetting H2;
    public int L0;
    public boolean L1;
    public int P0;
    public final MutableLiveData<ILinkerMessage> P1;
    public IBattleShellConfig P2;
    public final C951570alE T1;
    public String T2;
    public final InterfaceC1641590siA V;
    public String V0;
    public final C951570alE V1;
    public Pair<Integer, Integer> V2;
    public final InterfaceC1628390sMs W;

    /* renamed from: X, reason: collision with root package name */
    public InterfaceC20948216rV f6127X;

    /* renamed from: Y, reason: collision with root package name */
    public int f6128Y;
    public String Z;
    public long b1;
    public boolean b2;
    public IBaseUser g1;
    public boolean g2;
    public List<Pair<Integer, Integer>> o3;
    public IRoom p1;
    public final ArrayList<IBattleRivalTag> p2;
    public IUserVersionInfo u1;
    public boolean u2;
    public String v1;
    public String v2;
    public String x1;
    public C20916416mN x2;
    public List<String> y1;
    public int y2;

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void ks() {
        this.u2 = true;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20941016qL Bo0() {
        return this.D;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final IVoteSetting Cb() {
        return this.H1;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean FF() {
        return this.f4327m;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final IBattleShellConfig Fe0() {
        return this.P2;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final IRoom K9() {
        return this.p1;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean VE0() {
        return this.C2;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final String VQ0() {
        return this.v2;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final int WH0() {
        return this.y2;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final int Z2() {
        return this.C1;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean g11() {
        return this.g2;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final IBattleConfigSetting getBattleConfigSetting() {
        return this.H2;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final long getLinkStartTime() {
        return this.H0;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20916416mN getVoteSetting() {
        return this.x2;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean it0() {
        return this.L1;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean jD() {
        return this.E;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean jb0() {
        return this.u2;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final ArrayList<IBattleRivalTag> ll() {
        return this.p2;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean m6() {
        return this.j;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20946116rA oX0() {
        return this.C;
    }

    @Override // X.C20940316qE, X.InterfaceC20894716is
    public final long q2() {
        return this.s;
    }

    public final C20902216k5 A2() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A2();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20944816qx A71() {
        return new C20944816qx(this.z, this.A, this.B);
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20881816gn Bf() {
        return new C20881816gn(this.f6128Y, this.L0, this.P0, this.V0, this.Z);
    }

    public final InterfaceC20938316pu LLILIL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLILIL();
        }
        return null;
    }

    public final C20903316kG LLLIIII() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIIII();
        }
        return null;
    }

    public final C20902716kA M1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.M1();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void a7() {
        this.y1 = null;
        this.C1 = 0;
        this.H1 = null;
    }

    public final C20982316x0 b0() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.b0();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final String getFlexActivityId() {
        String activityId;
        IBattleConfigSetting iBattleConfigSetting = this.H2;
        if (iBattleConfigSetting == null || (activityId = iBattleConfigSetting.getActivityId()) == null) {
            return "";
        }
        return activityId;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final ISpecifyGiftConfig getSpecifyGiftConfig() {
        IBattleConfigSetting iBattleConfigSetting = this.H2;
        if (iBattleConfigSetting != null) {
            return iBattleConfigSetting.getSpecifyGiftConfig();
        }
        return null;
    }

    public final InterfaceC20887716hk jl1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.O();
        }
        return null;
    }

    public final InterfaceC20932116ou kl1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LJLLLLLL();
        }
        return null;
    }

    public final C20902916kC n() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.n();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final AbstractC20947716rQ zf() {
        AbstractC20947716rQ value = this.F.getValue();
        if (value == null) {
            return C20947616rP.LIZIZ;
        }
        return value;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20924716ni Vv() {
        return new C20924716ni(this.b1, this.v, this.g1, this.p1, this.v1, this.u1);
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean dh1() {
        if (this.L0 == 13) {
            if (!this.G2) {
                return true;
            }
            return false;
        }
        return this.G2;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final String sf1() {
        if (this.Z.length() > 0) {
            return this.Z;
        }
        return C20904016kN.LIZ(this.f6128Y);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PkLinkBizDataContext.class, "dismissDialogEvent", "getDismissDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PkLinkBizDataContext.class, "loadPkWidgetEvent", "getLoadPkWidgetEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        H3 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void Fz() {
        String secUid;
        IBaseUser owner;
        InterfaceC20961816th interfaceC20961816thEj = Ej();
        long j = this.s;
        long j2 = this.b1;
        String str = this.v;
        IRoom iRoom = this.p1;
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            secUid = owner.getSecUid();
        } else {
            secUid = null;
        }
        interfaceC20961816thEj.LJFF(new C20962016tj(1, str, j, secUid, j2, 0, "cancel_in_random"), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0P6x, X.16r7] */
    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void GD0() {
        C17G4 c17g4;
        InterfaceC20946216rB interfaceC20946216rBNI;
        InterfaceC20946016r9 interfaceC20946016r9LJIILLIIL;
        if (C20997916zW.LIZ(C21000516zw.LIZ.LIZIZ()) && (c17g4 = this.o) != null && (interfaceC20946216rBNI = c17g4.NI()) != 0) {
            C630860Oi1 c630860Oi1LJII = interfaceC20946216rBNI.LJII();
            if (c630860Oi1LJII != null && (interfaceC20946016r9LJIILLIIL = c630860Oi1LJII.LJIILLIIL()) != null) {
                this.V2 = new Pair<>(Integer.valueOf(interfaceC20946016r9LJIILLIIL.LLLIIIL()), Integer.valueOf(interfaceC20946016r9LJIILLIIL.LLIILII()));
            }
            ?? r0 = new AbstractC643800P6x() { // from class: X.16r7
                @Override // X.AbstractC643800P6x
                public void LIZIZ(int i, int i2, List<Pair<Integer, Integer>> list) {
                    this.b.o3 = list;
                }
            };
            this.C3 = r0;
            interfaceC20946216rBNI.LJFF(r0);
        }
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void Nk() {
        Pair<Integer, Integer> pair;
        C17G4 c17g4;
        InterfaceC20946216rB interfaceC20946216rBNI;
        C630860Oi1 c630860Oi1LJII;
        InterfaceC20946016r9 interfaceC20946016r9LJIILLIIL;
        if (C20997916zW.LIZ(C21000516zw.LIZ.LIZIZ()) && (pair = this.V2) != null && (c17g4 = this.o) != null && (interfaceC20946216rBNI = c17g4.NI()) != null && (c630860Oi1LJII = interfaceC20946216rBNI.LJII()) != null && (interfaceC20946016r9LJIILLIIL = c630860Oi1LJII.LJIILLIIL()) != null) {
            interfaceC20946016r9LJIILLIIL.LLFZ(pair.getFirst().intValue());
            interfaceC20946016r9LJIILLIIL.LJLJJL(pair.getSecond().intValue());
            this.V2 = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void OK0() {
        IBaseUser owner;
        ILinkerMessage value;
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ;
        int i = 12;
        Boolean bool = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        String secUid = null;
        C20941516qQ c20941516qQ = new C20941516qQ(0, 0, 0, null, false, false, false, null, 0, null, null, null, 4095);
        MutableLiveData<ILinkerMessage> mutableLiveData = this.P1;
        if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null && (iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(value)) != null) {
            c20941516qQ.LJIIIIZZ = iBattleLinkerInviteMessageExtraLIZ.getSwitchPlayMode();
        }
        InterfaceC20961816th interfaceC20961816thEj = Ej();
        int iLIZ = C20891516iM.LIZ();
        int iOrdinal = BizType.PK.ordinal();
        long j = this.s;
        long j2 = this.b1;
        String str = this.v;
        IRoom iRoom = this.p1;
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            secUid = owner.getSecUid();
        }
        interfaceC20961816thEj.LIZJ(new C20987116xm(iLIZ, iOrdinal, j, j2, i, str, secUid, bool, objArr5 == true ? 1 : 0, c20941516qQ, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 15744), null);
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void sS(boolean z) {
        this.g2 = z;
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext$10, reason: invalid class name */
    public /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass10(Object obj) {
            super(1, obj, PkLinkBizDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            PkLinkBizDataContext pkLinkBizDataContext = (PkLinkBizDataContext) this.receiver;
            pkLinkBizDataContext.getClass();
            if (interfaceC1638720sdX != null && (interfaceC1638720sdX instanceof ILinkMicBattleFinishMessageBridge)) {
                ILinkMicBattleFinishMessage iLinkMicBattleFinishMessage = (ILinkMicBattleFinishMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleFinishMessage.class);
                int endReason = iLinkMicBattleFinishMessage.getEndReason();
                if (endReason != 1) {
                    if (endReason != 6) {
                        if (endReason != 8 && endReason != 11) {
                            return;
                        }
                    } else {
                        pkLinkBizDataContext.pl1(iLinkMicBattleFinishMessage);
                        return;
                    }
                }
                if (!pkLinkBizDataContext.r) {
                    return;
                }
                pkLinkBizDataContext.pl1(iLinkMicBattleFinishMessage);
            }
        }
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void gk1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.T2 = str;
    }

    public final void pl1(ILinkMicBattleFinishMessage iLinkMicBattleFinishMessage) {
        InterfaceC1628390sMs interfaceC1628390sMs;
        String string;
        InterfaceC1641590siA interfaceC1641590siA;
        String cutShortPrompt = iLinkMicBattleFinishMessage.getCutShortPrompt();
        if (cutShortPrompt != null && cutShortPrompt.length() != 0 && (interfaceC1628390sMs = this.W) != null) {
            IRoom room = getRoom();
            if (room == null || (string = Long.valueOf(room.getId()).toString()) == null) {
                string = "";
            }
            InterfaceC1638720sdX interfaceC1638720sdXPs = interfaceC1628390sMs.ps(string, iLinkMicBattleFinishMessage.getCutShortPrompt());
            if (interfaceC1638720sdXPs != null && (interfaceC1641590siA = this.V) != null) {
                interfaceC1641590siA.n6(interfaceC1638720sdXPs, true);
            }
        }
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20925416np QA0(ISwitchSceneData switchSceneData) {
        C2517209mx c2517209mx;
        long jLJIIIIZZ;
        C20905416kb c20905416kbH;
        InterfaceC20912116lg interfaceC20912116lgU1;
        List<String> listQ30;
        IAudioPunishInfo value;
        Long value2;
        InterfaceC20912116lg interfaceC20912116lgU12;
        InterfaceC20912116lg interfaceC20912116lgU13;
        MutableLiveData<Long> mutableLiveDataBJ;
        InterfaceC20912116lg interfaceC20912116lgU14;
        MutableLiveData<IAudioPunishInfo> mutableLiveDataOa1;
        Intrinsics.checkNotNullParameter(switchSceneData, "switchSceneData");
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        List<String> listQ302 = null;
        if (interfaceC20901816k1 != null && (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) != null && (listQ30 = interfaceC20912116lgU1.q30()) != null && listQ30.size() != 0) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.e;
            if (interfaceC20901816k12 != null && (interfaceC20912116lgU14 = interfaceC20901816k12.U1()) != null && (mutableLiveDataOa1 = interfaceC20912116lgU14.Oa1()) != null) {
                value = mutableLiveDataOa1.getValue();
            } else {
                value = null;
            }
            InterfaceC20901816k1 interfaceC20901816k13 = this.e;
            if (interfaceC20901816k13 != null && (interfaceC20912116lgU13 = interfaceC20901816k13.U1()) != null && (mutableLiveDataBJ = interfaceC20912116lgU13.BJ()) != null) {
                value2 = mutableLiveDataBJ.getValue();
            } else {
                value2 = null;
            }
            InterfaceC20901816k1 interfaceC20901816k14 = this.e;
            if (interfaceC20901816k14 != null && (interfaceC20912116lgU12 = interfaceC20901816k14.U1()) != null) {
                listQ302 = interfaceC20912116lgU12.q30();
            }
            c2517209mx = new C2517209mx(value, value2, listQ302);
        } else {
            c2517209mx = null;
        }
        long j = this.s;
        int i = this.f6128Y;
        String str = this.f4328t;
        String str2 = this.u;
        int i2 = this.L0;
        String strSf1 = sf1();
        String str3 = this.l;
        boolean z = this.G2;
        InterfaceC20901816k1 interfaceC20901816k15 = this.e;
        if (interfaceC20901816k15 != null && (c20905416kbH = interfaceC20901816k15.h()) != null) {
            jLJIIIIZZ = c20905416kbH.LJIIIIZZ();
        } else {
            jLJIIIIZZ = 0;
        }
        return new C20925416np(j, i, str, str2, i2, strSf1, str3, switchSceneData, z, jLJIIIIZZ, this.E, c2517209mx);
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final Map<String, String> h1(String str) {
        boolean z;
        Object obj;
        Object obj2;
        boolean z2;
        String str2;
        C20880916ge c20880916geLLLLZLL;
        C20880916ge c20880916geLLLLZLL2;
        C20905416kb c20905416kbH;
        InterfaceC20887716hk interfaceC20887716hkJl1 = jl1();
        if (interfaceC20887716hkJl1 != null) {
            if (!C20863616dr.LIZ(interfaceC20887716hkJl1.LIZJ(), 4)) {
                return new LinkedHashMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (this.T2.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            String str3 = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("if_follow_guide", obj);
            InterfaceC20901816k1 interfaceC20901816k1 = this.e;
            AbstractC20930616of abstractC20930616ofLIZ = null;
            if (interfaceC20901816k1 != null && (c20905416kbH = interfaceC20901816k1.h()) != null) {
                abstractC20930616ofLIZ = c20905416kbH.LIZ();
            }
            if (!Intrinsics.areEqual(abstractC20930616ofLIZ, C20931116ok.LIZIZ)) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("if_in_punish", obj2);
            linkedHashMap.put("from_user_id", String.valueOf(C20933016p3.LIZLLL()));
            InterfaceC20901816k1 interfaceC20901816k12 = this.e;
            if (interfaceC20901816k12 != null && (c20880916geLLLLZLL2 = interfaceC20901816k12.LLLLZLL()) != null && c20880916geLLLLZLL2.LIZIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                str2 = "anchor";
            } else {
                str2 = "user";
            }
            linkedHashMap.put("from_user_type", str2);
            linkedHashMap.put("to_user_type", "anchor");
            InterfaceC20901816k1 interfaceC20901816k13 = this.e;
            if (interfaceC20901816k13 == null || (c20880916geLLLLZLL = interfaceC20901816k13.LLLLZLL()) == null || !c20880916geLLLLZLL.LIZIZ() || !Intrinsics.areEqual(str, this.v)) {
                str3 = "0";
            }
            linkedHashMap.put("if_anchor_to_another_anchor", str3);
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void wU(C20914216m1 c20914216m1) {
        long jLIZJ;
        String str;
        C20903816kL c20903816kLN;
        il1("switchFromLink", false);
        this.F.setValue(C20948016rT.LIZIZ);
        this.u2 = true;
        String str2 = null;
        if (c20914216m1 != null) {
            str2 = c20914216m1.LJIILJJIL;
        }
        this.v2 = str2;
        if (c20914216m1 != null) {
            this.f4327m = c20914216m1.LIZJ;
            this.x2 = c20914216m1.LIZLLL;
            this.C2 = c20914216m1.LJIIL;
            this.y2 = c20914216m1.LJ;
            this.H0 = c20914216m1.LJIIIZ;
            this.G2 = c20914216m1.LJIIJ;
            this.E = c20914216m1.LJIIJJI;
            ISwitchSceneData iSwitchSceneData = c20914216m1.LIZ;
            if (iSwitchSceneData != null) {
                this.w = iSwitchSceneData.getMultiLiveCoreInfo();
                this.x = iSwitchSceneData.getMultiRtcInfo();
            }
        }
        String str3 = "";
        if (c20914216m1 != null) {
            IAnchorLinkUser iAnchorLinkUser = c20914216m1.LIZIZ;
            if (iAnchorLinkUser != null) {
                IBaseUser user = iAnchorLinkUser.getUser();
                Intrinsics.checkNotNull(user);
                this.v = user.getIdString();
                this.g1 = iAnchorLinkUser.getUser();
                String interactId = iAnchorLinkUser.getInteractId();
                if (interactId == null) {
                    interactId = "";
                }
                this.u = interactId;
            }
            IBattleShellConfig iBattleShellConfig = c20914216m1.LJIIIIZZ;
            if (iBattleShellConfig != null) {
                this.P2 = iBattleShellConfig;
            }
            IBattleConfigSetting iBattleConfigSetting = c20914216m1.LJIILIIL;
            if (iBattleConfigSetting != null) {
                this.H2 = iBattleConfigSetting;
            }
            String str4 = c20914216m1.LJI;
            if (str4 != null) {
                this.Z = str4;
            }
            this.L0 = c20914216m1.LJII;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            jLIZJ = c20903816kLN.LIZJ();
        } else {
            jLIZJ = 0;
        }
        this.s = jLIZJ;
        this.P0 = AnonymousClass1768.LJII();
        this.V0 = AnonymousClass1768.LJIIJ();
        if (c20914216m1 != null && (str = c20914216m1.LJFF) != null) {
            str3 = str;
        }
        this.f4328t = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a A[RETURN] */
    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String A30(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            java.util.List<java.lang.String> r5 = r7.y1
            java.lang.String r6 = ""
            if (r5 != 0) goto L7
            return r6
        L7:
            java.lang.Class<X.17PT> r0 = X.C17PT.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.17PT r0 = (X.C17PT) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getCurrentUser()
            if (r0 == 0) goto L1b
            java.lang.String r4 = r0.getIdString()
            if (r4 != 0) goto L1c
        L1b:
            r4 = r6
        L1c:
            if (r8 == 0) goto L44
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)
            if (r0 == 0) goto L44
            r0 = 1
        L25:
            java.lang.String r3 = "both_limit"
            java.lang.String r2 = "inviter_limit"
            java.lang.String r1 = "invitee_limit"
            if (r0 == 0) goto L46
            boolean r0 = r5.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L6b
            boolean r0 = r5.contains(r4)
            if (r0 == 0) goto L64
            if (r9 == 0) goto L64
            boolean r0 = r5.contains(r9)
            if (r0 == 0) goto L64
            return r3
        L44:
            r0 = 0
            goto L25
        L46:
            boolean r0 = r5.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L6b
            boolean r0 = r5.contains(r4)
            if (r0 == 0) goto L5d
            if (r8 == 0) goto L5d
            boolean r0 = r5.contains(r8)
            if (r0 == 0) goto L5d
            return r3
        L5d:
            boolean r0 = r5.contains(r4)
            if (r0 == 0) goto L6a
        L63:
            return r2
        L64:
            boolean r0 = r5.contains(r4)
            if (r0 == 0) goto L63
        L6a:
            return r1
        L6b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext.A30(java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // X.C20940316qE
    public final void il1(String reqSrc, boolean z) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        super.il1(reqSrc, z);
        this.P2 = null;
        this.H2 = null;
        this.f6128Y = 0;
        this.L0 = 0;
        this.P0 = 0;
        this.V0 = "";
        this.x1 = "";
        this.b1 = 0L;
        this.v = null;
        this.g1 = null;
        this.p1 = null;
        this.u1 = null;
        this.x2 = null;
        this.C2 = false;
        this.Z = "";
        this.u2 = false;
        this.v2 = null;
        C20982316x0 c20982316x0B0 = b0();
        if (c20982316x0B0 != null) {
            c20982316x0B0.LJII = "";
        }
        this.B = false;
        this.A = false;
        this.z = null;
        ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).resetLinkData();
        this.p2.clear();
        this.g2 = false;
        this.L1 = false;
        this.b2 = false;
        this.F.setValue(C20947616rP.LIZIZ);
        this.G2 = true;
        a7();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PKLinkBizDataContext.reset by ");
        sb.append(reqSrc);
        C21223317um.LJ("ttlive_pk", StringBuilderCache.release(sb), null);
    }

    public static Unit ll1(PkLinkBizDataContext pkLinkBizDataContext, C20948516rY c20948516rY) {
        boolean z;
        C20902216k5 c20902216k5A2;
        C20902216k5 c20902216k5A22;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20896516jA interfaceC20896516jA;
        NextLiveData<Integer> nextLiveDataES;
        InterfaceC20946916rI interfaceC20946916rIZ0;
        NextLiveData<C210148175j> nextLiveDataLJI;
        Intrinsics.checkNotNull(c20948516rY);
        pkLinkBizDataContext.getClass();
        if (c20948516rY.LIZIZ == pkLinkBizDataContext.s && (((interfaceC20901816k1 = pkLinkBizDataContext.e) == null || (interfaceC20946916rIZ0 = interfaceC20901816k1.Z0()) == null || (nextLiveDataLJI = interfaceC20946916rIZ0.LJI()) == null || nextLiveDataLJI.getValue() == null) && (interfaceC20896516jA = pkLinkBizDataContext.b) != null && (nextLiveDataES = interfaceC20896516jA.ES()) != null)) {
            nextLiveDataES.setValue(0);
        }
        InterfaceC20932116ou interfaceC20932116ouKl1 = pkLinkBizDataContext.kl1();
        if (interfaceC20932116ouKl1 != null) {
            interfaceC20932116ouKl1.LLL("receive_link_message_9");
        }
        if (c20948516rY.LIZIZ == pkLinkBizDataContext.s) {
            InterfaceC20901816k1 interfaceC20901816k12 = pkLinkBizDataContext.e;
            if (interfaceC20901816k12 != null && interfaceC20901816k12.LLLLZI() != null) {
                C173U.LJFF();
            }
            C20902716kA c20902716kAM1 = pkLinkBizDataContext.M1();
            if (c20902716kAM1 != null) {
                c20902716kAM1.LIZ("pkCanceled");
            }
            C20902916kC c20902916kCN = pkLinkBizDataContext.n();
            if (c20902916kCN != null && c20902916kCN.LJI()) {
                z = true;
            } else {
                z = false;
            }
            if (z && (c20902216k5A22 = pkLinkBizDataContext.A2()) != null && c20902216k5A22.LIZJ()) {
                C21223317um.LIZJ(4, "ttlive_anchor_link", "intercept pkCanceled dataHolder reset", null);
            }
            C20902916kC c20902916kCN2 = pkLinkBizDataContext.n();
            if (c20902916kCN2 != null && c20902916kCN2.LJI() && (c20902216k5A2 = pkLinkBizDataContext.A2()) != null && c20902216k5A2.LJFF()) {
                C21223317um.LIZJ(4, "ttlive_anchor_link", "intercept pkCanceled reset pk", null);
            } else {
                pkLinkBizDataContext.il1("onCancelInviteSuccess", false);
                C20902216k5 c20902216k5A23 = pkLinkBizDataContext.A2();
                if (c20902216k5A23 != null && c20902216k5A23.LIZJ()) {
                    C21223317um.LIZJ(4, "ttlive_anchor_link", "use merged link user center, intercept pkCanceled clear user list", null);
                } else {
                    InterfaceC20941316qO interfaceC20941316qO = pkLinkBizDataContext.i;
                    if (interfaceC20941316qO != null) {
                        interfaceC20941316qO.clear(false);
                    }
                }
                pkLinkBizDataContext.F.setValue(C20947616rP.LIZIZ);
            }
        } else {
            pkLinkBizDataContext.F.setValue(C20947616rP.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static Unit ml1(PkLinkBizDataContext pkLinkBizDataContext, C20945016qz c20945016qz) throws JSONException {
        Map<Long, ? extends IRoomLinkerContent> map;
        RevLinkMultiChannelDataContext revLinkMultiChannelDataContextK2;
        MutableLiveData mutableLiveData;
        IMultiChannelInfoBridge iMultiChannelInfoBridge;
        Map<Long, String> channelMap;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        String string;
        InterfaceC20901816k1 interfaceC20901816k12;
        InterfaceC20862716di interfaceC20862716diLJJZZIII2;
        C20991216yR c20991216yRLJLJLJ2;
        String rtcInfo;
        InterfaceC20862716di interfaceC20862716diLJJZZIII3;
        C20991216yR c20991216yRLJLJLJ3;
        long channelId;
        Map<Long, String> mapKmpMapOf;
        Map<Long, String> mapKmpMapOf2;
        Map<Long, String> mapKmpMapOf3;
        Map<Long, String> mapKmpMapOf4;
        InterfaceC20932116ou interfaceC20932116ouKl1;
        InterfaceC20932116ou interfaceC20932116ouKl12;
        IMultiLiveCoreInfo iMultiLiveCoreInfoLJII;
        IMultiAnchorLinkmicLiveCoreInfoBridge multiAnchorLiveCoreInfo;
        IMultiRtcInfoBridge iMultiRtcInfoBridgeLJIIIIZZ;
        IMultiAnchorLinkMicRtcInfoBridge multiAnchorLinkMicRtcInfo;
        IMultiLiveCoreInfo iMultiLiveCoreInfoLJII2;
        IMultiAnchorLinkmicLiveCoreInfoBridge multiAnchorLiveCoreInfo2;
        IMultiRtcInfoBridge iMultiRtcInfoBridgeLJIIIIZZ2;
        IMultiAnchorLinkMicRtcInfoBridge multiAnchorLinkMicRtcInfo2;
        C20924616nh c20924616nhA;
        InterfaceC20862716di interfaceC20862716diLJJZZIII4;
        C20991216yR c20991216yRLJLJLJ4;
        boolean z;
        C20902216k5 c20902216k5A2;
        C20902216k5 c20902216k5A22;
        Intrinsics.checkNotNull(c20945016qz);
        pkLinkBizDataContext.getClass();
        ILinkReplyResult iLinkReplyResult = c20945016qz.LIZIZ;
        int i = c20945016qz.LIZJ;
        if (i != 1) {
            if (i != 4) {
                C20902716kA c20902716kAM1 = pkLinkBizDataContext.M1();
                if (c20902716kAM1 != null) {
                    c20902716kAM1.LIZ("pkRejected");
                }
                C20902916kC c20902916kCN = pkLinkBizDataContext.n();
                if (c20902916kCN != null && c20902916kCN.LJI()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && (c20902216k5A22 = pkLinkBizDataContext.A2()) != null && c20902216k5A22.LJFF()) {
                    C21223317um.LIZJ(4, "ttlive_anchor_link", "intercept pk reply rejected reset pk", null);
                } else {
                    C20902916kC c20902916kCN2 = pkLinkBizDataContext.n();
                    if (c20902916kCN2 != null && c20902916kCN2.LJI() && (c20902216k5A2 = pkLinkBizDataContext.A2()) != null && c20902216k5A2.LJ()) {
                        C21223317um.LIZJ(4, "ttlive_anchor_link", "intercept pk reply rejected reset dataHolder", null);
                    }
                    C20902216k5 c20902216k5A23 = pkLinkBizDataContext.A2();
                    if (c20902216k5A23 != null && c20902216k5A23.LIZJ()) {
                        C21223317um.LIZJ(4, "ttlive_anchor_link", "use merged link user center, intercept pkRejected clear user list", null);
                    } else {
                        InterfaceC20941316qO interfaceC20941316qO = pkLinkBizDataContext.i;
                        if (interfaceC20941316qO != null) {
                            interfaceC20941316qO.clear(false);
                        }
                    }
                    pkLinkBizDataContext.il1("onReplySuccess", false);
                }
                if (i != 1) {
                    if (i != 4) {
                        pkLinkBizDataContext.F.setValue(C20947616rP.LIZIZ);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        pkLinkBizDataContext.G2 = false;
        InterfaceC20901816k1 interfaceC20901816k13 = pkLinkBizDataContext.e;
        if (interfaceC20901816k13 != null && (c20924616nhA = interfaceC20901816k13.A()) != null) {
            c20924616nhA.LJIILIIL("replySuccess", pkLinkBizDataContext.j, pkLinkBizDataContext.A, pkLinkBizDataContext.B, pkLinkBizDataContext.y);
        }
        pkLinkBizDataContext.u1 = iLinkReplyResult.getInviterVersionInfo();
        Map<Long, IRoomLinkerContent> mapLIZ = C267520ATr.LIZ(iLinkReplyResult);
        if (mapLIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ.size()));
            Iterator<T> it = mapLIZ.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(Long.valueOf(((Number) entry.getKey()).longValue()), entry.getValue());
            }
            map = MapsKt__MapsKt.toMap(linkedHashMap);
        } else {
            map = null;
        }
        pkLinkBizDataContext.z = map;
        if (pkLinkBizDataContext.A || pkLinkBizDataContext.j) {
            String str = "";
            if (pkLinkBizDataContext.j) {
                InterfaceC20901816k1 interfaceC20901816k14 = pkLinkBizDataContext.e;
                if (interfaceC20901816k14 != null && (interfaceC20862716diLJJZZIII3 = interfaceC20901816k14.LJJZZIII()) != null && (c20991216yRLJLJLJ3 = interfaceC20862716diLJJZZIII3.LJLJLJ()) != null) {
                    c20991216yRLJLJLJ3.LLIIZ(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getData(), "replySuccess");
                }
                if (C20940816qJ.LIZ.LIZ() && (interfaceC20901816k12 = pkLinkBizDataContext.e) != null && (interfaceC20862716diLJJZZIII2 = interfaceC20901816k12.LJJZZIII()) != null && (c20991216yRLJLJLJ2 = interfaceC20862716diLJJZZIII2.LJLJLJ()) != null) {
                    InterfaceC20938316pu interfaceC20938316puLLILIL = pkLinkBizDataContext.LLILIL();
                    if (interfaceC20938316puLLILIL == null || (rtcInfo = interfaceC20938316puLLILIL.getRtcInfo()) == null) {
                        rtcInfo = "";
                    }
                    c20991216yRLJLJLJ2.LJJIJ(rtcInfo);
                }
            }
            InterfaceC20901816k1 interfaceC20901816k15 = pkLinkBizDataContext.e;
            if (interfaceC20901816k15 != null && (revLinkMultiChannelDataContextK2 = interfaceC20901816k15.k2()) != null && (mutableLiveData = revLinkMultiChannelDataContextK2.e) != null && (iMultiChannelInfoBridge = (IMultiChannelInfoBridge) mutableLiveData.getValue()) != null && iMultiChannelInfoBridge.getUseMultiChannel() && (channelMap = iMultiChannelInfoBridge.getChannelMap()) != null && (interfaceC20901816k1 = pkLinkBizDataContext.e) != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k1.LJJZZIII()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) != null) {
                InterfaceC20938316pu interfaceC20938316puLLILIL2 = pkLinkBizDataContext.LLILIL();
                if (interfaceC20938316puLLILIL2 != null && (string = Long.valueOf(interfaceC20938316puLLILIL2.getChannelId()).toString()) != null) {
                    str = string;
                }
                c20991216yRLJLJLJ.LLILLIZIL(channelMap, "pkReplySuccess", str);
            }
            InterfaceC20888916hw interfaceC20888916hw = pkLinkBizDataContext.c;
            if (interfaceC20888916hw != null) {
                interfaceC20888916hw.S90();
            }
        }
        long channelId2 = 0;
        if (pkLinkBizDataContext.s != 0) {
            InterfaceC20938316pu interfaceC20938316puLLILIL3 = pkLinkBizDataContext.LLILIL();
            if (interfaceC20938316puLLILIL3 != null) {
                channelId = interfaceC20938316puLLILIL3.getChannelId();
            } else {
                channelId = 0;
            }
            C20892516iW c20892516iW = new C20892516iW(channelId, pkLinkBizDataContext.v, PkAnchorLaunchType.REPLY_SUCCESS, null, C20948816rb.LJ(IBattleAttachedInfo.Companion, c20945016qz.LIZLLL.LJIIJJI), iLinkReplyResult.getLayoutInfo(), iLinkReplyResult.getEventTrackingInfo(), 8);
            InterfaceC1616790s4A interfaceC1616790s4A = (InterfaceC1616790s4A) pkLinkBizDataContext.V1.LIZ(pkLinkBizDataContext, H3[1]);
            String str2 = pkLinkBizDataContext.f4328t;
            InterfaceC20938316pu interfaceC20938316puLLILIL4 = pkLinkBizDataContext.LLILIL();
            if (interfaceC20938316puLLILIL4 != null) {
                channelId2 = interfaceC20938316puLLILIL4.getChannelId();
            }
            int iLJJI = C1621630sBy.LJJI();
            int iLJIL = C1621630sBy.LJIL();
            C20903316kG c20903316kGLLLIIII = pkLinkBizDataContext.LLLIIII();
            if (c20903316kGLLLIIII == null || (iMultiRtcInfoBridgeLJIIIIZZ2 = c20903316kGLLLIIII.LJIIIIZZ()) == null || (multiAnchorLinkMicRtcInfo2 = iMultiRtcInfoBridgeLJIIIIZZ2.getMultiAnchorLinkMicRtcInfo()) == null || (mapKmpMapOf = multiAnchorLinkMicRtcInfo2.getPushStreamModeRTCMap()) == null) {
                mapKmpMapOf = MapKt.kmpMapOf(new Pair[0]);
            }
            C20903316kG c20903316kGLLLIIII2 = pkLinkBizDataContext.LLLIIII();
            if (c20903316kGLLLIIII2 == null || (iMultiLiveCoreInfoLJII2 = c20903316kGLLLIIII2.LJII()) == null || (multiAnchorLiveCoreInfo2 = iMultiLiveCoreInfoLJII2.getMultiAnchorLiveCoreInfo()) == null || (mapKmpMapOf2 = multiAnchorLiveCoreInfo2.getPushStreamModeLiveCoreMap()) == null) {
                mapKmpMapOf2 = MapKt.kmpMapOf(new Pair[0]);
            }
            C20903316kG c20903316kGLLLIIII3 = pkLinkBizDataContext.LLLIIII();
            if (c20903316kGLLLIIII3 == null || (iMultiRtcInfoBridgeLJIIIIZZ = c20903316kGLLLIIII3.LJIIIIZZ()) == null || (multiAnchorLinkMicRtcInfo = iMultiRtcInfoBridgeLJIIIIZZ.getMultiAnchorLinkMicRtcInfo()) == null || (mapKmpMapOf3 = multiAnchorLinkMicRtcInfo.getRtcInfoMap()) == null) {
                mapKmpMapOf3 = MapKt.kmpMapOf(new Pair[0]);
            }
            C20903316kG c20903316kGLLLIIII4 = pkLinkBizDataContext.LLLIIII();
            if (c20903316kGLLLIIII4 == null || (iMultiLiveCoreInfoLJII = c20903316kGLLLIIII4.LJII()) == null || (multiAnchorLiveCoreInfo = iMultiLiveCoreInfoLJII.getMultiAnchorLiveCoreInfo()) == null || (mapKmpMapOf4 = multiAnchorLiveCoreInfo.getLiveCoreExtInfoMap()) == null) {
                mapKmpMapOf4 = MapKt.kmpMapOf(new Pair[0]);
            }
            interfaceC1616790s4A.LIZ(new Pair(c20892516iW, new C20870416ex(1, str2, channelId2, iLJJI, iLJIL, false, mapKmpMapOf, mapKmpMapOf2, mapKmpMapOf3, mapKmpMapOf4, null, c20892516iW, true, !pkLinkBizDataContext.y, false, true)));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post loadPkWidget done and service: ");
            sb.append(pkLinkBizDataContext.kl1());
            sb.append(", mHasReceiveReplySei: ");
            sb.append(pkLinkBizDataContext.b2);
            sb.append(", isBizOptLink: ");
            sb.append(pkLinkBizDataContext.y);
            C21223317um.LIZJ(4, "xuzr_pk_join", StringBuilderCache.release(sb), null);
            if (pkLinkBizDataContext.b2 && (interfaceC20932116ouKl12 = pkLinkBizDataContext.kl1()) != null) {
                interfaceC20932116ouKl12.HS0();
            }
            if (!pkLinkBizDataContext.y && (interfaceC20932116ouKl1 = pkLinkBizDataContext.kl1()) != null) {
                interfaceC20932116ouKl1.LJJLIIIJILLIZJL();
            }
        }
        pkLinkBizDataContext.F.setValue(C20948016rT.LIZIZ);
        InterfaceC20901816k1 interfaceC20901816k16 = pkLinkBizDataContext.e;
        if (interfaceC20901816k16 != null && (interfaceC20862716diLJJZZIII4 = interfaceC20901816k16.LJJZZIII()) != null && (c20991216yRLJLJLJ4 = interfaceC20862716diLJJZZIII4.LJLJLJ()) != null) {
            c20991216yRLJLJLJ4.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x0278  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit nl1(com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext r26, X.C20945416r3 r27) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext.nl1(com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext, X.16r3):kotlin.Unit");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x043d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit ol1(com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext r40, X.C20881716gm r41) {
        /*
            Method dump skipped, instructions count: 1093
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext.ol1(com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext, X.16gm):kotlin.Unit");
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void mK(IRoom iRoom, long j, String str, String str2, int i, int i2, C20940916qK c20940916qK) {
        v61(iRoom, j, str, str2, i, i2, c20940916qK, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.16qF, X.16sy] */
    public PkLinkBizDataContext(InterfaceC20896516jA interfaceC20896516jA, InterfaceC20888916hw interfaceC20888916hw, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20897816jN interfaceC20897816jN, InterfaceC1641590siA interfaceC1641590siA, InterfaceC1628390sMs interfaceC1628390sMs) {
        Disposable disposableSubscribe;
        C20875916fq c20875916fqJ2;
        InterfaceC1702406ep<AnchorLinkUserCenterV2> interfaceC1702406epAl1;
        NextLiveData<C21041517Fq> nextLiveDataCm0;
        Observable observableLIZ;
        Disposable disposableSubscribe2;
        super(interfaceC20896516jA, interfaceC20888916hw, interfaceC1487320ohL, interfaceC20901816k1, interfaceC20897816jN);
        this.V = interfaceC1641590siA;
        this.W = interfaceC1628390sMs;
        this.Z = "";
        this.V0 = "";
        this.x1 = "";
        this.P1 = new MutableLiveData<>();
        this.T1 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.V1 = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(238));
        this.p2 = new ArrayList<>();
        this.y2 = ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_Unknown.ordinal();
        this.G2 = true;
        this.T2 = "";
        new MutableLiveData();
        ?? r4 = new C20934316pG() { // from class: X.16qF
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void LLILZLL(C20986916xk params) {
                IBaseUser owner;
                String idString;
                IBaseUser owner2;
                IBaseUser owner3;
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC20887716hk interfaceC20887716hkJl1 = this.a.jl1();
                if (interfaceC20887716hkJl1 != null && C20863616dr.LIZ(interfaceC20887716hkJl1.LIZJ(), 4)) {
                    return;
                }
                if (this.a.x1.length() > 0) {
                    Intrinsics.areEqual(this.a.x1, "common_pk");
                }
                PkLinkBizDataContext pkLinkBizDataContext = this.a;
                pkLinkBizDataContext.f6128Y = params.LJ;
                pkLinkBizDataContext.L0 = params.LIZLLL;
                IRoom iRoom = params.LJII;
                pkLinkBizDataContext.p1 = iRoom;
                String idString2 = null;
                if (iRoom != null) {
                    owner = iRoom.getOwner();
                } else {
                    owner = null;
                }
                pkLinkBizDataContext.g1 = owner;
                PkLinkBizDataContext pkLinkBizDataContext2 = this.a;
                IRoom iRoom2 = params.LJII;
                if (iRoom2 != null && (owner3 = iRoom2.getOwner()) != null) {
                    idString = owner3.getIdString();
                } else {
                    idString = null;
                }
                pkLinkBizDataContext2.v = idString;
                PkLinkBizDataContext pkLinkBizDataContext3 = this.a;
                IRoom iRoom3 = params.LJII;
                if (iRoom3 != null && (owner2 = iRoom3.getOwner()) != null) {
                    idString2 = owner2.getIdString();
                }
                pkLinkBizDataContext3.v1 = idString2;
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void LLIL(C20986916xk params) {
                InterfaceC20887716hk interfaceC20887716hkJl1;
                InterfaceC20887716hk interfaceC20887716hkJl12;
                String idString;
                String idString2;
                IBaseUser owner;
                IBaseUser owner2;
                C20939316q4 c20939316q4X1;
                String idString3;
                IBaseUser owner3;
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC20941316qO interfaceC20941316qO = this.a.i;
                if (interfaceC20941316qO != null) {
                    interfaceC20941316qO.LJIIJJI(params.LJI);
                }
                C20941016qL c20941016qL = this.a.D;
                if (c20941016qL != null) {
                    IRoom iRoom = params.LJII;
                    if (iRoom != null && (owner3 = iRoom.getOwner()) != null) {
                        idString3 = owner3.getIdString();
                    } else {
                        idString3 = null;
                    }
                    c20941016qL.LIZJ(idString3);
                }
                InterfaceC20901816k1 interfaceC20901816k12 = this.a.e;
                if (interfaceC20901816k12 != null && (c20939316q4X1 = interfaceC20901816k12.x1()) != null) {
                    c20939316q4X1.LJJIIJ(params.LIZ, params.LJIILIIL, params.LIZJ);
                }
                int i = params.LJIILIIL;
                if (i != 1 && i != 2) {
                    C20903816kL c20903816kL = this.a.q;
                    long jLIZJ = 0;
                    if ((c20903816kL != null && c20903816kL.LIZJ() == 0) || (interfaceC20887716hkJl1 = this.a.jl1()) == null || interfaceC20887716hkJl1.LJLJJLL(64) || (interfaceC20887716hkJl12 = this.a.jl1()) == null || interfaceC20887716hkJl12.LJLJJLL(4)) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pk onInviteTimeOut, cancelInvite ");
                    sb.append(params.LIZJ);
                    sb.append(' ');
                    IRoom iRoom2 = params.LJII;
                    if (iRoom2 != null && (owner2 = iRoom2.getOwner()) != null) {
                        idString = owner2.getIdString();
                    } else {
                        idString = null;
                    }
                    sb.append(idString);
                    C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
                    InterfaceC20961816th interfaceC20961816thEj = this.a.Ej();
                    int i2 = params.LIZ;
                    C20903816kL c20903816kL2 = this.a.q;
                    if (c20903816kL2 != null) {
                        jLIZJ = c20903816kL2.LIZJ();
                    }
                    long j = params.LIZJ;
                    IRoom iRoom3 = params.LJII;
                    if (iRoom3 != null && (owner = iRoom3.getOwner()) != null) {
                        idString2 = owner.getIdString();
                    } else {
                        idString2 = null;
                    }
                    interfaceC20961816thEj.LJFF(new C20962016tj(i2, idString2, jLIZJ, params.LJI, j, 0, "invite_apply_timeout"), null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
                String string;
                Integer numValueOf;
                C20902216k5 c20902216k5A2;
                InterfaceC20920216mz interfaceC20920216mzLJZ;
                MutableLiveData mutableLiveDataCg;
                AbstractC20956016sl abstractC20956016sl;
                IRoom iRoomLJIILJJIL;
                InterfaceC20981816wv interfaceC20981816wvLLZ;
                Observable observableLJ;
                C20939316q4 c20939316q4X1;
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.LIZ()) {
                    InterfaceC20901816k1 interfaceC20901816k12 = this.a.e;
                    if (interfaceC20901816k12 != null && (c20939316q4X1 = interfaceC20901816k12.x1()) != null) {
                        c20939316q4X1.LJIJJLI(params.LIZ, params, th, System.currentTimeMillis() - j);
                        return;
                    }
                    return;
                }
                PkLinkBizDataContext pkLinkBizDataContext = this.a;
                InterfaceC20948216rV interfaceC20948216rV = pkLinkBizDataContext.f6127X;
                if (interfaceC20948216rV != null) {
                    interfaceC20948216rV.LIZIZ();
                    pkLinkBizDataContext.f6127X = null;
                }
                if (th instanceof ApiServerException) {
                    int errorCode = ((ApiException) th).getErrorCode();
                    if (errorCode != 31012) {
                        switch (errorCode) {
                            case 4004129:
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("connection_type", "pk");
                                linkedHashMap.put("control_user", "inviter");
                                C1148580fsz c1148580fsz = new C1148580fsz();
                                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                                C20936016pX c20936016pX = new C20936016pX();
                                c20936016pX.LIZIZ(LogCommon.ROOM);
                                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                                ScopeManager.LIZ.getClass();
                                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                                if (objLJFF != null) {
                                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_anchor_control_toast_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                                    break;
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                                }
                            case 4004130:
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("connection_type", "pk");
                                linkedHashMap2.put("control_user", "invitee");
                                C1148580fsz c1148580fsz2 = new C1148580fsz();
                                new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(linkedHashMap2);
                                C20936016pX c20936016pX2 = new C20936016pX();
                                c20936016pX2.LIZIZ(LogCommon.ROOM);
                                c20936016pX2.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                                ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
                                RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
                                ScopeManager.LIZ.getClass();
                                Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
                                if (objLJFF2 != null) {
                                    ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_connection_anchor_control_toast_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                                    break;
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                                }
                        }
                    } else {
                        InterfaceC20901816k1 interfaceC20901816k13 = this.a.e;
                        if (interfaceC20901816k13 != null && (interfaceC20981816wvLLZ = interfaceC20901816k13.LLZ()) != null && (observableLJ = interfaceC20981816wvLLZ.LJ()) != null) {
                            Scheduler schedulerIo = Schedulers.io();
                            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                            Observable observableSubscribeOn = observableLJ.subscribeOn(schedulerIo);
                            if (observableSubscribeOn != null) {
                                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                                Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                                if (observableObserveOn != null) {
                                    PkLinkBizDataContext pkLinkBizDataContext2 = this.a;
                                    Disposable disposableSubscribe3 = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(pkLinkBizDataContext2, 495), 852), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(pkLinkBizDataContext2, 498), 855));
                                    if (disposableSubscribe3 != null) {
                                        DisposableKt.bind(disposableSubscribe3, this.a.p);
                                    }
                                }
                            }
                        }
                    }
                }
                HashMap map = new HashMap();
                map.put("event_name", "INVITE_BATTLE_FAILED");
                C20903316kG c20903316kGLLLIIII = this.a.LLLIIII();
                if (c20903316kGLLLIIII == null || (iRoomLJIILJJIL = c20903316kGLLLIIII.LJIILJJIL()) == null || (string = Long.valueOf(iRoomLJIILJJIL.getId()).toString()) == null) {
                    string = "";
                }
                map.put("target_room_id", string);
                C20878916gK.LJFF("ttlive_pk", map);
                InterfaceC20887716hk interfaceC20887716hkJl1 = this.a.jl1();
                if (interfaceC20887716hkJl1 != null) {
                    interfaceC20887716hkJl1.LIZJ();
                    PkLinkBizDataContext pkLinkBizDataContext3 = this.a;
                    InterfaceC20901816k1 interfaceC20901816k14 = pkLinkBizDataContext3.e;
                    if (interfaceC20901816k14 != null && (interfaceC20920216mzLJZ = interfaceC20901816k14.LJZ()) != null && (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
                        numValueOf = Integer.valueOf(abstractC20956016sl.LIZLLL);
                        if (numValueOf == null || numValueOf.intValue() != 4) {
                        }
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf == null || numValueOf.intValue() != 1) {
                        C20902716kA c20902716kAM1 = pkLinkBizDataContext3.M1();
                        if (c20902716kAM1 != null) {
                            c20902716kAM1.LIZ("pkInviteFailed");
                        }
                        C20902916kC c20902916kCN = pkLinkBizDataContext3.n();
                        if (c20902916kCN != null && c20902916kCN.LIZJ() && c20902916kCN.LIZIZ().getPkInviteFailedOpt() && (c20902216k5A2 = pkLinkBizDataContext3.A2()) != null && c20902216k5A2.LJ()) {
                            C21223317um.LJ("ttlive_anchor_link", "pkInviteFailed intercept reset dataHolder", null);
                        }
                        pkLinkBizDataContext3.il1("onInviteFailed", false);
                    }
                }
                this.a.F.setValue(C20947616rP.LIZIZ);
            }
        };
        this.G3 = r4;
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 44)), this.p);
        if (interfaceC20896516jA != null && (nextLiveDataCm0 = interfaceC20896516jA.cm0()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataCm0)) != null && (disposableSubscribe2 = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 477), 821))) != null) {
            DisposableKt.bind(disposableSubscribe2, this.p);
        }
        InterfaceC20920216mz interfaceC20920216mz = this.R;
        if (interfaceC20920216mz != 0) {
            interfaceC20920216mz.gx0(C20891516iM.LIZ(), r4);
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.e;
        AnchorLinkUserCenterV2 value = null;
        if (interfaceC20901816k12 != null && (c20875916fqJ2 = interfaceC20901816k12.j2()) != null && (interfaceC1702406epAl1 = c20875916fqJ2.al1()) != null) {
            value = interfaceC1702406epAl1.getValue();
        }
        this.i = value;
        if (value != null) {
            value.LJIJ(this.S);
        }
        il1("init", false);
        C951570alE c951570alE = this.L;
        KProperty<?>[] kPropertyArr = C20940316qE.U;
        Disposable disposableSubscribe3 = ((InterfaceC1616790s4A) c951570alE.LIZ(this, kPropertyArr[4])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 479), 824));
        if (disposableSubscribe3 != null) {
            DisposableKt.bind(disposableSubscribe3, this.p);
        }
        Disposable disposableSubscribe4 = ((InterfaceC1616790s4A) this.K.LIZ(this, kPropertyArr[3])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 482), 827));
        if (disposableSubscribe4 != null) {
            DisposableKt.bind(disposableSubscribe4, this.p);
        }
        Disposable disposableSubscribe5 = ((InterfaceC1616790s4A) this.N.LIZ(this, kPropertyArr[6])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 484), 830));
        if (disposableSubscribe5 != null) {
            DisposableKt.bind(disposableSubscribe5, this.p);
        }
        Disposable disposableSubscribe6 = ((InterfaceC1616790s4A) this.f4326O.LIZ(this, kPropertyArr[7])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 487), 837));
        if (disposableSubscribe6 != null) {
            DisposableKt.bind(disposableSubscribe6, this.p);
        }
        Disposable disposableSubscribe7 = ((InterfaceC1616790s4A) this.P.LIZ(this, kPropertyArr[8])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 488), 839));
        if (disposableSubscribe7 != null) {
            DisposableKt.bind(disposableSubscribe7, this.p);
        }
        Disposable disposableSubscribe8 = ((InterfaceC1616790s4A) this.M.LIZ(this, kPropertyArr[5])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 491), 842));
        if (disposableSubscribe8 != null) {
            DisposableKt.bind(disposableSubscribe8, this.p);
        }
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            Observable observableI91 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJII.getValue(), false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass10(this), 846))) != null) {
                DisposableKt.bind(disposableSubscribe, this.p);
            }
        }
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final Disposable v61(IRoom iRoom, long j, String str, String str2, int i, int i2, C20940916qK c20940916qK, AObjectS134S0000000_43 aObjectS134S0000000_43, AObjectS332S0100000_43 aObjectS332S0100000_43) {
        boolean z;
        BizType bizType;
        String strLIZ;
        long durationTime;
        List<IBattleRivalTag> list = c20940916qK.LIZ;
        if (list != null) {
            this.p2.clear();
            this.p2.addAll(list);
        }
        IBattleConfigSetting iBattleConfigSetting = c20940916qK.LJI;
        if (iBattleConfigSetting != null && iBattleConfigSetting.getVoteData() != null) {
            this.L1 = true;
        }
        IBattleConfigSetting iBattleConfigSetting2 = c20940916qK.LJI;
        if (iBattleConfigSetting2 != null) {
            this.H2 = iBattleConfigSetting2;
        }
        String str3 = c20940916qK.LJIIJJI;
        int iLJ = 0;
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        C20916416mN c20916416mN = null;
        if (!z) {
            this.v2 = c20940916qK.LJIIJJI;
        } else {
            this.v2 = null;
        }
        IBattleConfigSetting iBattleConfigSetting3 = c20940916qK.LJI;
        long id = 0;
        if (iBattleConfigSetting3 != null) {
            IVoteSetting voteData = iBattleConfigSetting3.getVoteData();
            if (voteData != null) {
                durationTime = voteData.getDurationTime();
            } else {
                durationTime = 0;
            }
            c20916416mN = new C20916416mN(durationTime, iBattleConfigSetting3.getVoteData(), 4);
        }
        this.x2 = c20916416mN;
        if (i == 1) {
            this.G2 = false;
        }
        if (this.v2 == null) {
            bizType = BizType.PK;
        } else {
            bizType = BizType.OpenGame;
        }
        InterfaceC20961816th interfaceC20961816thEj = Ej();
        int iLIZ = C20891516iM.LIZ();
        IRoom room = getRoom();
        if (room != null) {
            id = room.getId();
        }
        int iOrdinal = bizType.ordinal();
        String strLJIIJ = c20940916qK.LIZIZ;
        if (strLJIIJ == null) {
            strLJIIJ = AnonymousClass1768.LJIIJ();
        }
        int i3 = c20940916qK.LIZJ;
        String str4 = c20940916qK.LIZLLL;
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        int i4 = c20940916qK.LJ;
        Integer numValueOf = Integer.valueOf(c20940916qK.LJFF);
        String json = GsonProtectorUtils.toJson(Json.getGson(), c20940916qK.LJI);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        String str6 = c20940916qK.LJII;
        C20903316kG c20903316kGLLLIIII = LLLIIII();
        if (c20903316kGLLLIIII != null) {
            iLJ = c20903316kGLLLIIII.LJ();
        }
        int i5 = c20940916qK.LJIIIIZZ;
        long j2 = c20940916qK.LJIIIZ;
        IClientAttachedInfo iClientAttachedInfo = c20940916qK.LJIIJ;
        if (iClientAttachedInfo == null) {
            strLIZ = "";
        } else {
            strLIZ = C20877616g7.LIZ(iClientAttachedInfo);
        }
        String str7 = this.v2;
        if (str7 != null) {
            str5 = str7;
        }
        return interfaceC20961816thEj.LIZLLL(new C20986916xk(iLIZ, id, j, i2, i, str, str2, iRoom, iOrdinal, strLJIIJ, i3, str4, 0L, i4, numValueOf, 0, null, json, null, str6, iLJ, i5, j2, null, strLIZ, str5, c20940916qK.LJIIL, null, 344195072), new AObjectS204S0200000_43(aObjectS134S0000000_43, c20940916qK, 85), new AObjectS204S0200000_43(aObjectS332S0100000_43, c20940916qK, 88), null);
    }
}
