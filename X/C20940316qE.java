package X;

import Y.AActionS602S0100000_43;
import Y.AObjectS134S0000000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext;
import com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.IRoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* renamed from: X.16qE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C20940316qE extends C1627510sLS implements InterfaceC20894716is {
    public static final /* synthetic */ KProperty<Object>[] U;
    public boolean A;
    public boolean B;
    public C20946116rA C;
    public C20941016qL D;
    public boolean E;
    public final MutableLiveData<AbstractC20947716rQ> F;
    public final C951570alE G;
    public final C951570alE H;
    public final MutableLiveData<C20931616op> I;

    /* renamed from: J, reason: collision with root package name */
    public final C951570alE f4325J;
    public final C951570alE K;
    public final C951570alE L;
    public final C951570alE M;
    public final C951570alE N;

    /* renamed from: O, reason: collision with root package name */
    public final C951570alE f4326O;
    public final C951570alE P;
    public AbstractC20894516iq Q;
    public final InterfaceC20920216mz R;
    public final C20941116qM S;
    public final C20940216qD T;
    public final InterfaceC20896516jA b;
    public final InterfaceC20888916hw c;
    public final InterfaceC1487320ohL d;
    public final InterfaceC20901816k1 e;
    public final InterfaceC20897816jN f;
    public InterfaceC20961816th g;
    public final InterfaceC20932416ox h;
    public InterfaceC20941316qO i;
    public boolean j;
    public InterfaceC20862416df k;
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public boolean f4327m;
    public ILinkerMessage n;
    public final C17G4 o;
    public final CompositeDisposable p;
    public final C20903816kL q;
    public final boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public String f4328t;
    public String u;
    public String v;
    public IMultiLiveCoreInfo w;
    public IMultiRtcInfoBridge x;
    public boolean y;
    public Map<Long, ? extends IRoomLinkerContent> z;

    @Override // X.InterfaceC20894716is
    public final IMultiLiveCoreInfo LLLLLLIL() {
        return this.w;
    }

    @Override // X.InterfaceC20894716is
    public final IMultiRtcInfoBridge T2() {
        return this.x;
    }

    @Override // X.InterfaceC20894716is
    public final AbstractC20894516iq nD0() {
        return this.Q;
    }

    @Override // X.InterfaceC20894716is
    public final String na1() {
        return this.f4328t;
    }

    @Override // X.InterfaceC20894716is
    public long q2() {
        return this.s;
    }

    @Override // X.InterfaceC20894716is
    public final String y30() {
        return this.u;
    }

    public final InterfaceC20961816th Ej() {
        InterfaceC20961816th interfaceC20961816th = this.g;
        if (interfaceC20961816th != null) {
            return interfaceC20961816th;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkOutManager");
        return null;
    }

    public final InterfaceC1616790s4A<C20931816or> gl1() {
        return (InterfaceC1616790s4A) this.G.LIZ(this, U[0]);
    }

    public final boolean dx() {
        C210137174y c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
        if (c210137174yNj == null || c210137174yNj.LJIILLIIL() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long fl1() {
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        InterfaceC20920216mz interfaceC20920216mz = this.R;
        if (interfaceC20920216mz != null && (mutableLiveDataCg = interfaceC20920216mz.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
            return abstractC20956016sl.LIZ;
        }
        return 0L;
    }

    public final IRoom getRoom() {
        IRoomBase iRoomBaseSF0;
        C17G4 roomContext;
        InterfaceC1487320ohL interfaceC1487320ohL = this.d;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        return (IRoom) iRoomBaseSF0;
    }

    public final boolean hl1() {
        IPKLinkBizDataService iPKLinkBizDataServiceM;
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null && (iPKLinkBizDataServiceM = interfaceC20901816k1.m()) != null) {
            return iPKLinkBizDataServiceM.m6();
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20940316qE.class, "pkAdvanceEvent", "getPkAdvanceEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20940316qE.class, "enableRenderEvent", "getEnableRenderEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20940316qE.class, "switchToAnchor", "getSwitchToAnchor()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20940316qE.class, "beInviteEvent", "getBeInviteEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C20940316qE.class, "inviteSuccessEvent", "getInviteSuccessEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C20940316qE.class, "receiveReplyEvent", "getReceiveReplyEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C20940316qE.class, "cancelInviteSuccessEvent", "getCancelInviteSuccessEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C20940316qE.class, "receiveCancelEvent", "getReceiveCancelEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C20940316qE.class, "replySuccessEvent", "getReplySuccessEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl9);
        U = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // X.InterfaceC20894716is
    public final void S81(AbstractC20894516iq source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.Q = source;
    }

    public static final InterfaceC20920216mz Zk1(C20940316qE c20940316qE) {
        InterfaceC20901816k1 interfaceC20901816k1 = c20940316qE.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LJZ();
        }
        return null;
    }

    public static final InterfaceC20938316pu al1(C20940316qE c20940316qE) {
        InterfaceC20901816k1 interfaceC20901816k1 = c20940316qE.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLILIL();
        }
        return null;
    }

    public static final InterfaceC20862716di bl1(C20940316qE c20940316qE) {
        InterfaceC20901816k1 interfaceC20901816k1 = c20940316qE.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LJJZZIII();
        }
        return null;
    }

    public static final C20924616nh cl1(C20940316qE c20940316qE) {
        InterfaceC20901816k1 interfaceC20901816k1 = c20940316qE.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A();
        }
        return null;
    }

    public static final IPKLinkBizDataService dl1(C20940316qE c20940316qE) {
        InterfaceC20901816k1 interfaceC20901816k1 = c20940316qE.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.m();
        }
        return null;
    }

    public static final RevLinkMultiChannelDataContext el1(C20940316qE c20940316qE) {
        InterfaceC20901816k1 interfaceC20901816k1 = c20940316qE.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.k2();
        }
        return null;
    }

    public void il1(String reqSrc, boolean z) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.E = false;
        C20902216k5 c20902216k5A2 = null;
        this.C = null;
        this.f4327m = false;
        this.s = 0L;
        this.f4328t = "";
        this.l = "";
        this.w = null;
        this.x = null;
        this.y = false;
        this.u = "";
        this.z = null;
        this.A = false;
        this.B = false;
        ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).resetLinkData();
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null) {
            c20902216k5A2 = interfaceC20901816k1.A2();
        }
        if ((c20902216k5A2 != null && c20902216k5A2.LIZJ()) || z) {
            return;
        }
        C21223317um.LIZIZ("ttlive_anchor_link", "pkLinkUserCenter clear", new IllegalStateException());
        InterfaceC20941316qO interfaceC20941316qO = this.i;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LIZIZ(true);
        }
        InterfaceC20941316qO interfaceC20941316qO2 = this.i;
        if (interfaceC20941316qO2 == null) {
            return;
        }
        interfaceC20941316qO2.clear(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.16qM] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.16qD, X.16sy] */
    public C20940316qE(InterfaceC20896516jA interfaceC20896516jA, InterfaceC20888916hw interfaceC20888916hw, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20897816jN interfaceC20897816jN) {
        C17G4 roomContext;
        C20903816kL c20903816kLN;
        boolean zQv;
        C20961716tg c20961716tgLi1;
        this.b = interfaceC20896516jA;
        this.c = interfaceC20888916hw;
        this.d = interfaceC1487320ohL;
        this.e = interfaceC20901816k1;
        this.f = interfaceC20897816jN;
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.o = roomContext;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.p = compositeDisposable;
        if (interfaceC20901816k1 != null) {
            c20903816kLN = interfaceC20901816k1.N();
        } else {
            c20903816kLN = null;
        }
        this.q = c20903816kLN;
        this.f4328t = "";
        this.u = "";
        this.F = new MutableLiveData<>();
        this.G = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(225));
        this.H = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(227));
        this.I = new MutableLiveData<>();
        this.f4325J = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(228));
        this.K = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(229));
        this.L = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(230));
        this.M = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(232));
        this.N = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(233));
        this.f4326O = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(235));
        this.P = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(236));
        this.Q = C20907016kr.LIZJ;
        InterfaceC20920216mz interfaceC20920216mzLJZ = interfaceC20901816k1 != null ? interfaceC20901816k1.LJZ() : 0;
        this.R = interfaceC20920216mzLJZ;
        final PkLinkBizDataContext pkLinkBizDataContext = (PkLinkBizDataContext) this;
        this.S = new C20868316ec() { // from class: X.16qM
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LJII(int i, int i2) {
                MutableLiveData mutableLiveDataCg;
                AbstractC20956016sl abstractC20956016sl;
                C20940316qE c20940316qE;
                C20946116rA c20946116rA;
                C20903316kG c20903316kGLLLIIII;
                long id;
                C20991216yR c20991216yRLJLJLJ;
                C20903316kG c20903316kGLLLIIII2;
                IRoom iRoomLIZIZ;
                IRoom iRoomLIZIZ2;
                InterfaceC20920216mz interfaceC20920216mz = pkLinkBizDataContext.R;
                if (interfaceC20920216mz != null && (mutableLiveDataCg = interfaceC20920216mz.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null && abstractC20956016sl.LIZLLL == 2 && (c20946116rA = (c20940316qE = pkLinkBizDataContext).C) != null && c20946116rA.LIZIZ && i2 == 3 && c20946116rA != null && !c20946116rA.LIZLLL) {
                    InterfaceC20901816k1 interfaceC20901816k12 = c20940316qE.e;
                    if (interfaceC20901816k12 != null) {
                        c20903316kGLLLIIII = interfaceC20901816k12.LLLIIII();
                    } else {
                        c20903316kGLLLIIII = null;
                    }
                    long id2 = 0;
                    if (c20903316kGLLLIIII != null && (iRoomLIZIZ2 = c20903316kGLLLIIII.LIZIZ()) != null) {
                        id = iRoomLIZIZ2.getId();
                    } else {
                        id = 0;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPkWaitingListChanged stopForwardStreamToRoom ");
                    sb.append(id);
                    C21223317um.LJ("ttlive_pk", StringBuilderCache.release(sb), null);
                    InterfaceC20862716di interfaceC20862716diBl1 = C20940316qE.bl1(pkLinkBizDataContext);
                    if (interfaceC20862716diBl1 != null && (c20991216yRLJLJLJ = interfaceC20862716diBl1.LJLJLJ()) != null) {
                        InterfaceC20901816k1 interfaceC20901816k13 = pkLinkBizDataContext.e;
                        if (interfaceC20901816k13 != null && (c20903316kGLLLIIII2 = interfaceC20901816k13.LLLIIII()) != null && (iRoomLIZIZ = c20903316kGLLLIIII2.LIZIZ()) != null) {
                            id2 = iRoomLIZIZ.getId();
                        }
                        c20991216yRLJLJLJ.LLJJJIL(id2, "pkWaitingListChanged");
                    }
                    RevLinkMultiChannelDataContext revLinkMultiChannelDataContextEl1 = C20940316qE.el1(pkLinkBizDataContext);
                    if (revLinkMultiChannelDataContextEl1 != null) {
                        revLinkMultiChannelDataContextEl1.Zk1(id, false);
                    }
                }
            }
        };
        ?? r3 = new C20934316pG() { // from class: X.16qD
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void LLILZLL(C20986916xk params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC20938316pu interfaceC20938316puAl1 = C20940316qE.al1(pkLinkBizDataContext);
                if (interfaceC20938316puAl1 != null && interfaceC20938316puAl1.Q1() == 0) {
                    C20940316qE c20940316qE = pkLinkBizDataContext;
                    c20940316qE.C = new C20946116rA();
                    c20940316qE.D = new C20941016qL(c20940316qE.e);
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void LLLLLZIL(C20987116xm params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C20940316qE c20940316qE = pkLinkBizDataContext;
                C20946116rA c20946116rA = c20940316qE.C;
                if (c20946116rA != null) {
                    c20946116rA.LIZLLL = true;
                }
                C20924616nh c20924616nhCl1 = C20940316qE.cl1(c20940316qE);
                if (c20924616nhCl1 != null) {
                    c20924616nhCl1.f = System.currentTimeMillis();
                }
                C20940316qE c20940316qE2 = pkLinkBizDataContext;
                ((InterfaceC1616790s4A) c20940316qE2.H.LIZ(c20940316qE2, C20940316qE.U[1])).LIZ(new C959120axP(false, params.LJ));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void U3(int i, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                C20940316qE c20940316qE = pkLinkBizDataContext;
                if (c20940316qE.s == 0) {
                    return;
                }
                c20940316qE.gl1().LIZ(new C20931816or(false));
                C20940316qE c20940316qE2 = pkLinkBizDataContext;
                ((InterfaceC1616790s4A) c20940316qE2.f4326O.LIZ(c20940316qE2, C20940316qE.U[7])).LIZ(new C20945316r2(i, (ILinkerMessage) linkerMessage.castTo(ILinkerMessage.class)));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Z(C20962016tj params, long j, AbstractC20957716t2 abstractC20957716t2) {
                MutableLiveData mutableLiveDataCg;
                AbstractC20956016sl abstractC20956016sl;
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC20941316qO interfaceC20941316qO = pkLinkBizDataContext.i;
                if (interfaceC20941316qO != null) {
                    interfaceC20941316qO.LJIIJJI(params.LJ);
                }
                C20941016qL c20941016qL = pkLinkBizDataContext.D;
                if (c20941016qL != null) {
                    c20941016qL.LIZJ(params.LIZLLL);
                }
                Integer numValueOf = null;
                if (params.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pk cancelMultiAnchorInvite success ");
                    sb.append(params);
                    C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
                    return;
                }
                InterfaceC20920216mz interfaceC20920216mzZk1 = C20940316qE.Zk1(pkLinkBizDataContext);
                if (interfaceC20920216mzZk1 == null || (mutableLiveDataCg = interfaceC20920216mzZk1.Cg()) == null || (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) == null || (numValueOf = Integer.valueOf(abstractC20956016sl.LIZLLL)) == null || numValueOf.intValue() != 4) {
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        return;
                    }
                    pkLinkBizDataContext.gl1().LIZ(new C20931816or(true));
                    C20940316qE c20940316qE = pkLinkBizDataContext;
                    ((InterfaceC1616790s4A) c20940316qE.N.LIZ(c20940316qE, C20940316qE.U[6])).LIZ(new C20948516rY(params.LIZ, pkLinkBizDataContext.s, params.LIZJ, params.LJ, params.LJFF, params));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0098  */
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void dd(int r14, com.bytedance.android.livesdk.link.model.ILinkerMessage r15, X.AbstractC20957716t2 r16) {
                /*
                    Method dump skipped, instructions count: 672
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20940216qD.dd(int, com.bytedance.android.livesdk.link.model.ILinkerMessage, X.16t2):void");
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void xd(int i, ILinkerMessage _linkerMessage, AbstractC20957716t2 abstractC20957716t2) throws JSONException {
                boolean z;
                C20924716ni c20924716niVv;
                boolean z2;
                ILinkerReplyContent reply;
                ILinkMicInfo fromLinkmicInfo;
                String interactIdStr;
                ILinkerReplyContent reply2;
                ILinkMicInfo toLinkmicInfo;
                String string;
                boolean bizJoinChannel;
                MutableLiveData mutableLiveData;
                IMultiChannelInfoBridge iMultiChannelInfoBridge;
                Map<Long, String> channelMap;
                InterfaceC20862716di interfaceC20862716diBl1;
                C20991216yR c20991216yRLJLJLJ;
                InterfaceC20862716di interfaceC20862716diBl12;
                C20991216yR c20991216yRLJLJLJ2;
                String rtcInfo;
                C20991216yR c20991216yRLJLJLJ3;
                Map<Long, IRoomLinkerContent> linkerContentMap;
                Map map;
                ILinkerReplyContent reply3;
                ILinkMicInfo fromLinkmicInfo2;
                String rtcInfo2;
                ILinkMicInfo fromLinkmicInfo3;
                String interactIdStr2;
                ILinkerReplyContent reply4;
                ILinkMicInfo toLinkmicInfo2;
                ILinkerReplyContent reply5;
                ILinkMicInfo fromLinkmicInfo4;
                ILinkMicInfo fromLinkmicInfo5;
                String interactIdStr3;
                String str;
                String toUid;
                C20924716ni c20924716niVv2;
                InterfaceC20887716hk interfaceC20887716hkO;
                String toast;
                MutableLiveData mutableLiveData2;
                IMultiChannelInfoBridge iMultiChannelInfoBridge2;
                C20991216yR c20991216yRLJLJLJ4;
                String toUid2;
                InterfaceC20907116ks interfaceC20907116ksQ0;
                String toUid3;
                C20924116nc c20924116ncL2;
                long replyStatus;
                InterfaceC20941316qO interfaceC20941316qO;
                List<IBaseUser> listLLILII;
                String idString;
                C20946116rA c20946116rA;
                List<IBaseUser> listLLILII2;
                IBaseUser iBaseUser;
                Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
                ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
                ILinkerReplyContent reply6 = iLinkerMessage.getReply();
                LinkedHashMap linkedHashMap = null;
                Integer numValueOf = null;
                linkedHashMap = null;
                linkedHashMap = null;
                int replyStatus2 = 0;
                if (reply6 != null && (toUid3 = reply6.getToUid()) != null) {
                    C20940316qE c20940316qE = pkLinkBizDataContext;
                    ILinkerReplyContent reply7 = iLinkerMessage.getReply();
                    if (reply7 != null && ((int) reply7.getReplyStatus()) == 1 && (interfaceC20941316qO = c20940316qE.i) != null && (listLLILII = interfaceC20941316qO.LLILII()) != null && listLLILII.size() > 0) {
                        InterfaceC20941316qO interfaceC20941316qO2 = c20940316qE.i;
                        if (interfaceC20941316qO2 != null && (listLLILII2 = interfaceC20941316qO2.LLILII()) != null && (iBaseUser = listLLILII2.get(0)) != null) {
                            idString = iBaseUser.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, toUid3) && (c20946116rA = c20940316qE.C) != null) {
                            c20946116rA.LJ = true;
                        }
                    }
                    InterfaceC20901816k1 interfaceC20901816k12 = c20940316qE.e;
                    if (interfaceC20901816k12 != null && (c20924116ncL2 = interfaceC20901816k12.L2()) != null) {
                        ILinkerReplyContent reply8 = iLinkerMessage.getReply();
                        if (reply8 != null) {
                            replyStatus = reply8.getReplyStatus();
                        } else {
                            replyStatus = 0;
                        }
                        c20924116ncL2.LJ(replyStatus, toUid3);
                    }
                    InterfaceC20941316qO interfaceC20941316qO3 = c20940316qE.i;
                    if (interfaceC20941316qO3 != null) {
                        interfaceC20941316qO3.LJIILL(toUid3);
                    }
                    C20941016qL c20941016qL = c20940316qE.D;
                    if (c20941016qL != null) {
                        c20941016qL.LIZJ(toUid3);
                    }
                }
                C20946116rA c20946116rA2 = pkLinkBizDataContext.C;
                if (c20946116rA2 != null && c20946116rA2.LIZ) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ILinkerReplyContent reply9 = iLinkerMessage.getReply();
                    if (reply9 != null && ((int) reply9.getReplyStatus()) == 1) {
                        ILinkerReplyContent reply10 = iLinkerMessage.getReply();
                        if (reply10 != null && reply10.getSwitchToScene() == 7) {
                            C20925516nq c20925516nq = new C20925516nq(null, null, 0L, iLinkerMessage, abstractC20957716t2, 7);
                            C20940316qE c20940316qE2 = pkLinkBizDataContext;
                            ((InterfaceC1616790s4A) c20940316qE2.f4325J.LIZ(c20940316qE2, C20940316qE.U[2])).LIZ(c20925516nq);
                            InterfaceC20901816k1 interfaceC20901816k13 = pkLinkBizDataContext.e;
                            if (interfaceC20901816k13 != null && (interfaceC20907116ksQ0 = interfaceC20901816k13.q0()) != null) {
                                interfaceC20907116ksQ0.ke(c20925516nq, abstractC20957716t2);
                            }
                            pkLinkBizDataContext.il1("switchAnchorFromMultiInvite", false);
                            return;
                        }
                        ILinkerReplyContent reply11 = iLinkerMessage.getReply();
                        if (reply11 != null && (toUid2 = reply11.getToUid()) != null) {
                            pkLinkBizDataContext.v = toUid2;
                        }
                        RevLinkMultiChannelDataContext revLinkMultiChannelDataContextEl1 = C20940316qE.el1(pkLinkBizDataContext);
                        if (revLinkMultiChannelDataContextEl1 != null && (mutableLiveData2 = revLinkMultiChannelDataContextEl1.e) != null && (iMultiChannelInfoBridge2 = (IMultiChannelInfoBridge) mutableLiveData2.getValue()) != null) {
                            C20940316qE c20940316qE3 = pkLinkBizDataContext;
                            if (iMultiChannelInfoBridge2.getUseMultiChannel()) {
                                InterfaceC20862716di interfaceC20862716diBl13 = C20940316qE.bl1(c20940316qE3);
                                if (interfaceC20862716diBl13 != null) {
                                    c20991216yRLJLJLJ4 = interfaceC20862716diBl13.LJLJLJ();
                                    if (c20991216yRLJLJLJ4 != null && c20991216yRLJLJLJ4.LJJIII()) {
                                        Map<Long, String> channelMap2 = iMultiChannelInfoBridge2.getChannelMap();
                                        if (channelMap2 != null) {
                                            c20991216yRLJLJLJ4.LJJJ(channelMap2, "pkReceiveReply", String.valueOf(c20940316qE3.fl1()));
                                        }
                                    }
                                } else {
                                    c20991216yRLJLJLJ4 = null;
                                }
                                Map<Long, String> channelMap3 = iMultiChannelInfoBridge2.getChannelMap();
                                if (channelMap3 != null && c20991216yRLJLJLJ4 != null) {
                                    c20991216yRLJLJLJ4.LLILLIZIL(channelMap3, "pkReceiveReply", String.valueOf(c20940316qE3.fl1()));
                                }
                            }
                        }
                    } else {
                        ILinkerReplyContent reply12 = iLinkerMessage.getReply();
                        if (reply12 != null && (toast = reply12.getToast()) != null && toast.length() > 0) {
                            C21198317qk.LIZIZ(toast, 0);
                        }
                        InterfaceC20938316pu interfaceC20938316puAl1 = C20940316qE.al1(pkLinkBizDataContext);
                        if (interfaceC20938316puAl1 != null && interfaceC20938316puAl1.Q1() == 1) {
                            return;
                        }
                        InterfaceC20938316pu interfaceC20938316puAl12 = C20940316qE.al1(pkLinkBizDataContext);
                        if (interfaceC20938316puAl12 != null && interfaceC20938316puAl12.Q1() == 4) {
                            return;
                        }
                    }
                }
                InterfaceC20901816k1 interfaceC20901816k14 = pkLinkBizDataContext.e;
                if (interfaceC20901816k14 != null && (interfaceC20887716hkO = interfaceC20901816k14.O()) != null && C20863616dr.LIZ(interfaceC20887716hkO.LIZJ(), 4)) {
                    ILinkerReplyContent reply13 = iLinkerMessage.getReply();
                    if (reply13 != null) {
                        numValueOf = Integer.valueOf((int) reply13.getReplyStatus());
                    }
                    C21198317qk.LIZ(C20948116rU.LIZ(numValueOf), 0);
                    return;
                }
                IPKLinkBizDataService iPKLinkBizDataServiceDl1 = C20940316qE.dl1(pkLinkBizDataContext);
                if (iPKLinkBizDataServiceDl1 != null && (c20924716niVv = iPKLinkBizDataServiceDl1.Vv()) != null && c20924716niVv.LIZIZ != null) {
                    C20940316qE c20940316qE4 = pkLinkBizDataContext;
                    if (c20940316qE4.s == 0) {
                        IPKLinkBizDataService iPKLinkBizDataServiceDl12 = C20940316qE.dl1(c20940316qE4);
                        if (iPKLinkBizDataServiceDl12 != null && (c20924716niVv2 = iPKLinkBizDataServiceDl12.Vv()) != null) {
                            str = c20924716niVv2.LIZIZ;
                        } else {
                            str = null;
                        }
                        ILinkerReplyContent reply14 = iLinkerMessage.getReply();
                        if (reply14 != null) {
                            toUid = reply14.getToUid();
                        } else {
                            toUid = null;
                        }
                        if (Intrinsics.areEqual(str, toUid)) {
                            pkLinkBizDataContext.n = iLinkerMessage;
                            return;
                        }
                    }
                    if (pkLinkBizDataContext.s != iLinkerMessage.getLinkerId()) {
                        return;
                    }
                    C20940316qE c20940316qE5 = pkLinkBizDataContext;
                    c20940316qE5.f4327m = true;
                    C20924616nh c20924616nhCl1 = C20940316qE.cl1(c20940316qE5);
                    if (c20924616nhCl1 != null) {
                        c20924616nhCl1.g = System.currentTimeMillis();
                    }
                    C20940316qE c20940316qE6 = pkLinkBizDataContext;
                    ILinkerReplyContent reply15 = iLinkerMessage.getReply();
                    if (reply15 != null && (fromLinkmicInfo5 = reply15.getFromLinkmicInfo()) != null && (interactIdStr3 = fromLinkmicInfo5.getInteractIdStr()) != null && interactIdStr3.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    String str2 = "";
                    if (!z2 ? (reply = iLinkerMessage.getReply()) == null || (fromLinkmicInfo = reply.getFromLinkmicInfo()) == null || (interactIdStr = fromLinkmicInfo.getInteractIdStr()) == null : (reply5 = iLinkerMessage.getReply()) == null || (fromLinkmicInfo4 = reply5.getFromLinkmicInfo()) == null || (interactIdStr = Long.valueOf(fromLinkmicInfo4.getInteractId()).toString()) == null) {
                        interactIdStr = "";
                    }
                    c20940316qE6.getClass();
                    c20940316qE6.f4328t = interactIdStr;
                    C20940316qE c20940316qE7 = pkLinkBizDataContext;
                    ILinkerReplyContent reply16 = iLinkerMessage.getReply();
                    if (reply16 == null || (fromLinkmicInfo3 = reply16.getFromLinkmicInfo()) == null || (interactIdStr2 = fromLinkmicInfo3.getInteractIdStr()) == null || interactIdStr2.length() == 0 ? (reply2 = iLinkerMessage.getReply()) == null || (toLinkmicInfo = reply2.getToLinkmicInfo()) == null || (string = Long.valueOf(toLinkmicInfo.getInteractId()).toString()) == null : (reply4 = iLinkerMessage.getReply()) == null || (toLinkmicInfo2 = reply4.getToLinkmicInfo()) == null || (string = toLinkmicInfo2.getInteractIdStr()) == null) {
                        string = "";
                    }
                    c20940316qE7.getClass();
                    c20940316qE7.u = string;
                    ILinkerReplyContent reply17 = iLinkerMessage.getReply();
                    if (reply17 != null && ((int) reply17.getReplyStatus()) == 1 && (reply3 = iLinkerMessage.getReply()) != null && (fromLinkmicInfo2 = reply3.getFromLinkmicInfo()) != null && (rtcInfo2 = fromLinkmicInfo2.getRtcInfo()) != null) {
                        pkLinkBizDataContext.l = rtcInfo2;
                    }
                    C20940316qE c20940316qE8 = pkLinkBizDataContext;
                    ILinkerReplyContent reply18 = iLinkerMessage.getReply();
                    if (reply18 != null) {
                        bizJoinChannel = reply18.getBizJoinChannel();
                    } else {
                        bizJoinChannel = false;
                    }
                    c20940316qE8.y = bizJoinChannel;
                    C20924616nh c20924616nhCl12 = C20940316qE.cl1(pkLinkBizDataContext);
                    if (c20924616nhCl12 != null) {
                        c20924616nhCl12.j = pkLinkBizDataContext.y;
                    }
                    C20924616nh c20924616nhCl13 = C20940316qE.cl1(pkLinkBizDataContext);
                    if (c20924616nhCl13 != null) {
                        boolean zHl1 = pkLinkBizDataContext.hl1();
                        C20940316qE c20940316qE9 = pkLinkBizDataContext;
                        c20924616nhCl13.LJIILIIL("onReceiveReply", zHl1, c20940316qE9.A, c20940316qE9.B, c20940316qE9.y);
                    }
                    C20940316qE c20940316qE10 = pkLinkBizDataContext;
                    ILinkerReplyContent reply19 = iLinkerMessage.getReply();
                    if (reply19 != null && (linkerContentMap = reply19.getLinkerContentMap()) != null && (map = MapsKt__MapsKt.toMap(linkerContentMap)) != null) {
                        linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            linkedHashMap.put(Long.valueOf(((Number) entry.getKey()).longValue()), entry.getValue());
                        }
                    }
                    c20940316qE10.z = linkedHashMap;
                    ILinkerReplyContent reply20 = iLinkerMessage.getReply();
                    if (reply20 != null && ((int) reply20.getReplyStatus()) == 1 && (pkLinkBizDataContext.hl1() || pkLinkBizDataContext.B)) {
                        if (pkLinkBizDataContext.hl1()) {
                            InterfaceC20862716di interfaceC20862716diBl14 = C20940316qE.bl1(pkLinkBizDataContext);
                            if (interfaceC20862716diBl14 != null && (c20991216yRLJLJLJ3 = interfaceC20862716diBl14.LJLJLJ()) != null) {
                                c20991216yRLJLJLJ3.LLIIZ(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getData(), "receiveReply");
                            }
                            if (C20940816qJ.LIZ.LIZ() && (interfaceC20862716diBl12 = C20940316qE.bl1(pkLinkBizDataContext)) != null && (c20991216yRLJLJLJ2 = interfaceC20862716diBl12.LJLJLJ()) != null) {
                                InterfaceC20938316pu interfaceC20938316puAl13 = C20940316qE.al1(pkLinkBizDataContext);
                                if (interfaceC20938316puAl13 == null || (rtcInfo = interfaceC20938316puAl13.getRtcInfo()) == null) {
                                    rtcInfo = "";
                                }
                                c20991216yRLJLJLJ2.LJJIJ(rtcInfo);
                            }
                        }
                        InterfaceC20888916hw interfaceC20888916hw2 = pkLinkBizDataContext.c;
                        if (interfaceC20888916hw2 != null) {
                            interfaceC20888916hw2.S90();
                        }
                        RevLinkMultiChannelDataContext revLinkMultiChannelDataContextEl12 = C20940316qE.el1(pkLinkBizDataContext);
                        if (revLinkMultiChannelDataContextEl12 != null && (mutableLiveData = revLinkMultiChannelDataContextEl12.e) != null && (iMultiChannelInfoBridge = (IMultiChannelInfoBridge) mutableLiveData.getValue()) != null) {
                            C20940316qE c20940316qE11 = pkLinkBizDataContext;
                            if (iMultiChannelInfoBridge.getUseMultiChannel() && (channelMap = iMultiChannelInfoBridge.getChannelMap()) != null && (interfaceC20862716diBl1 = C20940316qE.bl1(c20940316qE11)) != null && (c20991216yRLJLJLJ = interfaceC20862716diBl1.LJLJLJ()) != null) {
                                String strValueOf = String.valueOf(c20940316qE11.fl1());
                                if (strValueOf != null) {
                                    str2 = strValueOf;
                                }
                                c20991216yRLJLJLJ.LLILLIZIL(channelMap, "pkReceiveReply", str2);
                            }
                        }
                    }
                    ILinkerReplyContent reply21 = iLinkerMessage.getReply();
                    if (reply21 != null) {
                        replyStatus2 = (int) reply21.getReplyStatus();
                    }
                    C20940316qE c20940316qE12 = pkLinkBizDataContext;
                    C951570alE c951570alE = c20940316qE12.H;
                    KProperty<?>[] kPropertyArr = C20940316qE.U;
                    ((InterfaceC1616790s4A) c951570alE.LIZ(c20940316qE12, kPropertyArr[1])).LIZ(new C959120axP(true, replyStatus2));
                    if (replyStatus2 == 1) {
                        pkLinkBizDataContext.F.setValue(C20948016rT.LIZIZ);
                    } else if (replyStatus2 != 4) {
                        pkLinkBizDataContext.F.setValue(C20947616rP.LIZIZ);
                    }
                    C20940316qE c20940316qE13 = pkLinkBizDataContext;
                    ((InterfaceC1616790s4A) c20940316qE13.M.LIZ(c20940316qE13, kPropertyArr[5])).LIZ(new C20945416r3(i, iLinkerMessage));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Hg(C20962016tj params, Throwable th, long j, AbstractC20957716t2 abstractC20957716t2) {
                MutableLiveData mutableLiveDataCg;
                AbstractC20956016sl abstractC20956016sl;
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pk cancelMultiAnchorInvite failed ");
                    sb.append(params);
                    C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
                    return;
                }
                InterfaceC20920216mz interfaceC20920216mzZk1 = C20940316qE.Zk1(pkLinkBizDataContext);
                if (interfaceC20920216mzZk1 != null && (mutableLiveDataCg = interfaceC20920216mzZk1.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null && abstractC20956016sl.LIZLLL == 4) {
                    return;
                }
                pkLinkBizDataContext.gl1().LIZ(new C20931816or(true));
                pkLinkBizDataContext.il1("onCancelInviteFailed", false);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void x0(C20987116xm params, Throwable th, long j, AbstractC20957716t2 abstractC20957716t2) {
                MutableLiveData mutableLiveDataCg;
                AbstractC20956016sl abstractC20956016sl;
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.LJIIIZ.LJFF) {
                    return;
                }
                C1442730nXQ.LIZLLL(th);
                InterfaceC20920216mz interfaceC20920216mzZk1 = C20940316qE.Zk1(pkLinkBizDataContext);
                if (interfaceC20920216mzZk1 != null && (mutableLiveDataCg = interfaceC20920216mzZk1.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null && abstractC20956016sl.LIZLLL == 4) {
                    return;
                }
                pkLinkBizDataContext.gl1().LIZ(new C20931816or(false));
                pkLinkBizDataContext.il1("onReplyFailed", false);
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void J1(C20987116xm params, ILinkReplyResult _replyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
                Long lValueOf;
                boolean z;
                MutableLiveData mutableLiveData;
                IMultiChannelInfoBridge iMultiChannelInfoBridge;
                InterfaceC20907116ks interfaceC20907116ksQ0;
                C20899316jc c20899316jcA0;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(_replyResult, "_replyResult");
                ILinkReplyResult iLinkReplyResult = (ILinkReplyResult) _replyResult.castTo(ILinkReplyResult.class);
                super.J1(params, iLinkReplyResult, j, abstractC20957716t2);
                InterfaceC20901816k1 interfaceC20901816k12 = pkLinkBizDataContext.e;
                C20991216yR c20991216yRLJLJLJ = null;
                if (interfaceC20901816k12 != null && (c20899316jcA0 = interfaceC20901816k12.a0()) != null) {
                    c20899316jcA0.LJ("linkmic/reply/", C20941216qN.LIZJ(params), C20867316eS.LIZ(j));
                }
                HashMap map = new HashMap();
                map.put("event_name", "REPLY_SUCCEED");
                map.put(MiPushMessage.KEY_CONTENT, 6);
                map.put("accesskey", iLinkReplyResult.getAccessKey());
                map.put("link_mic_id", Long.valueOf(iLinkReplyResult.getLinkMicId()));
                C20903816kL c20903816kL = pkLinkBizDataContext.q;
                if (c20903816kL != null) {
                    lValueOf = Long.valueOf(c20903816kL.LIZJ());
                } else {
                    lValueOf = null;
                }
                map.put("channel_id", lValueOf);
                map.put("rtc_ext_info", iLinkReplyResult.getRtcExtInfo());
                C20878916gK.LJFF("ttlive_pk", map);
                if (params.LJIIIZ.LJFF) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pk replyMultiAnchor success ");
                    sb.append(params.LJ);
                    sb.append(' ');
                    sb.append(params);
                    C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
                    return;
                }
                C20946116rA c20946116rA = pkLinkBizDataContext.C;
                boolean z2 = false;
                if (c20946116rA != null && c20946116rA.LIZ) {
                    z = true;
                } else {
                    z = false;
                }
                String str = "";
                if (z && params.LJ == 1) {
                    if (iLinkReplyResult.getSwitchToScene() == 7) {
                        C20925516nq c20925516nq = new C20925516nq(params, iLinkReplyResult, j, null, null, 24);
                        C20940316qE c20940316qE = pkLinkBizDataContext;
                        ((InterfaceC1616790s4A) c20940316qE.f4325J.LIZ(c20940316qE, C20940316qE.U[2])).LIZ(c20925516nq);
                        InterfaceC20901816k1 interfaceC20901816k13 = pkLinkBizDataContext.e;
                        if (interfaceC20901816k13 != null && (interfaceC20907116ksQ0 = interfaceC20901816k13.q0()) != null) {
                            interfaceC20907116ksQ0.ke(c20925516nq, abstractC20957716t2);
                        }
                        pkLinkBizDataContext.il1("switchAnchorFromMultiInvite", false);
                        return;
                    }
                    if (iLinkReplyResult.getCurMaxInviteNum() > 1) {
                        pkLinkBizDataContext.E = true;
                    }
                    RevLinkMultiChannelDataContext revLinkMultiChannelDataContextEl1 = C20940316qE.el1(pkLinkBizDataContext);
                    if (revLinkMultiChannelDataContextEl1 != null && (mutableLiveData = revLinkMultiChannelDataContextEl1.e) != null && (iMultiChannelInfoBridge = (IMultiChannelInfoBridge) mutableLiveData.getValue()) != null) {
                        C20940316qE c20940316qE2 = pkLinkBizDataContext;
                        if (iMultiChannelInfoBridge.getUseMultiChannel()) {
                            InterfaceC20862716di interfaceC20862716diBl1 = C20940316qE.bl1(c20940316qE2);
                            if (interfaceC20862716diBl1 != null && (c20991216yRLJLJLJ = interfaceC20862716diBl1.LJLJLJ()) != null && c20991216yRLJLJLJ.LJJIII()) {
                                z2 = true;
                            }
                            if (z2) {
                                Map<Long, String> channelMap = iMultiChannelInfoBridge.getChannelMap();
                                if (channelMap != null) {
                                    String strValueOf = String.valueOf(c20940316qE2.fl1());
                                    if (strValueOf == null) {
                                        strValueOf = "";
                                    }
                                    c20991216yRLJLJLJ.LJJJ(channelMap, "pkReplySuccess", strValueOf);
                                }
                            } else {
                                Map<Long, String> channelMap2 = iMultiChannelInfoBridge.getChannelMap();
                                if (channelMap2 != null && c20991216yRLJLJLJ != null) {
                                    String strValueOf2 = String.valueOf(c20940316qE2.fl1());
                                    if (strValueOf2 == null) {
                                        strValueOf2 = "";
                                    }
                                    c20991216yRLJLJLJ.LLILLIZIL(channelMap2, "pkReplySuccess", strValueOf2);
                                }
                            }
                        }
                    }
                }
                pkLinkBizDataContext.y = iLinkReplyResult.getBizJoinChannel();
                if (params.LJ == 1) {
                    C20940316qE c20940316qE3 = pkLinkBizDataContext;
                    String rtcExtInfo = iLinkReplyResult.getRtcExtInfo();
                    if (rtcExtInfo != null) {
                        str = rtcExtInfo;
                    }
                    c20940316qE3.l = str;
                }
                C20924616nh c20924616nhCl1 = C20940316qE.cl1(pkLinkBizDataContext);
                if (c20924616nhCl1 != null) {
                    c20924616nhCl1.j = iLinkReplyResult.getBizJoinChannel();
                }
                pkLinkBizDataContext.I.postValue(new C20931616op(params.LJ, iLinkReplyResult.getLayoutInfo()));
                C20940316qE c20940316qE4 = pkLinkBizDataContext;
                ((InterfaceC1616790s4A) c20940316qE4.P.LIZ(c20940316qE4, C20940316qE.U[8])).LIZ(new C20945016qz(params.LIZ, iLinkReplyResult, params.LJ, params.LJIIIZ));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void S4(C20986916xk params, long j, ILinkInviteResult _inviteResult, AbstractC20957716t2 abstractC20957716t2) {
                boolean z;
                InterfaceC20941316qO interfaceC20941316qO;
                List<IBaseUser> listLLILII;
                C20940316qE c20940316qE;
                C20946116rA c20946116rA;
                C20991216yR c20991216yRLJLJLJ;
                List<IBaseUser> listLLILII2;
                IBaseUser iBaseUser;
                boolean inviteeWithAudience;
                Map<Long, IPreRTCLinkUserInfo> preRtcUserInfo;
                String linkmicIdStr;
                IMultiChannelInfo multiChannelInfo;
                Map<Long, String> channelMap;
                IMultiRtcInfoBridge multiRtcInfo;
                IMultiAnchorLinkMicRtcInfoBridge multiAnchorLinkMicRtcInfo;
                Map<Long, String> rtcInfoMap;
                String str;
                IBaseUser owner;
                InterfaceC20941316qO interfaceC20941316qO2;
                C20899316jc c20899316jcA0;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(_inviteResult, "_inviteResult");
                super.S4(params, j, _inviteResult, abstractC20957716t2);
                ILinkInviteResult iLinkInviteResult = (ILinkInviteResult) _inviteResult.castTo(ILinkInviteResult.class);
                InterfaceC20901816k1 interfaceC20901816k12 = pkLinkBizDataContext.e;
                InterfaceC20938716py liveVideoClientFactory = null;
                if (interfaceC20901816k12 != null && (c20899316jcA0 = interfaceC20901816k12.a0()) != null) {
                    c20899316jcA0.LJ("linkmic/invite/", C20941216qN.LIZIZ(params), C20867316eS.LIZ(j));
                }
                C20946116rA c20946116rA2 = pkLinkBizDataContext.C;
                if (c20946116rA2 != null) {
                    c20946116rA2.LIZ = iLinkInviteResult.getSupportMultiInvite();
                }
                C20941016qL c20941016qL = pkLinkBizDataContext.D;
                if (c20941016qL != null) {
                    c20941016qL.LIZIZ = iLinkInviteResult.getSupportMultiInvite();
                }
                InterfaceC20938316pu interfaceC20938316puAl1 = C20940316qE.al1(pkLinkBizDataContext);
                if (interfaceC20938316puAl1 != null && interfaceC20938316puAl1.Q1() == 1) {
                    C20940316qE c20940316qE2 = pkLinkBizDataContext;
                    C20946116rA c20946116rA3 = c20940316qE2.C;
                    if (c20946116rA3 != null) {
                        c20946116rA3.LIZJ++;
                    }
                    C20941016qL c20941016qL2 = c20940316qE2.D;
                    if (c20941016qL2 != null) {
                        c20941016qL2.LIZIZ(params);
                    }
                }
                IRoom iRoom = params.LJII;
                if (iRoom != null && (owner = iRoom.getOwner()) != null && (interfaceC20941316qO2 = pkLinkBizDataContext.i) != null) {
                    interfaceC20941316qO2.LJIIJ(new C20870816f1(owner, params.LJIJ));
                }
                if (params.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pk inviteMultiAnchor success ");
                    sb.append(params);
                    C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
                    return;
                }
                if (abstractC20957716t2 != null) {
                    AbstractC20956016sl abstractC20956016sl = abstractC20957716t2.LIZ;
                    if (abstractC20956016sl != null && abstractC20956016sl.LIZLLL == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long jLIZ = 0;
                    if (z) {
                        if (abstractC20957716t2.LIZIZ.LIZLLL == 1) {
                            C20940316qE c20940316qE3 = pkLinkBizDataContext;
                            c20940316qE3.f4327m = true;
                            c20940316qE3.F.setValue(C20947916rS.LIZIZ);
                            C20940316qE c20940316qE4 = pkLinkBizDataContext;
                            c20940316qE4.j = c20940316qE4.dx();
                            C20940316qE c20940316qE5 = pkLinkBizDataContext;
                            if (iLinkInviteResult != null) {
                                inviteeWithAudience = iLinkInviteResult.getInviteeWithAudience();
                            } else {
                                inviteeWithAudience = false;
                            }
                            c20940316qE5.B = inviteeWithAudience;
                            pkLinkBizDataContext.s = iLinkInviteResult.getChannelId();
                            pkLinkBizDataContext.w = iLinkInviteResult.getMultiLiveCoreInfo();
                            pkLinkBizDataContext.x = iLinkInviteResult.getMultiRtcInfo();
                            C20940316qE c20940316qE6 = pkLinkBizDataContext;
                            String rtcExtInfo = iLinkInviteResult.getRtcExtInfo();
                            if (rtcExtInfo == null) {
                                rtcExtInfo = "";
                            }
                            c20940316qE6.l = rtcExtInfo;
                            C20940316qE c20940316qE7 = pkLinkBizDataContext;
                            String linkMicIdStr = iLinkInviteResult.getLinkMicIdStr();
                            if (linkMicIdStr == null) {
                                linkMicIdStr = "";
                            }
                            c20940316qE7.getClass();
                            c20940316qE7.f4328t = linkMicIdStr;
                            C21000516zw c21000516zw = C21000516zw.LIZ;
                            c21000516zw.getClass();
                            if (((Boolean) C21000516zw.LIZLLL.getValue(c21000516zw, C21000516zw.LIZIZ[1])).booleanValue() && (multiRtcInfo = iLinkInviteResult.getMultiRtcInfo()) != null && (multiAnchorLinkMicRtcInfo = multiRtcInfo.getMultiAnchorLinkMicRtcInfo()) != null && (rtcInfoMap = multiAnchorLinkMicRtcInfo.getRtcInfoMap()) != null && (str = rtcInfoMap.get(2L)) != null) {
                                pkLinkBizDataContext.l = str;
                            }
                            IMultiChannelInfo multiChannelInfo2 = iLinkInviteResult.getMultiChannelInfo();
                            if (multiChannelInfo2 != null && multiChannelInfo2.getUseMultiChannel() && (multiChannelInfo = iLinkInviteResult.getMultiChannelInfo()) != null && (channelMap = multiChannelInfo.getChannelMap()) != null) {
                                IRoom room = pkLinkBizDataContext.getRoom();
                                if (room != null) {
                                    jLIZ = room.getId();
                                }
                                String str2 = channelMap.get(Long.valueOf(jLIZ));
                                if (str2 != null) {
                                    pkLinkBizDataContext.l = str2;
                                }
                            }
                            C20924616nh c20924616nhCl1 = C20940316qE.cl1(pkLinkBizDataContext);
                            if (c20924616nhCl1 != null) {
                                c20924616nhCl1.h = true;
                            }
                            C20924616nh c20924616nhCl12 = C20940316qE.cl1(pkLinkBizDataContext);
                            if (c20924616nhCl12 != null) {
                                c20924616nhCl12.i = true;
                            }
                            IPreRtcInfo preRtcInfo = iLinkInviteResult.getPreRtcInfo();
                            if (preRtcInfo != null && (preRtcUserInfo = preRtcInfo.getPreRtcUserInfo()) != null) {
                                C20940316qE c20940316qE8 = pkLinkBizDataContext;
                                if (preRtcUserInfo.size() == 2 && C21000716zy.LIZ.LJIILL()) {
                                    Iterator it = CollectionsKt___CollectionsKt.toSet(preRtcUserInfo.keySet()).iterator();
                                    while (it.hasNext()) {
                                        long jLongValue = ((Number) it.next()).longValue();
                                        IRoom room2 = c20940316qE8.getRoom();
                                        if (room2 == null || jLongValue != room2.getId()) {
                                            IPreRTCLinkUserInfo iPreRTCLinkUserInfo = preRtcUserInfo.get(Long.valueOf(jLongValue));
                                            if (iPreRTCLinkUserInfo == null || (linkmicIdStr = iPreRTCLinkUserInfo.getLinkmicIdStr()) == null) {
                                                linkmicIdStr = "";
                                            }
                                            c20940316qE8.u = linkmicIdStr;
                                        }
                                    }
                                }
                            }
                            InterfaceC1616790s4A<C20931816or> interfaceC1616790s4AGl1 = pkLinkBizDataContext.gl1();
                            InterfaceC20862416df interfaceC20862416df = pkLinkBizDataContext.k;
                            if (interfaceC20862416df != null) {
                                liveVideoClientFactory = interfaceC20862416df.getLiveVideoClientFactory();
                            }
                            interfaceC1616790s4AGl1.LIZ(new C20931816or(true, true, liveVideoClientFactory));
                            C20940316qE c20940316qE9 = pkLinkBizDataContext;
                            ((InterfaceC1616790s4A) c20940316qE9.L.LIZ(c20940316qE9, C20940316qE.U[4])).LIZ(new C20944916qy(params.LJII, iLinkInviteResult, params.LIZLLL, params));
                            return;
                        }
                    } else if (abstractC20957716t2 == null) {
                        return;
                    }
                    AbstractC20956016sl abstractC20956016sl2 = abstractC20957716t2.LIZ;
                    if (abstractC20956016sl2 != null && abstractC20956016sl2.LIZLLL == 1 && abstractC20957716t2.LIZIZ.LIZLLL == 1 && (interfaceC20941316qO = pkLinkBizDataContext.i) != null && (listLLILII = interfaceC20941316qO.LLILII()) != null && listLLILII.size() == 2 && (c20946116rA = (c20940316qE = pkLinkBizDataContext).C) != null && !c20946116rA.LJ) {
                        c20946116rA.LIZIZ = false;
                        InterfaceC20941316qO interfaceC20941316qO3 = c20940316qE.i;
                        if (interfaceC20941316qO3 != null && (listLLILII2 = interfaceC20941316qO3.LLILII()) != null && (iBaseUser = listLLILII2.get(0)) != null) {
                            jLIZ = C0AYN.LIZ(iBaseUser);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onInviteSuccess stopForwardStreamToRoom ");
                        sb2.append(jLIZ);
                        C21223317um.LJ("ttlive_pk", StringBuilderCache.release(sb2), null);
                        InterfaceC20862716di interfaceC20862716diBl1 = C20940316qE.bl1(pkLinkBizDataContext);
                        if (interfaceC20862716diBl1 != null && (c20991216yRLJLJLJ = interfaceC20862716diBl1.LJLJLJ()) != null) {
                            C20940316qE c20940316qE10 = pkLinkBizDataContext;
                            c20991216yRLJLJLJ.LLJJJIL(jLIZ, "pkMultiInviteSuccess");
                            RevLinkMultiChannelDataContext revLinkMultiChannelDataContextEl1 = C20940316qE.el1(c20940316qE10);
                            if (revLinkMultiChannelDataContextEl1 != null) {
                                revLinkMultiChannelDataContextEl1.Zk1(jLIZ, c20991216yRLJLJLJ.LJJ().isEmpty());
                            }
                        }
                    }
                }
            }
        };
        this.T = r3;
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(pkLinkBizDataContext, 46)), compositeDisposable);
        if (roomContext != null) {
            zQv = roomContext.Qv();
        } else {
            zQv = false;
        }
        this.r = zQv;
        if (interfaceC20920216mzLJZ != 0 && (c20961716tgLi1 = interfaceC20920216mzLJZ.li1()) != null) {
            this.g = c20961716tgLi1;
            interfaceC20920216mzLJZ.gx0(C20891516iM.LIZ(), r3);
            this.h = c20961716tgLi1.LIZLLL;
        }
    }
}
