package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS345S0200000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.revenuelink.connect.ConnectAutoRejectType;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.MultiLinkConfigManager;
import com.bytedance.android.live.revlink.impl.multianchor.scope.MultiLinkAnchorControlScope;
import com.bytedance.android.live.revlink.impl.multianchor.widget.MultiLinkAnchorControlService$loadSceneMergeCompactComponent$2;
import com.bytedance.android.live.revlink.impl.multianchor.widget.MultiLinkAnchorControlService$loadSceneMergeCompactComponent$3;
import com.bytedance.android.live.revlink.impl.multianchor.widget.MultiLinkAnchorControlService$loadSceneMergeCompactComponent$4;
import com.bytedance.android.live.revlink.impl.multianchor.widget.MultiLinkAnchorControlService$loadSceneMergeCompactComponent$controlServicePair$1;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchManager;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessage;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.IListUserLinkmicContent;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20925116nm extends AbstractC20995816zB implements InterfaceC20957316sy, InterfaceC20907116ks, InterfaceC20944316qs {
    public PkAutoMatchManager A;
    public C20926116nw B;
    public C20934616pJ C;
    public C20942616qb D;
    public final InterfaceC20862416df a;
    public final RevLinkInfraAnchorScope b;
    public final Function0<RevLinkStreamInteractScope> c;
    public final InterfaceC20986116xc d;
    public InterfaceC20961816th e;
    public final CompositeDisposable f;
    public IRoom g;
    public InterfaceC20941316qO h;
    public C20869716eq i;
    public AnchorRtcConnectManager j;
    public C20937516pm k;
    public InterfaceC20948216rV l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<AbstractC20947716rQ> f4322m;
    public final Lazy n;
    public MultiLinkConfigManager o;
    public C20866716eM p;
    public C20925716ns q;
    public final C20943216qh r;
    public InterfaceC20925216nn s;

    /* renamed from: t, reason: collision with root package name */
    public C20941916qU f4323t;
    public C20941616qR u;
    public C20876516fw v;
    public C20906116ki w;
    public final InterfaceC20920216mz x;
    public MultiLinkAnchorControlScope y;
    public final Lazy z;

    @Override // X.AbstractC20995816zB, X.AbstractC670800QCt, X.C0QCL, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC20907116ks
    public final MultiLinkConfigManager H9() {
        return this.o;
    }

    @Override // X.InterfaceC20944316qs
    public final Function0<RevLinkStreamInteractScope> Hk1() {
        return this.c;
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO LJJLJLI() {
        return this.h;
    }

    @Override // X.InterfaceC20907116ks, X.InterfaceC20944316qs
    public final C20906116ki LJLLLL() {
        return this.w;
    }

    @Override // X.InterfaceC20944316qs
    public final C20941616qR Lp0() {
        return this.u;
    }

    @Override // X.InterfaceC20944316qs
    public final C20937516pm PY() {
        return this.k;
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20948216rV TA0() {
        return this.l;
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO Xv() {
        return this.h;
    }

    @Override // X.InterfaceC20944316qs
    public final C20876516fw aR() {
        return this.v;
    }

    @Override // X.InterfaceC20944316qs
    public final C20942616qb j81() {
        return this.D;
    }

    @Override // X.InterfaceC20944316qs
    public final AnchorRtcConnectManager kp0() {
        return this.j;
    }

    @Override // X.InterfaceC20944316qs
    public final C20943216qh sn() {
        return this.r;
    }

    @Override // X.InterfaceC20944316qs
    /* renamed from: zf */
    public final MutableLiveData<AbstractC20947716rQ> mo23zf() {
        return this.f4322m;
    }

    @Override // X.InterfaceC20907116ks
    public final String G9() {
        return this.r.LIZLLL;
    }

    @Override // X.InterfaceC20907116ks
    public final String LLILII() {
        return I9().LIZIZ;
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20888916hw LLJJIJIL() {
        return C20868816eh.LIZ();
    }

    @Override // X.InterfaceC20907116ks
    public final String LLLFF() {
        return I9().LIZ;
    }

    @Override // X.InterfaceC20907116ks
    public final int getInviteType() {
        return Bf().LIZIZ;
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20896516jA getLinkInternalDataSet() {
        return C20868716eg.LIZ();
    }

    @Override // X.InterfaceC20907116ks
    public final int getMatchType() {
        return Bf().LIZ;
    }

    @Override // X.InterfaceC20907116ks
    public final InterfaceC20961816th B9() {
        InterfaceC20961816th interfaceC20961816th = this.e;
        if (interfaceC20961816th == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinkManager");
            return null;
        }
        return interfaceC20961816th;
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20897816jN DN0() {
        return (InterfaceC20897816jN) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20897816jN.class));
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20961816th Ej() {
        InterfaceC20961816th interfaceC20961816th = this.e;
        if (interfaceC20961816th == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinkManager");
            return null;
        }
        return interfaceC20961816th;
    }

    @Override // X.InterfaceC20907116ks
    public final C20981216wp F9() {
        return (C20981216wp) this.z.getValue();
    }

    @Override // X.InterfaceC20944316qs
    public final UnexpectedFrameMonitor T00() {
        C20876516fw c20876516fw = this.v;
        if (c20876516fw != null) {
            return c20876516fw.n;
        }
        return null;
    }

    @Override // X.InterfaceC20944316qs
    public final IRoom getMRoom() {
        IRoom iRoom = this.g;
        if (iRoom != null) {
            return iRoom;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoom");
        return null;
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20920216mz h71() {
        InterfaceC20901816k1 interfaceC20901816k1Th = th();
        if (interfaceC20901816k1Th != null) {
            return interfaceC20901816k1Th.LJZ();
        }
        return null;
    }

    public final InterfaceC20901816k1 th() {
        return (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class));
    }

    public final InterfaceC20887716hk uh() {
        InterfaceC20901816k1 interfaceC20901816k1Th = th();
        if (interfaceC20901816k1Th != null) {
            return interfaceC20901816k1Th.O();
        }
        return null;
    }

    @Override // X.InterfaceC20944316qs
    public final boolean dx() {
        C210137174y c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
        if (c210137174yNj == null || c210137174yNj.LJIILLIIL() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20907116ks
    public final C20925616nr I9() {
        String value;
        InterfaceC20893416if interfaceC20893416ifLLLLLLZZ;
        InterfaceC1162204Zt<String> interfaceC1162204ZtLLILII;
        InterfaceC20901816k1 interfaceC20901816k1Th = th();
        if (interfaceC20901816k1Th != null && interfaceC20901816k1Th.LLLLLLZZ() != null) {
            String str = this.r.LJFF;
            InterfaceC20901816k1 interfaceC20901816k1Th2 = th();
            if (interfaceC20901816k1Th2 == null || (interfaceC20893416ifLLLLLLZZ = interfaceC20901816k1Th2.LLLLLLZZ()) == null || (interfaceC1162204ZtLLILII = interfaceC20893416ifLLLLLLZZ.LLILII()) == null || (value = interfaceC1162204ZtLLILII.getValue()) == null) {
                value = "";
            }
            return new C20925616nr(str, value);
        }
        C20943216qh c20943216qh = this.r;
        return new C20925616nr(c20943216qh.LJFF, c20943216qh.LJII);
    }

    @Override // X.InterfaceC20872216fF
    public final InterfaceC20941316qO getLinkUserCenter() {
        InterfaceC20941316qO interfaceC20941316qO = this.h;
        if (interfaceC20941316qO == null) {
            return new AnchorLinkUserCenterV2(C20868716eg.LIZ(), (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class)), (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class)), (InterfaceC1641590siA) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class)));
        }
        return interfaceC20941316qO;
    }

    @Override // X.InterfaceC20907116ks
    public final String nb() {
        List<IAnchorLinkUser> onlineUserList;
        Object next;
        IBaseUser user;
        InterfaceC20941316qO interfaceC20941316qO = this.h;
        if (interfaceC20941316qO == null || (onlineUserList = interfaceC20941316qO.getOnlineUserList()) == null) {
            return null;
        }
        Iterator<T> it = onlineUserList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (C267190ASk.LIZ((IAnchorLinkUser) next) == IListUserLinkmicContent.IAnchorAuthRole.AnchorAuthRoleOrganizer.ordinal()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IPkLinkUserInfo iPkLinkUserInfo = (IPkLinkUserInfo) next;
        if (iPkLinkUserInfo == null || (user = iPkLinkUserInfo.getUser()) == null) {
            return null;
        }
        return C1639270seQ.LIZ(user);
    }

    @Override // X.InterfaceC20944316qs
    public final C20955016sb r50() {
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ;
        C20902716kA c20902716kAM1;
        MultiLinkAnchorControlScope scope = this.y;
        if (scope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scope");
            scope = null;
        }
        Intrinsics.checkNotNullParameter(scope, "scope");
        ScopeManager.LIZ.getClass();
        C20955016sb c20955016sb = (C20955016sb) ScopeManager.LJFF(scope, C20955016sb.class);
        if (c20955016sb == null && (interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ()) != null && (c20902716kAM1 = interfaceC20901816k1LJIIJ.M1()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("error_msg", "linkDialogService null");
            c20902716kAM1.LIZJ("ensure_not_reach_here", linkedHashMap);
        }
        return c20955016sb;
    }

    @Override // X.InterfaceC20907116ks
    public final C961270b0s Bf() {
        int iLIZLLL;
        C20893516ig c20893516igU2;
        InterfaceC20901816k1 interfaceC20901816k1Th = th();
        C20893516ig c20893516igU22 = null;
        if (interfaceC20901816k1Th != null && interfaceC20901816k1Th.LLLLLLZZ() != null) {
            InterfaceC20901816k1 interfaceC20901816k1Th2 = th();
            if (interfaceC20901816k1Th2 != null) {
                c20893516igU22 = interfaceC20901816k1Th2.u2();
            }
            int iLIZIZ = 0;
            if (c20893516igU22 != null) {
                iLIZLLL = c20893516igU22.LIZLLL();
            } else {
                iLIZLLL = 0;
            }
            InterfaceC20901816k1 interfaceC20901816k1Th3 = th();
            if (interfaceC20901816k1Th3 != null && (c20893516igU2 = interfaceC20901816k1Th3.u2()) != null) {
                iLIZIZ = c20893516igU2.LIZIZ();
            }
            return new C961270b0s(iLIZLLL, iLIZIZ);
        }
        C20943216qh c20943216qh = this.r;
        return new C961270b0s(c20943216qh.LIZJ, c20943216qh.LJI);
    }

    @Override // X.InterfaceC20907116ks
    public final Pair<Integer, Integer> LJIILJJIL() {
        Pair<Integer, Integer> value;
        NextLiveData<Pair<Integer, Integer>> nextLiveDataI40;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ == null || (nextLiveDataI40 = interfaceC20896516jALIZ.i40()) == null || (value = nextLiveDataI40.getValue()) == null) {
            value = TuplesKt.to(0, 0);
        }
        if (value.getFirst().intValue() > 0 && value.getSecond().intValue() > 0) {
            return value;
        }
        return new Pair<>(Integer.valueOf(C1621630sBy.LJJI()), Integer.valueOf((C1621630sBy.LJIL() - C1621630sBy.LJJII()) - 52));
    }

    @Override // X.C0QCL, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        MutableLiveData mutableLiveDataCg;
        MutableLiveData<ILinkMicBattlePrecisionMatchMessage> mutableLiveData;
        InterfaceC20920216mz interfaceC20920216mz = this.x;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(7, this);
            interfaceC20920216mz.tG0(2, this);
            C20942616qb c20942616qb = this.D;
            if (c20942616qb != null) {
                interfaceC20920216mz.li1().LJIIJJI(c20942616qb);
            }
        }
        C20955016sb c20955016sbR50 = r50();
        if (c20955016sbR50 != null) {
            c20955016sbR50.LIZ();
        }
        super.onDestroy();
        C20926116nw c20926116nw = this.B;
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
        PkAutoMatchManager pkAutoMatchManager = this.A;
        if (pkAutoMatchManager != null) {
            pkAutoMatchManager.LJIIL();
        }
        C20934616pJ c20934616pJ = this.C;
        if (c20934616pJ != null) {
            c20934616pJ.LIZ();
        }
        PkAutoMatchManager pkAutoMatchManager2 = this.A;
        if (pkAutoMatchManager2 != null) {
            pkAutoMatchManager2.LJIIL();
        }
        UnexpectedFrameMonitor unexpectedFrameMonitorT00 = T00();
        if (unexpectedFrameMonitorT00 != null) {
            InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
            if (interfaceC20920216mzLIZ != null && (mutableLiveDataCg = interfaceC20920216mzLIZ.Cg()) != null) {
                mutableLiveDataCg.removeObserver(unexpectedFrameMonitorT00.n);
            }
            unexpectedFrameMonitorT00.g.dispose();
        }
        AnchorRtcConnectManager anchorRtcConnectManager = this.j;
        if (anchorRtcConnectManager != null) {
            anchorRtcConnectManager.LJIILLIIL("detach", false);
            anchorRtcConnectManager.LJFF.dispose();
        }
        MultiLinkConfigManager multiLinkConfigManager = this.o;
        MultiLinkAnchorControlScope scope = null;
        if (multiLinkConfigManager != null) {
            multiLinkConfigManager.LJ = null;
            multiLinkConfigManager.LIZJ.clear();
        }
        C20869716eq c20869716eq = this.i;
        if (c20869716eq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c20869716eq = null;
        }
        c20869716eq.a = null;
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.reset("MultiLinkAnchorControlWidget onDestroy");
        }
        this.f.clear();
        C20866716eM c20866716eM = this.p;
        if (c20866716eM != null) {
            c20866716eM.LIZLLL.dispose();
        }
        C20925716ns c20925716ns = this.q;
        if (c20925716ns != null) {
            InterfaceC20941316qO interfaceC20941316qOLIZ = c20925716ns.LIZ();
            if (interfaceC20941316qOLIZ != null) {
                interfaceC20941316qOLIZ.LJII(c20925716ns.LIZJ);
            }
            Disposable disposable = c20925716ns.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        MultiLinkAnchorControlScope multiLinkAnchorControlScope = this.y;
        if (multiLinkAnchorControlScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scope");
        } else {
            scope = multiLinkAnchorControlScope;
        }
        Intrinsics.checkNotNullParameter(scope, "scope");
        C21234017wV.LIZJ(scope);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IRoom iRoomK6;
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LIZ;
        Boolean boolValueOf;
        InterfaceC20903016kD interfaceC20903016kDLIZIZ;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        InterfaceC20941316qO interfaceC20941316qOLIZ;
        NextLiveData<C20881216gh> nextLiveDataSk1;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        NextLiveData<Boolean> nextLiveDataQy0;
        Observable observableLIZ2;
        Disposable disposableSubscribe2;
        InterfaceC20938716py liveVideoClientFactory;
        C20902916kC c20902916kCN;
        C20902916kC c20902916kCN2;
        C20875916fq c20875916fqJ2;
        InterfaceC1702406ep<AnchorLinkUserCenterV2> interfaceC1702406epAl1;
        C20961716tg c20961716tgLi1;
        super.onCreate();
        C20941816qT c20941816qT = null;
        C21223317um.LIZJ(4, "ttlive_anchor_link", "MultiLinkAnchorControlWidget onCreate", null);
        this.D = new C20942616qb(th());
        this.w = new C20906116ki(th(), null, 0, false, null, false, false, false, false, false, false, 0, null, null, null, null, null, null, 0L, null, 2097150);
        this.o = new MultiLinkConfigManager(th(), (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class)));
        InterfaceC1636430sZq interfaceC1636430sZq = (InterfaceC1636430sZq) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1636450sZs.class));
        if (interfaceC1636430sZq == null || (iRoomK6 = interfaceC1636430sZq.k6()) == null) {
            iRoomK6 = (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class));
        }
        Intrinsics.checkNotNullParameter(iRoomK6, "<set-?>");
        this.g = iRoomK6;
        this.p = new C20866716eM(C20868716eg.LIZ(), (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class)), th());
        this.q = new C20925716ns((InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class)));
        InterfaceC20920216mz interfaceC20920216mz = this.x;
        if (interfaceC20920216mz != null && (c20961716tgLi1 = interfaceC20920216mz.li1()) != null) {
            this.e = c20961716tgLi1;
            interfaceC20920216mz.gx0(7, this);
            interfaceC20920216mz.gx0(2, this);
            if (C20864816e3.LIZ()) {
                interfaceC20920216mz.gx0(1, this);
            }
            C20942616qb c20942616qb = this.D;
            if (c20942616qb != null) {
                c20961716tgLi1.LJIIIZ(c20942616qb);
            }
        }
        InterfaceC20901816k1 interfaceC20901816k1Th = th();
        if (interfaceC20901816k1Th == null || (c20875916fqJ2 = interfaceC20901816k1Th.j2()) == null || (interfaceC1702406epAl1 = c20875916fqJ2.al1()) == null || (anchorLinkUserCenterV2LIZ = interfaceC1702406epAl1.getValue()) == null) {
            anchorLinkUserCenterV2LIZ = C20872016fD.LIZ();
        }
        this.h = anchorLinkUserCenterV2LIZ;
        C20869716eq c20869716eq = new C20869716eq(th(), getMRoom());
        this.i = c20869716eq;
        c20869716eq.a = this;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("composite opt=");
        InterfaceC20901816k1 interfaceC20901816k1 = c20869716eq.b;
        if (interfaceC20901816k1 != null && (c20902916kCN2 = interfaceC20901816k1.n()) != null) {
            boolValueOf = Boolean.valueOf(c20902916kCN2.LIZJ());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" config=");
        InterfaceC20901816k1 interfaceC20901816k12 = c20869716eq.b;
        if (interfaceC20901816k12 != null && (c20902916kCN = interfaceC20901816k12.n()) != null) {
            interfaceC20903016kDLIZIZ = c20902916kCN.LIZIZ();
        } else {
            interfaceC20903016kDLIZIZ = null;
        }
        sb.append(interfaceC20903016kDLIZIZ);
        C21223317um.LJ("ttlive_anchor_link", StringBuilderCache.release(sb), null);
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 197));
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        C20871916fC.LIZ(C20876016fr.d);
        C20974516vk.LIZ(c1627510sLS, "MultiLinkControlContext", th());
        ((C20876016fr) pairLIZ.getFirst()).al1(getMRoom().getId());
        ((C20876016fr) pairLIZ.getFirst()).Zk1().LIZLLL(this);
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.f);
        this.v = (C20876516fw) pairLIZ.getFirst();
        if (C20940616qH.LJFF()) {
            Pair pairLIZ2 = C183P.LIZ(new AObjectS521S0100000_43(this, 198));
            C20974516vk.LIZ((C1627510sLS) pairLIZ2.getFirst(), Reflection.getOrCreateKotlinClass(C20937516pm.class), th());
            DisposableKt.bind((Disposable) pairLIZ2.getSecond(), this.f);
            this.k = (C20937516pm) pairLIZ2.getFirst();
            InterfaceC20862416df interfaceC20862416df = this.a;
            if (interfaceC20862416df != null) {
                liveVideoClientFactory = interfaceC20862416df.getLiveVideoClientFactory();
            } else {
                liveVideoClientFactory = null;
            }
            AnchorRtcConnectManager anchorRtcConnectManager = new AnchorRtcConnectManager(liveVideoClientFactory, (C20937516pm) pairLIZ2.getFirst());
            this.j = anchorRtcConnectManager;
            anchorRtcConnectManager.LIZ();
        }
        InterfaceC20901816k1 interfaceC20901816k1Th2 = th();
        if (interfaceC20901816k1Th2 != null) {
            InterfaceC20901816k1 interfaceC20901816k1Th3 = th();
            if (interfaceC20901816k1Th3 != null) {
                if (C20864816e3.LIZ()) {
                    C20941916qU c20941916qU = new C20941916qU(C20868716eg.LIZ(), interfaceC20901816k1Th3, this);
                    this.f4323t = c20941916qU;
                    c20941816qT = c20941916qU;
                } else {
                    c20941816qT = new C20941816qT(interfaceC20901816k1Th3, this);
                }
            }
            this.s = c20941816qT;
            if (C20864816e3.LIZ()) {
                Pair pairLIZ3 = C183P.LIZ(new AObjectS345S0200000_43(this, interfaceC20901816k1Th2, 35));
                C20974516vk.LIZ((C1627510sLS) pairLIZ3.getFirst(), "IPKLinkDataService", interfaceC20901816k1Th2);
                C20974516vk.LIZ((C1627510sLS) pairLIZ3.getFirst(), "IPKLinkBizDataService", interfaceC20901816k1Th2);
                DisposableKt.bind((Disposable) pairLIZ3.getSecond(), this.f);
                Pair pairLIZ4 = C183P.LIZ(MultiLinkAnchorControlService$loadSceneMergeCompactComponent$controlServicePair$1.INSTANCE);
                C0POP c0pop = (C0POP) pairLIZ4.getFirst();
                ((InterfaceC1702506eq) c0pop.b.LIZ(c0pop, C0POP.c[0])).LIZLLL(pairLIZ3.getFirst());
                C183Q.LIZ("IPKControlService", (C1627510sLS) pairLIZ4.getFirst());
                DisposableKt.bind((Disposable) pairLIZ4.getSecond(), this.f);
                C20986016xb c20986016xb = new C20986016xb(this.d);
                this.B = new C20926116nw(C20868716eg.LIZ(), (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class)), (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class)), (InterfaceC1641590siA) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class)), (InterfaceC20897816jN) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20897816jN.class)), new MultiLinkAnchorControlService$loadSceneMergeCompactComponent$2(c20986016xb));
                this.A = new PkAutoMatchManager(c20986016xb, C20868716eg.LIZ(), (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class)), th(), (InterfaceC1641590siA) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class)));
                this.C = new C20934616pJ((InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class)), (InterfaceC1641590siA) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class)), C20868716eg.LIZ(), (InterfaceC1644100smD) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1644100smD.class)), (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class)), new MultiLinkAnchorControlService$loadSceneMergeCompactComponent$3(c20986016xb), new MultiLinkAnchorControlService$loadSceneMergeCompactComponent$4(c20986016xb));
            }
        }
        InterfaceC20941316qO linkUserCenter = this.h;
        Intrinsics.checkNotNull(linkUserCenter);
        Intrinsics.checkNotNullParameter(linkUserCenter, "linkUserCenter");
        ScopeManager.LIZ.getClass();
        MultiLinkAnchorControlScope.__ScopeImpl __scopeimpl = new MultiLinkAnchorControlScope.__ScopeImpl(ScopeManager.LJ);
        __scopeimpl.setContext(this.context);
        __scopeimpl.setLifeCycle(this);
        __scopeimpl.setLinkUserCenter(linkUserCenter);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
        this.y = __scopeimpl;
        ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).syncMultiAnchorList();
        MultiLinkConfigManager multiLinkConfigManager = this.o;
        if (multiLinkConfigManager != null) {
            multiLinkConfigManager.LIZ((InterfaceC1641590siA) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class)), this);
        }
        C20866716eM c20866716eM = this.p;
        if (c20866716eM != null) {
            InterfaceC20896516jA interfaceC20896516jA = c20866716eM.LIZ;
            if (interfaceC20896516jA != null && (nextLiveDataQy0 = interfaceC20896516jA.qy0()) != null && (observableLIZ2 = C1614380s0H.LIZ(nextLiveDataQy0)) != null && (disposableSubscribe2 = observableLIZ2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c20866716eM, 369), 690))) != null) {
                c20866716eM.LIZLLL.add(disposableSubscribe2);
            }
            InterfaceC20896516jA interfaceC20896516jA2 = c20866716eM.LIZ;
            if (interfaceC20896516jA2 != null && (nextLiveDataSk1 = interfaceC20896516jA2.sk1()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataSk1)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c20866716eM, 370), 691))) != null) {
                c20866716eM.LIZLLL.add(disposableSubscribe);
            }
        }
        C20925716ns c20925716ns = this.q;
        if (c20925716ns != null && (interfaceC20941316qOLIZ = c20925716ns.LIZ()) != null) {
            interfaceC20941316qOLIZ.LJIJ(c20925716ns.LIZJ);
        }
        UnexpectedFrameMonitor unexpectedFrameMonitorT00 = T00();
        if (unexpectedFrameMonitorT00 != null) {
            unexpectedFrameMonitorT00.LIZIZ();
        }
        InterfaceC20901816k1 interfaceC20901816k1Th4 = th();
        if (interfaceC20901816k1Th4 != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k1Th4.LJJZZIII()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) != null) {
            LiveTracingMonitorKt.EventModule eventModule = LiveTracingMonitorKt.EventModule.MULTI_LINKER;
            final InterfaceC20901816k1 interfaceC20901816k13 = (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class));
            c20991216yRLJLJLJ.LJJJLIIL(eventModule, new InterfaceC20949716rk(interfaceC20901816k13) { // from class: X.16p2
                public final InterfaceC20901816k1 LIZ;

                @Override // X.InterfaceC20949716rk
                public final void LIZ(String sdkApiName, JSONObject extra) {
                    Intrinsics.checkNotNullParameter(sdkApiName, "sdkApiName");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                }

                {
                    this.LIZ = interfaceC20901816k13;
                }

                /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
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
                        r2 = 1
                        r1 = 0
                        if (r10 == 0) goto L56
                        int r0 = r7.length()
                        if (r0 <= 0) goto L54
                        X.16k1 r0 = r5.LIZ
                        if (r0 == 0) goto L52
                        X.16di r0 = r0.LJJZZIII()
                        if (r0 == 0) goto L52
                        X.16yR r0 = r0.LJLJLJ()
                        if (r0 == 0) goto L52
                        java.lang.String r0 = r0.LLJJJJ()
                    L32:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
                        if (r0 != 0) goto L54
                        X.16k1 r0 = r5.LIZ
                        if (r0 == 0) goto L46
                        X.16kG r0 = r0.LLLIIII()
                        if (r0 == 0) goto L46
                        java.lang.String r1 = r0.LIZJ()
                    L46:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
                        if (r0 != 0) goto L54
                    L4c:
                        java.lang.String r0 = "interact_has_guest"
                        r9.put(r0, r2)
                        return
                    L52:
                        r0 = r1
                        goto L32
                    L54:
                        r2 = 0
                        goto L4c
                    L56:
                        java.lang.String r0 = "first_remote_video_frame_render"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                        if (r0 == 0) goto L95
                        X.16k1 r0 = r5.LIZ
                        if (r0 == 0) goto L95
                        X.16fw r0 = r0.d1()
                        if (r0 == 0) goto L95
                        X.16qZ r1 = r0.f4302m
                        if (r1 == 0) goto L95
                        java.util.HashMap r0 = new java.util.HashMap
                        r0.<init>()
                        java.util.Map r4 = r1.LIZIZ(r7, r0)
                        java.util.Set r0 = r4.keySet()
                        java.util.Iterator r3 = r0.iterator()
                    L7d:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto L95
                        java.lang.Object r1 = r3.next()
                        java.lang.String r1 = (java.lang.String) r1
                        java.lang.Object r0 = r4.get(r1)
                        java.lang.String r0 = java.lang.String.valueOf(r0)
                        r9.put(r1, r0)
                        goto L7d
                    L95:
                        X.16k1 r0 = r5.LIZ
                        if (r0 == 0) goto Lbf
                        X.16pu r0 = r0.LLILIL()
                        if (r0 == 0) goto Lbf
                        boolean r0 = r0.T1()
                        if (r0 != r2) goto Lbf
                        X.16k1 r0 = r5.LIZ
                        boolean r1 = X.C20940616qH.LIZ(r0)
                        java.lang.String r0 = "is_first_frame_optimize"
                        r9.put(r0, r1)
                        X.16k1 r0 = r5.LIZ
                        if (r0 == 0) goto Lc0
                        X.16pm r0 = r0.LLLLLZ()
                        if (r0 == 0) goto Lc0
                    Lba:
                        java.lang.String r0 = "is_new_multi_channel_data"
                        r9.put(r0, r2)
                    Lbf:
                        return
                    Lc0:
                        r2 = 0
                        goto Lba
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20932916p2.LIZIZ(java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject, boolean):void");
                }
            });
        }
        InterfaceC20920216mz interfaceC20920216mzH71 = h71();
        if (interfaceC20920216mzH71 != null) {
            final InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
            final InterfaceC20901816k1 interfaceC20901816k14 = (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class));
            interfaceC20920216mzH71.zO(7, new InterfaceC20960816tX(interfaceC20896516jALIZ, interfaceC20901816k14) { // from class: X.16rd
                public final InterfaceC20896516jA LIZ;
                public final InterfaceC20901816k1 LIZIZ;

                {
                    this.LIZ = interfaceC20896516jALIZ;
                    this.LIZIZ = interfaceC20901816k14;
                }

                public final void LIZIZ(ConnectAutoRejectType connectAutoRejectType, ILinkerMessage iLinkerMessage) {
                    InterfaceC20952416sB interfaceC20952416sBLJLILLLLZI;
                    C20899316jc c20899316jcA0;
                    InterfaceC20901816k1 interfaceC20901816k15 = this.LIZIZ;
                    if (interfaceC20901816k15 != null && (c20899316jcA0 = interfaceC20901816k15.a0()) != null) {
                        int iOrdinal = connectAutoRejectType.ordinal();
                        String strName = connectAutoRejectType.name();
                        Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
                        C20899316jc.LJI(c20899316jcA0, "connect_auto_reject_invite", iOrdinal, strName, (int) iLinkerMessage.getScene(), 0, null, null, null, ReportExperiment.MASK_REPORT);
                    }
                    InterfaceC20901816k1 interfaceC20901816k16 = this.LIZIZ;
                    if (interfaceC20901816k16 != null && (interfaceC20952416sBLJLILLLLZI = interfaceC20901816k16.LJLILLLLZI()) != null) {
                        interfaceC20952416sBLJLILLLLZI.LIZ(connectAutoRejectType, iLinkerMessage);
                    }
                }

                @Override // X.InterfaceC20960816tX
                public final int LIZ(ILinkerMessage _linkerMessage, AbstractC20956016sl abstractC20956016sl) {
                    InterfaceC20887716hk interfaceC20887716hkO;
                    boolean z;
                    String strG9;
                    String str;
                    InterfaceC20907116ks interfaceC20907116ksQ0;
                    InterfaceC20949216rf interfaceC20949216rfK;
                    MutableLiveData mutableLiveDataLA;
                    boolean z2;
                    C20902216k5 c20902216k5A2;
                    C20902216k5 c20902216k5A22;
                    C20939316q4 c20939316q4X1;
                    boolean z3;
                    boolean zBooleanValue;
                    boolean zBooleanValue2;
                    boolean z4;
                    NextLiveData<Boolean> nextLiveDataIF0;
                    Boolean value;
                    NextLiveData<Boolean> nextLiveDataZN0;
                    Boolean value2;
                    C20902216k5 c20902216k5A23;
                    InterfaceC20901816k1 interfaceC20901816k15;
                    C20902916kC c20902916kCN3;
                    InterfaceC20901816k1 interfaceC20901816k16;
                    C20902216k5 c20902216k5A24;
                    Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
                    ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
                    if (((int) C20872616fJ.LIZIZ(iLinkerMessage)) != 7) {
                        return 0;
                    }
                    InterfaceC20901816k1 interfaceC20901816k17 = this.LIZIZ;
                    Object value3 = null;
                    if (interfaceC20901816k17 != null) {
                        interfaceC20887716hkO = interfaceC20901816k17.O();
                    } else {
                        interfaceC20887716hkO = null;
                    }
                    boolean z5 = true;
                    if (interfaceC20887716hkO != null && interfaceC20887716hkO.LJLJJLL(4) && (interfaceC20901816k15 = this.LIZIZ) != null && (c20902916kCN3 = interfaceC20901816k15.n()) != null && c20902916kCN3.LIZJ() && c20902916kCN3.LIZIZ().getCoupleBeInvitedOpt() && (interfaceC20901816k16 = this.LIZIZ) != null && (c20902216k5A24 = interfaceC20901816k16.A2()) != null && c20902216k5A24.LJII()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    InterfaceC20901816k1 interfaceC20901816k18 = this.LIZIZ;
                    if (interfaceC20901816k18 != null && (c20939316q4X1 = interfaceC20901816k18.x1()) != null) {
                        InterfaceC20901816k1 interfaceC20901816k19 = this.LIZIZ;
                        if (interfaceC20901816k19 != null && (c20902216k5A23 = interfaceC20901816k19.A2()) != null && c20902216k5A23.LJII()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        InterfaceC20896516jA interfaceC20896516jA3 = c20939316q4X1.b;
                        if (interfaceC20896516jA3 != null && (nextLiveDataZN0 = interfaceC20896516jA3.zN0()) != null && (value2 = nextLiveDataZN0.getValue()) != null) {
                            zBooleanValue = value2.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        InterfaceC20896516jA interfaceC20896516jA4 = c20939316q4X1.b;
                        if (interfaceC20896516jA4 != null && (nextLiveDataIF0 = interfaceC20896516jA4.IF0()) != null && (value = nextLiveDataIF0.getValue()) != null) {
                            zBooleanValue2 = value.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        int iLIZIZ = C20905316ka.LIZIZ();
                        if (z3) {
                            if (iLIZIZ > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("rtc=");
                            sb2.append(z3);
                            sb2.append(",pkUserCnt=");
                            sb2.append(z4);
                            linkedHashMap.put("error_msg", StringBuilderCache.release(sb2));
                            linkedHashMap.put("self_has_audience_join", Boolean.valueOf(zBooleanValue));
                            linkedHashMap.put("guest_has_audience_join", Boolean.valueOf(zBooleanValue2));
                            linkedHashMap.put("pk_user_with_audience", Boolean.valueOf(z4));
                            c20939316q4X1.LIZ(linkedHashMap);
                            c20939316q4X1.LJJJJIZL("check_pk_with_audience_condition", linkedHashMap);
                        }
                    }
                    if (z) {
                        LIZIZ(ConnectAutoRejectType.IS_LINK_WITH_AUDIENCE, iLinkerMessage);
                        return 4;
                    }
                    if (C20933016p3.LIZ(iLinkerMessage)) {
                        if (abstractC20956016sl != null && abstractC20956016sl.LIZLLL == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            LIZIZ(ConnectAutoRejectType.MULTI_INVITE_NOT_LINKING, iLinkerMessage);
                            return 3;
                        }
                        InterfaceC20901816k1 interfaceC20901816k110 = this.LIZIZ;
                        if (interfaceC20901816k110 == null || (c20902216k5A22 = interfaceC20901816k110.A2()) == null || !c20902216k5A22.LJII()) {
                            z5 = false;
                        }
                        if (z5) {
                            LIZIZ(ConnectAutoRejectType.MULTI_INVITE_PK_WITH_AUDIENCE, iLinkerMessage);
                            return 9;
                        }
                        InterfaceC20901816k1 interfaceC20901816k111 = this.LIZIZ;
                        if (interfaceC20901816k111 != null && (c20902216k5A2 = interfaceC20901816k111.A2()) != null && c20902216k5A2.LJIIIIZZ() >= 3 && !C170G.LIZ) {
                            LIZIZ(ConnectAutoRejectType.MULTI_INVITE_LINK_ANCHOR_CNT, iLinkerMessage);
                            return 9;
                        }
                    } else if (abstractC20956016sl != null) {
                        long j = abstractC20956016sl.LIZ;
                        if (j != 0) {
                            Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
                            if (j == iLinkerMessage.getLinkerId()) {
                                InterfaceC20901816k1 interfaceC20901816k112 = this.LIZIZ;
                                if (interfaceC20901816k112 != null && (interfaceC20907116ksQ0 = interfaceC20901816k112.q0()) != null) {
                                    strG9 = interfaceC20907116ksQ0.G9();
                                } else {
                                    strG9 = null;
                                }
                                ILinkerInviteContent invite = iLinkerMessage.getInvite();
                                if (invite != null) {
                                    str = invite.get_fromUid();
                                } else {
                                    str = null;
                                }
                                if (!Intrinsics.areEqual(strG9, str)) {
                                    LIZIZ(ConnectAutoRejectType.CHANNEL_ID_SAME, iLinkerMessage);
                                    return 4;
                                }
                            }
                        }
                    }
                    InterfaceC20901816k1 interfaceC20901816k113 = this.LIZIZ;
                    if (interfaceC20901816k113 != null && (interfaceC20949216rfK = interfaceC20901816k113.K()) != null && (mutableLiveDataLA = interfaceC20949216rfK.LA()) != null) {
                        value3 = mutableLiveDataLA.getValue();
                    }
                    if (Intrinsics.areEqual(value3, C20949516ri.LIZ)) {
                        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
                        anonymousClass1701.getClass();
                        if (((Boolean) AnonymousClass1701.LJI.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[4])).booleanValue()) {
                            return 4;
                        }
                    }
                    return 0;
                }
            });
        }
    }

    @Override // X.InterfaceC20944316qs
    public final void Fo0(C20906116ki c20906116ki) {
        this.w = c20906116ki;
    }

    @Override // X.InterfaceC20944316qs
    public final void YU0(InterfaceC20948216rV interfaceC20948216rV) {
        this.l = interfaceC20948216rV;
    }

    @Override // X.InterfaceC20944316qs
    public final void nu0(C20941616qR c20941616qR) {
        this.u = c20941616qR;
    }

    @Override // X.InterfaceC20907116ks
    public final void E9(long j) {
        this.r.LIZIZ = j;
    }

    @Override // X.InterfaceC20907116ks
    public final boolean LLILLJJLI(String str) {
        InterfaceC20941316qO interfaceC20941316qO = this.h;
        if (interfaceC20941316qO != null) {
            return interfaceC20941316qO.LLILLJJLI(str);
        }
        return false;
    }

    @Override // X.InterfaceC20957316sy
    public final void LLILZLL(C20986916xk params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJ(params);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void LLLLLZIL(C20987116xm params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJIIJJI(params);
        }
    }

    @Override // X.InterfaceC20907116ks
    public final void Pb(C20914216m1 c20914216m1) {
        C20926216nx c20926216nxLLLIILIL;
        InterfaceC20901816k1 interfaceC20901816k1Th = th();
        if (interfaceC20901816k1Th != null && (c20926216nxLLLIILIL = interfaceC20901816k1Th.LLLIILIL()) != null) {
            c20926216nxLLLIILIL.LIZIZ();
        }
        InterfaceC20887716hk interfaceC20887716hkUh = uh();
        if (interfaceC20887716hkUh != null) {
            interfaceC20887716hkUh.p(c20914216m1);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void Q(C20987616xr params) {
        String idString;
        InterfaceC20887716hk interfaceC20887716hkUh;
        String strLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apply timeout for toUser=");
        IBaseUser owner = params.LJII.getOwner();
        if (owner != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        sb.append(idString);
        sb.append(" channel=");
        sb.append(params.LJI);
        C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
        C20903816kL c20903816kL = (C20903816kL) this.n.getValue();
        long jLIZJ = 0;
        if ((c20903816kL != null && c20903816kL.LIZJ() == 0) || (interfaceC20887716hkUh = uh()) == null || interfaceC20887716hkUh.LJLJJLL(64)) {
            return;
        }
        InterfaceC20961816th interfaceC20961816th = this.e;
        if (interfaceC20961816th == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinkManager");
            interfaceC20961816th = null;
        }
        C20903816kL c20903816kL2 = (C20903816kL) this.n.getValue();
        if (c20903816kL2 != null) {
            jLIZJ = c20903816kL2.LIZJ();
        }
        long j = params.LIZJ;
        IBaseUser owner2 = params.LJII.getOwner();
        if (owner2 != null) {
            strLIZ = C1639270seQ.LIZ(owner2);
        } else {
            strLIZ = null;
        }
        interfaceC20961816th.LJFF(new C20962016tj(7, strLIZ, jLIZJ, params.LJ, j, 1, "invite_apply_timeout"), null);
        AnchorRtcConnectManager anchorRtcConnectManager = this.j;
        if (anchorRtcConnectManager == null || C20982016wx.LIZIZ()) {
            return;
        }
        anchorRtcConnectManager.LJIILLIIL("applyTimeout", true);
    }

    @Override // X.InterfaceC20957316sy
    public final void LLIL(C20986916xk params) {
        String strLIZ;
        int i;
        String strLIZ2;
        IBaseUser owner;
        C20898416jT c20898416jTYi1;
        String strLIZ3;
        IBaseUser owner2;
        List<IBaseUser> listEmptyList;
        C20876516fw c20876516fwD1;
        C20925316no c20925316noDl1;
        C20939316q4 c20939316q4X1;
        IBaseUser owner3;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("link onInviteTimeOut, ");
        sb.append(params.LIZJ);
        sb.append(' ');
        IRoom iRoom = params.LJII;
        if (iRoom != null && (owner3 = iRoom.getOwner()) != null) {
            strLIZ = C1639270seQ.LIZ(owner3);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(" inviteSource=");
        sb.append(params.LJIILIIL);
        C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
        InterfaceC20901816k1 interfaceC20901816k1 = (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class));
        if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
            c20939316q4X1.LJJIIJ(params.LIZ, params.LJIILIIL, params.LIZJ);
        }
        InterfaceC20897816jN interfaceC20897816jN = (InterfaceC20897816jN) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20897816jN.class));
        C21000816zz c21000816zz = C21000816zz.LIZ;
        c21000816zz.getClass();
        if (((Boolean) C21000816zz.LJ.getValue(c21000816zz, C21000816zz.LIZIZ[2])).booleanValue()) {
            InterfaceC20941316qO interfaceC20941316qO = this.h;
            if (interfaceC20941316qO == null || (listEmptyList = interfaceC20941316qO.LLILII()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<IBaseUser> it = listEmptyList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                IBaseUser next = it.next();
                if (Intrinsics.areEqual(next.getSecUid(), params.LJI)) {
                    if (interfaceC20941316qO != null) {
                        interfaceC20941316qO.LJIILLIIL(next);
                    }
                    InterfaceC20901816k1 interfaceC20901816k1Th = th();
                    if (interfaceC20901816k1Th != null && (c20876516fwD1 = interfaceC20901816k1Th.d1()) != null && (c20925316noDl1 = c20876516fwD1.dl1()) != null) {
                        c20925316noDl1.LIZIZ(C1639270seQ.LIZ(next));
                    }
                }
            }
        }
        C20903816kL c20903816kL = (C20903816kL) this.n.getValue();
        long jLIZJ = 0;
        if ((c20903816kL != null && c20903816kL.LIZJ() == 0) || (i = params.LJIILIIL) == 2 || i == 1) {
            return;
        }
        if (interfaceC20897816jN != null && (c20898416jTYi1 = interfaceC20897816jN.Yi1()) != null) {
            IRoom iRoom2 = params.LJII;
            if (iRoom2 != null && (owner2 = iRoom2.getOwner()) != null) {
                strLIZ3 = C1639270seQ.LIZ(owner2);
            } else {
                strLIZ3 = null;
            }
            if (c20898416jTYi1.LIZ(strLIZ3)) {
                return;
            }
        }
        InterfaceC20961816th interfaceC20961816th = this.e;
        if (interfaceC20961816th == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinkManager");
            interfaceC20961816th = null;
        }
        C20903816kL c20903816kL2 = (C20903816kL) this.n.getValue();
        if (c20903816kL2 != null) {
            jLIZJ = c20903816kL2.LIZJ();
        }
        long j = params.LIZJ;
        IRoom iRoom3 = params.LJII;
        if (iRoom3 != null && (owner = iRoom3.getOwner()) != null) {
            strLIZ2 = C1639270seQ.LIZ(owner);
        } else {
            strLIZ2 = null;
        }
        interfaceC20961816th.LJFF(new C20962016tj(7, strLIZ2, jLIZJ, params.LJI, j, 0, "invite_apply_timeout"), null);
        AnchorRtcConnectManager anchorRtcConnectManager = this.j;
        if (anchorRtcConnectManager == null || C20982016wx.LIZIZ()) {
            return;
        }
        anchorRtcConnectManager.LJIILLIIL("inviteTimeout", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0216  */
    @Override // X.InterfaceC20907116ks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zf(X.C20925416np r41) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20925116nm.Zf(X.16np):void");
    }

    @Override // X.InterfaceC20957316sy
    public final void LLLL(C20962016tj params, long j) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJI(params);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void LLJZ(C20961916ti params, long j) throws JSONException {
        C20939316q4 c20939316q4X1;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20901816k1 interfaceC20901816k1 = (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class));
        if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZLLL(jSONObject, "params", params.toString());
            c20939316q4X1.LJJJIL(j, "anchor_kick_out_success", jSONObject);
        }
    }

    @Override // X.InterfaceC20907116ks
    public final void C9(String reason, AbstractC20907416kv source) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unloadModule reason=");
        sb.append(reason);
        C21223317um.LIZLLL("ttlive_anchor_link", StringBuilderCache.release(sb));
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("finishMultiLink ");
            sb2.append(reason);
            interfaceC20925216nn.reset(StringBuilderCache.release(sb2));
        }
        boolean z = source instanceof C20907816kz;
        InterfaceC20887716hk interfaceC20887716hkUh = uh();
        if (interfaceC20887716hkUh != null) {
            interfaceC20887716hkUh.o4(64, z, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20907116ks
    public final void ke(C20925516nq switchToAnchorContext, AbstractC20957716t2 abstractC20957716t2) {
        ILinkReplyResult iLinkReplyResult;
        RevLinkMultiChannelDataContext revLinkMultiChannelDataContextK2;
        MutableLiveData mutableLiveData;
        IMultiChannelInfo iMultiChannelInfo;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        Intrinsics.checkNotNullParameter(switchToAnchorContext, "switchToAnchorContext");
        InterfaceC20920216mz interfaceC20920216mz = this.x;
        int switchToScene = 0;
        if (interfaceC20920216mz != null && (mutableLiveDataCg = interfaceC20920216mz.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
            Long lValueOf = Long.valueOf(abstractC20956016sl.LIZ);
            if (lValueOf.longValue() > 0) {
                this.r.LIZIZ = lValueOf.longValue();
            }
        }
        InterfaceC20901816k1 interfaceC20901816k1Th = th();
        if (interfaceC20901816k1Th != null && (revLinkMultiChannelDataContextK2 = interfaceC20901816k1Th.k2()) != null && (mutableLiveData = revLinkMultiChannelDataContextK2.e) != null && (iMultiChannelInfo = (IMultiChannelInfo) mutableLiveData.getValue()) != null) {
            this.r.LJ = iMultiChannelInfo;
        }
        C20987116xm c20987116xm = switchToAnchorContext.LIZ;
        if (c20987116xm != null && (iLinkReplyResult = switchToAnchorContext.LIZIZ) != null) {
            J1(c20987116xm, iLinkReplyResult, switchToAnchorContext.LIZJ, abstractC20957716t2);
            return;
        }
        ILinkerMessage iLinkerMessage = switchToAnchorContext.LIZLLL;
        if (iLinkerMessage == null) {
            return;
        }
        ILinkerReplyContent reply = iLinkerMessage.getReply();
        if (reply != null) {
            switchToScene = reply.getSwitchToScene();
        }
        xd(switchToScene, iLinkerMessage, switchToAnchorContext.LJ);
    }

    @Override // X.InterfaceC20957316sy
    public final void U2(int i, ILinkerMessage _linkerMessage, C20960016tP c20960016tP) {
        Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LIZJ(_linkerMessage);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void U3(int i, ILinkerMessage _linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJIIIIZZ(i, _linkerMessage);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void Z(C20962016tj params, long j, AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJIIIZ(params, j);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void dd(int i, ILinkerMessage _linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJIILIIL(_linkerMessage);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void xd(int i, ILinkerMessage _linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LIZ(_linkerMessage);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void LLLLLLLLLL(C20961916ti params, Throwable th, long j) {
        C20939316q4 c20939316q4X1;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20901816k1 interfaceC20901816k1 = (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class));
        if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZLLL(jSONObject, "params", params.toString());
            c20939316q4X1.LJJJJI("anchor_kick_out_failed", th, jSONObject, Long.valueOf(j));
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void Hg(C20962016tj params, Throwable th, long j, AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJIIZILJ(params, th, j);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LIZLLL(params, th, j);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void W7(C20987616xr params, Throwable th, long j, C20960016tP c20960016tP) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJIIL(params, th);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void ac(C20987816xt params, Throwable th, long j, C20960016tP c20960016tP) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJFF(params, th);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void x0(C20987116xm params, Throwable th, long j, AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJII(params, th, j);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void J1(C20987116xm params, ILinkReplyResult _replyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(_replyResult, "_replyResult");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJIILLIIL(params, _replyResult, j);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void S4(C20986916xk params, long j, ILinkInviteResult _inviteResult, AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(_inviteResult, "_inviteResult");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJIILL(params, j, _inviteResult, abstractC20957716t2);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void n0(C20987816xt params, IAnchorPermitData _permitData, long j, AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(_permitData, "_permitData");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJIILJJIL(params, _permitData, j);
        }
    }

    @Override // X.InterfaceC20957316sy
    public final void x3(C20987616xr params, IAnchorApplyData applyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(applyResult, "applyResult");
        InterfaceC20925216nn interfaceC20925216nn = this.s;
        if (interfaceC20925216nn != null) {
            interfaceC20925216nn.LJIIJ(params, applyResult, j);
        }
    }

    public C20925116nm(InterfaceC20862416df interfaceC20862416df, RevLinkInfraAnchorScope revLinkInfraAnchorScope, AObjectS521S0100000_43 streamInteractScopeFn, C20985816xZ c20985816xZ) {
        Intrinsics.checkNotNullParameter(streamInteractScopeFn, "streamInteractScopeFn");
        this.a = interfaceC20862416df;
        this.b = revLinkInfraAnchorScope;
        this.c = streamInteractScopeFn;
        this.d = c20985816xZ;
        this.f = new CompositeDisposable();
        this.f4322m = new MutableLiveData<>();
        this.n = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 199));
        this.r = new C20943216qh();
        this.x = h71();
        this.z = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, CameraPositionSearchWaitTime.DEFAULT));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    @Override // X.InterfaceC20872216fF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Fg(int r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15, boolean r16, java.lang.String r17, boolean r18) {
        /*
            r13 = this;
            java.lang.String r0 = "reqSrc"
            r8 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r0 = 14
            if (r14 != r0) goto Lc
            return
        Lc:
            X.16hk r2 = r13.uh()
            r1 = r18
            if (r2 == 0) goto L22
            r0 = 7
            if (r14 != r0) goto L99
            r0 = 64
            boolean r0 = r2.LJLJJLL(r0)
            if (r0 == 0) goto L99
            r2.l4(r8, r15, r1)
        L22:
            if (r15 != 0) goto L8d
            if (r1 == 0) goto L3e
            X.16zz r3 = X.C21000816zz.LIZ
            r3.getClass()
            kotlin.properties.ReadOnlyProperty r2 = X.C21000816zz.LIZLLL
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C21000816zz.LIZIZ
            r0 = 1
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L84
        L3e:
            java.lang.Class<X.16k1> r0 = X.InterfaceC20901816k1.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            X.07VH r0 = r13.Jg(r0)
            X.16k1 r0 = (X.InterfaceC20901816k1) r0
            if (r0 == 0) goto L65
            X.16kA r2 = r0.M1()
            if (r2 == 0) goto L65
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "finish_"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZ(r0)
        L65:
            X.16nn r2 = r13.s
            if (r2 == 0) goto L7c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "finishMultiAnchor "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.reset(r0)
        L7c:
            X.16qO r1 = r13.h
            if (r1 == 0) goto L84
            r0 = 0
            r1.clear(r0)
        L84:
            X.16sb r0 = r13.r50()
            if (r0 == 0) goto L8d
            r0.LIZ()
        L8d:
            if (r16 == 0) goto L98
            X.16sb r0 = r13.r50()
            if (r0 == 0) goto L98
            r0.LIZ()
        L98:
            return
        L99:
            X.16qJ r4 = X.C20940816qJ.LIZ
            r4.getClass()
            kotlin.properties.ReadOnlyProperty r3 = X.C20940816qJ.LJFF
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = X.C20940816qJ.LIZIZ
            r0 = 3
            r0 = r2[r0]
            java.lang.Object r0 = r3.getValue(r4, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L22
            java.lang.String r0 = "receive_link_message_9"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L22
            X.16eq r3 = r13.i
            if (r3 != 0) goto Lc3
            java.lang.String r0 = "mPresenter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r3 = 0
        Lc3:
            r3.getClass()
            int r11 = X.C20925916nu.LIZ(r8)
            X.16mz r0 = r3.e
            if (r0 == 0) goto L22
            X.16tl r2 = r0.em0()
            if (r2 == 0) goto L22
            X.16l1 r4 = new X.16l1
            X.16kL r0 = r3.d
            if (r0 == 0) goto Leb
            long r5 = r0.LIZJ()
        Lde:
            r7 = 7
            r9 = 0
            r10 = 0
            r12 = 216(0xd8, float:3.03E-43)
            r4.<init>(r5, r7, r8, r9, r10, r11, r12)
            r2.LIZIZ(r4)
            goto L22
        Leb:
            r5 = 0
            goto Lde
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20925116nm.Fg(int, kotlin.jvm.functions.Function0, boolean, java.lang.String, boolean):void");
    }
}
