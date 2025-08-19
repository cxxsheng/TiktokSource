package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS1S0001100_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import Y.AObjectS65S1100000_43;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.IPkSubTab;
import com.bytedance.android.livesdk.link.model.IPkSubTabKey;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.link.model.IRivalPopInfo;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo;
import com.bytedance.android.livesdk.link.model.IRivalsExtra;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.subjects.CompletableSubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.176O, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C176O extends C176R implements InterfaceC210188176x {
    public static final /* synthetic */ int V0 = 0;
    public boolean A;
    public IPkSubTabKey B;
    public String C;
    public boolean D;
    public IRivalExtraInfo E;
    public int F;
    public int G;
    public List<? extends IPkSubTab> H;
    public final Lazy H0;
    public final MutableLiveData<C1758440vkd> I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Boolean> f4373J;
    public final CompletableSubject K;
    public InterfaceC20984416xL L;
    public final C175W L0;
    public IGroupRivals M;
    public final MutableLiveData<List<Object>> N;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<List<IPkSubTab>> f4374O;
    public final MutableLiveData<Boolean> P;
    public final C20985516xW P0;
    public final MutableLiveData<Boolean> Q;
    public final MutableLiveData<C173X> R;
    public final NextLiveData<IRivalRankSeasonInfo> S;
    public final NextLiveData<IRivalPopInfo> T;
    public final MutableLiveData<Boolean> U;
    public final MutableLiveData<Boolean> V;
    public final MutableLiveData<AnonymousClass1779> W;

    /* renamed from: X, reason: collision with root package name */
    public final MutableLiveData<Pair<String, C210175176k>> f4375X;

    /* renamed from: Y, reason: collision with root package name */
    public final MutableLiveData<Integer> f4376Y;
    public final NextLiveData<IRivalRankRecommendResponse> Z;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4377m;
    public DataCenter n;
    public IRoom o;
    public boolean p;
    public String q;
    public long r;
    public final boolean v;
    public boolean w;
    public IRivalsExtra x;
    public boolean y;
    public boolean z;
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 138));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f4378t = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 139));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 136));

    public final boolean sl1() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    public final boolean ql1() {
        List<IBattleRival> rivals;
        IGroupRivals iGroupRivals = this.M;
        if (iGroupRivals == null || (rivals = iGroupRivals.getRivals()) == null || !(!rivals.isEmpty())) {
            return false;
        }
        return true;
    }

    public final boolean rl1() {
        C20903316kG c20903316kGLJJJJIZL;
        if (this.p || ((c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL()) != null && c20903316kGLJJJJIZL.LJIJJ())) {
            return true;
        }
        return false;
    }

    public final int pl1() {
        int multiInteractMode = ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).getMultiInteractMode();
        C210137174y c210137174yNj = ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).nj();
        if (C270180Abd.LIZ(multiInteractMode, 32) && c210137174yNj != null) {
            return c210137174yNj.LJIILLIIL();
        }
        return 0;
    }

    public final void jl1() {
        IRivalRankRecommendResponse iRivalRankRecommendResponse;
        C210175176k second;
        boolean z;
        if (this.v) {
            MutableLiveData<Boolean> mutableLiveData = this.Q;
            int i = this.G;
            if ((i & 1) == 1 && (i & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            mutableLiveData.setValue(Boolean.valueOf(z));
        } else {
            this.Q.setValue(Boolean.TRUE);
        }
        if (Intrinsics.areEqual(this.Q.getValue(), Boolean.TRUE) && !this.f4377m) {
            this.f4377m = true;
            C176Q c176qHl1 = hl1();
            if (c176qHl1 != null) {
                Pair<String, C210175176k> value = this.f4375X.getValue();
                if (value != null && (second = value.getSecond()) != null) {
                    iRivalRankRecommendResponse = second.LIZJ;
                } else {
                    iRivalRankRecommendResponse = null;
                }
                c176qHl1.LIZ(iRivalRankRecommendResponse, false, pl1(), this.h, this.i, ql1(), this.j, this.D);
            }
        }
    }

    @Override // X.C176R, androidx.lifecycle.ViewModel
    public final void onCleared() {
        InterfaceC20941316qO linkUserCenter;
        boolean z;
        super.onCleared();
        C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
        if (c20955616shLJJJLIIL != null) {
            if (this.A && this.z && this.y) {
                z = true;
            } else {
                z = false;
            }
            c20955616shLJJJLIIL.LJIIIIZZ = z;
        }
        InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
        if (interfaceC210069172iLJJIZ != null && (linkUserCenter = interfaceC210069172iLJJIZ.getLinkUserCenter()) != null) {
            linkUserCenter.LJII((C20868316ec) this.s.getValue());
        }
        zl1(false);
        C210164175z c210164175zGl1 = gl1();
        if (c210164175zGl1 != null) {
            c210164175zGl1.LIZJ();
        }
        C210164175z c210164175zGl12 = gl1();
        if (c210164175zGl12 != null) {
            c210164175zGl12.LIZIZ();
        }
        InterfaceC20944616qv interfaceC20944616qv = (InterfaceC20944616qv) this.H0.getValue();
        if (interfaceC20944616qv != null) {
            interfaceC20944616qv.LJII(this.L0);
        }
        if (this.f4377m && hl1() != null) {
            C176Q.LIZIZ(this.r);
        }
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onModuleStop("revlink_main_panel");
        }
        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI != null) {
            c20926216nxLJIIJJI.LIZJ = "live_pk_icon";
        }
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [X.175W] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.16xW] */
    public C176O() {
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        this.v = ((Boolean) AnonymousClass1701.LJIILLIIL.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[14])).booleanValue();
        this.w = true;
        this.C = "default";
        this.I = new MutableLiveData<>();
        this.f4373J = new MutableLiveData<>();
        this.K = new CompletableSubject();
        this.N = new MutableLiveData<>();
        this.f4374O = new MutableLiveData<>();
        this.P = new MutableLiveData<>();
        this.Q = new MutableLiveData<>();
        this.R = new MutableLiveData<>();
        this.S = new NextLiveData<>();
        this.T = new NextLiveData<>();
        this.U = new MutableLiveData<>();
        this.V = new MutableLiveData<>();
        this.W = new MutableLiveData<>();
        this.f4375X = new MutableLiveData<>();
        this.f4376Y = new MutableLiveData<>();
        this.Z = new NextLiveData<>();
        this.H0 = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(276));
        this.L0 = new C20868316ec() { // from class: X.175W
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZIZ(int i, List<? extends IBaseUser> list) {
                this.a.f4373J.setValue(Boolean.TRUE);
            }
        };
        this.P0 = new C20934316pG() { // from class: X.16xW
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void xd(int i, ILinkerMessage _linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
                ILinkerReplyContent reply = ((ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class)).getReply();
                if (reply != null && ((int) reply.getReplyStatus()) == 1) {
                    this.a.K.onComplete();
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void S4(C20986916xk params, long j, ILinkInviteResult _inviteResult, AbstractC20957716t2 abstractC20957716t2) {
                C20924116nc c20924116ncL2;
                String eventTrackingInfo;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(_inviteResult, "_inviteResult");
                if (C20864816e3.LIZ() && !C20891516iM.LIZIZ(params.LJIIIIZZ)) {
                    return;
                }
                super.S4(params, j, _inviteResult, abstractC20957716t2);
                ILinkInviteResult iLinkInviteResult = (ILinkInviteResult) _inviteResult.castTo(ILinkInviteResult.class);
                IRoom iRoom = params.LJII;
                C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
                if (c20926216nxLJIIJJI != null) {
                    c20926216nxLJIIJJI.LIZLLL = "pk_banner";
                }
                InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
                if (interfaceC20901816k1LJIIJ != null && (c20924116ncL2 = interfaceC20901816k1LJIIJ.L2()) != null) {
                    C176O c176o = this.a;
                    int i = c176o.F;
                    IRivalExtraInfo iRivalExtraInfo = c176o.E;
                    HashMap<String, String> map = params.LJJIII;
                    int i2 = params.LJIJJLI;
                    long j2 = params.LJIL;
                    if (iLinkInviteResult != null) {
                        eventTrackingInfo = iLinkInviteResult.getEventTrackingInfo();
                    } else {
                        eventTrackingInfo = null;
                    }
                    c20924116ncL2.LIZLLL(iRoom, i, null, iRivalExtraInfo, map, i2, j2, eventTrackingInfo);
                }
                C176O c176o2 = this.a;
                c176o2.p = false;
                c176o2.q = null;
                c176o2.f4373J.setValue(Boolean.TRUE);
                if (!iLinkInviteResult.getSupportMultiInvite()) {
                    this.a.K.onComplete();
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
                StackTraceElement[] stackTrace;
                ApiException apiException;
                C20924116nc c20924116ncL2;
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.getClass();
                if (th != null) {
                    stackTrace = th.getStackTrace();
                } else {
                    stackTrace = null;
                }
                C20867416eT.LIZ("RevLinkAnchor", stackTrace);
                InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
                if (interfaceC20901816k1LJIIJ != null && (c20924116ncL2 = interfaceC20901816k1LJIIJ.L2()) != null) {
                    C176O c176o = this.a;
                    c20924116ncL2.LIZLLL(c176o.o, c176o.F, th, c176o.E, params.LJJIII, params.LJIJJLI, params.LJIL, null);
                }
                C176O c176o2 = this.a;
                c176o2.p = false;
                c176o2.q = null;
                c176o2.f4373J.setValue(Boolean.TRUE);
                if ((th instanceof ApiServerException) && (apiException = (ApiException) th) != null && apiException.getErrorCode() == 31012) {
                    this.a.K.onComplete();
                }
            }
        };
        zl1(true);
    }

    public final void ll1() {
        IPkSubTabKey key;
        Long lValueOf;
        List<? extends IPkSubTab> list = this.H;
        IPkSubTabKey iPkSubTabKey = this.B;
        IPkSubTabKey key2 = null;
        if (iPkSubTabKey != null && list != null) {
            Iterator it = ((ArrayList) list).iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                IPkSubTab iPkSubTab = (IPkSubTab) it.next();
                IPkSubTabKey key3 = iPkSubTab.getKey();
                if (key3 != null && iPkSubTabKey.getGroupRivalsType() == key3.getGroupRivalsType()) {
                    Long lValueOf2 = Long.valueOf(iPkSubTabKey.getFlexActivityId());
                    IPkSubTabKey key4 = iPkSubTab.getKey();
                    if (key4 != null) {
                        lValueOf = Long.valueOf(key4.getFlexActivityId());
                    } else {
                        lValueOf = null;
                    }
                    if (Intrinsics.areEqual(lValueOf2, lValueOf)) {
                        if (i >= 0) {
                            this.f4376Y.setValue(Integer.valueOf(i));
                            return;
                        }
                    }
                }
                i++;
            }
        }
        if (!this.w) {
            return;
        }
        IGroupRivals iGroupRivals = this.M;
        if (list != null && !list.isEmpty() && iGroupRivals != null) {
            this.w = false;
            IPkSubTab iPkSubTab2 = null;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            for (IPkSubTab iPkSubTab3 : list) {
                int i5 = i2 + 1;
                if (iPkSubTab2 == null) {
                    if (iPkSubTab3.getSelected()) {
                        i4 = i2;
                        iPkSubTab2 = iPkSubTab3;
                    }
                } else {
                    if (iPkSubTab3 != null) {
                    }
                    i2 = i5;
                }
                IPkSubTabKey key5 = iPkSubTab3.getKey();
                if (key5 != null && key5.getGroupRivalsType() == IGroupRivals.GroupType.GroupFeedRecommend.ordinal()) {
                    i3 = i2;
                }
                i2 = i5;
            }
            if (iPkSubTab2 == null || (key = iPkSubTab2.getKey()) == null || key.getGroupRivalsType() != IGroupRivals.GroupType.GroupFeedFollowed.ordinal() || this.b > 0) {
                i3 = i4;
            }
            this.f4376Y.setValue(Integer.valueOf(i3));
            IPkSubTab iPkSubTab4 = (IPkSubTab) CollectionsKt___CollectionsKt.getOrNull(list, i3);
            if (iPkSubTab4 != null) {
                key2 = iPkSubTab4.getKey();
            }
            yl1(key2);
        }
    }

    @Override // X.InterfaceC210188176x
    public final boolean isRequesting(IRoom iRoom) {
        String ownerUserIdString;
        String str = this.q;
        if (str != null) {
            if (iRoom != null) {
                ownerUserIdString = iRoom.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            if (Intrinsics.areEqual(str, ownerUserIdString)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void ml1(IRivalRankRecommendResponse iRivalRankRecommendResponse) {
        IPkSubTabKey key;
        List<IPkSubTab> subTabs = iRivalRankRecommendResponse.getSubTabs();
        ArrayList arrayList = new ArrayList();
        if (subTabs != null) {
            for (IPkSubTab iPkSubTab : subTabs) {
                if (iPkSubTab == null || (key = iPkSubTab.getKey()) == null || key.getGroupRivalsType() != IGroupRivals.GroupType.GroupFeedFollowed.ordinal()) {
                    arrayList.add(iPkSubTab);
                }
            }
        }
        iRivalRankRecommendResponse.setSubTabs(arrayList);
        this.H = arrayList;
    }

    public final void zl1(boolean z) {
        if (z) {
            InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
            if (interfaceC20920216mzLIZ != null) {
                interfaceC20920216mzLIZ.gx0(C20891516iM.LIZ(), this.P0);
                return;
            }
            return;
        }
        InterfaceC20920216mz interfaceC20920216mzLIZ2 = C20901916k2.LIZ();
        if (interfaceC20920216mzLIZ2 == null) {
            return;
        }
        interfaceC20920216mzLIZ2.tG0(C20891516iM.LIZ(), this.P0);
    }

    public static List xl1(List list) {
        String activityId;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IPkSubTab iPkSubTab = (IPkSubTab) it.next();
            IPkSubTabKey key = iPkSubTab.getKey();
            if (key != null && key.getType() == IPkSubTabKey.TabType.FlexActivity.ordinal()) {
                IPkSubTabKey key2 = iPkSubTab.getKey();
                String activityId2 = null;
                if (key2 != null && (activityId = key2.getActivityId()) != null && !StringsKt__StringsKt.isBlank(activityId)) {
                    IPkSubTabKey key3 = iPkSubTab.getKey();
                    if (key3 != null) {
                        activityId2 = key3.getActivityId();
                    }
                    if (Intrinsics.areEqual(activityId2, "0")) {
                    }
                }
            }
            arrayList.add(iPkSubTab);
        }
        return arrayList;
    }

    @Override // X.InterfaceC210188176x
    public final void onCancel(IRoom iRoom) {
        long jLIZJ;
        String secUid;
        NextLiveData<Integer> nextLiveDataES;
        InterfaceC20961816th interfaceC20961816thB9;
        String secUid2;
        if (iRoom == null) {
            return;
        }
        cl1();
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            jLIZJ = c20903816kLLJIIIZ.LIZJ();
        } else {
            jLIZJ = 0;
        }
        IBaseUser owner = iRoom.getOwner();
        String str = "";
        if (owner == null || (secUid = owner.getSecUid()) == null) {
            secUid = "";
        }
        if (TextUtils.isEmpty(secUid)) {
            IBaseUser owner2 = iRoom.getOwner();
            if (owner2 != null && (secUid2 = owner2.getSecUid()) != null) {
                str = secUid2;
            }
        } else {
            str = secUid;
        }
        InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
        if (interfaceC210069172iLJJIZ != null && (interfaceC20961816thB9 = interfaceC210069172iLJJIZ.B9()) != null) {
            interfaceC20961816thB9.LJFF(new C20962016tj(1, iRoom.getOwnerUserIdString(), jLIZJ, str, iRoom.getId(), 0, "click_item_cancel"), null);
        }
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataES = interfaceC20896516jALIZ.ES()) != null) {
            nextLiveDataES.setValue(0);
        }
    }

    @Override // X.C176R
    public final C177W Yk1(boolean z) {
        String strLJIIZILJ;
        if (sl1()) {
            C177W c177w = new C177W();
            if (!z) {
                c177w.LIZ = "更多好友";
                if (hl1() != null) {
                    HashMap map = new HashMap();
                    map.put("source", "live_pk_icon");
                    map.put("anchor_connect_status", "0");
                    C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
                    if (c20900016jjLJJJJZI != null) {
                        strLJIIZILJ = c20900016jjLJJJJZI.LJIIZILJ();
                    } else {
                        strLJIIZILJ = "";
                    }
                    map.put("room_status", strLJIIZILJ);
                    C1148580fsz c1148580fsz = new C1148580fsz();
                    new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                    C20936016pX c20936016pX = new C20936016pX();
                    c20936016pX.LIZIZ(LogCommon.ROOM);
                    c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                    ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                    RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                    ScopeManager.LIZ.getClass();
                    Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                    if (objLJFF != null) {
                        ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_more_mutual_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                    }
                }
            }
            c177w.LIZIZ = z;
            return c177w;
        }
        return super.Yk1(z);
    }

    public final void wl1(Pair<String, C210175176k> pair) {
        Map<Long, IGroupRivals> groupRivals;
        IGroupRivals iGroupRivals;
        List<IBattleRival> rivals;
        String groupName;
        int i;
        if (!kl1(4, pair.getFirst())) {
            return;
        }
        this.G |= 4;
        IBattleRivalsWithTab tabRivals = pair.getSecond().LIZJ.getTabRivals();
        if (tabRivals != null && (groupRivals = tabRivals.getGroupRivals()) != null && (iGroupRivals = groupRivals.get(Long.valueOf(IGroupRivals.GroupType.GroupFeedRecommend.ordinal()))) != null && iGroupRivals.getRivals() != null) {
            IGroupRivals iGroupRivals2 = this.M;
            if (iGroupRivals2 == null || (rivals = iGroupRivals2.getSortRivals()) == null) {
                rivals = iGroupRivals.getRivals();
            }
            if (TextUtils.isEmpty(iGroupRivals.getGroupName())) {
                if (rivals != null && !rivals.isEmpty()) {
                    groupName = C1621630sBy.LJJIII(R.string.__res_0x7f119c62);
                } else {
                    groupName = C1621630sBy.LJJIII(R.string.__res_0x7f119c63);
                }
                Intrinsics.checkNotNull(groupName);
            } else {
                groupName = iGroupRivals.getGroupName();
            }
            C210166176b c210166176bDl1 = C176R.dl1();
            if (c210166176bDl1 != null) {
                c210166176bDl1.g = iGroupRivals.getSelectType();
            }
            if (!sl1()) {
                MutableLiveData<AnonymousClass1779> mutableLiveData = this.W;
                String imprId = iGroupRivals.getImprId();
                AnonymousClass1779 anonymousClass1779 = new AnonymousClass1779();
                anonymousClass1779.LIZ = groupName;
                anonymousClass1779.LIZIZ = false;
                C210166176b c210166176bDl12 = C176R.dl1();
                if (c210166176bDl12 != null) {
                    i = c210166176bDl12.g;
                } else {
                    i = 0;
                }
                anonymousClass1779.LJ = i;
                anonymousClass1779.LIZJ = false;
                anonymousClass1779.LIZLLL = false;
                if (imprId == null) {
                    imprId = "";
                }
                anonymousClass1779.LJFF = imprId;
                mutableLiveData.setValue(anonymousClass1779);
            }
            if (hl1() != null) {
                C176Q.LIZJ(IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal(), pair.getSecond().LIZLLL, pair.getFirst());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void nl1(String source) {
        int iIntValue;
        boolean z;
        PkAutoMatchManager.AutoMatchRequestSource autoMatchRequestSource;
        C20982116wy c20982116wyLIZIZ;
        Integer num;
        Intrinsics.checkNotNullParameter(source, "source");
        DataCenter dataCenter = this.n;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if ((!C270180Abd.LIZ(iIntValue, 32) || C20467514wA.LIZ.LIZ()) && !C270180Abd.LIZ(iIntValue, 8)) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = source;
            C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
            if (c20926216nxLJIIJJI != null) {
                String str = (String) objectRef.element;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c20926216nxLJIIJJI.LIZLLL = str;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doRandom:");
            sb.append((String) objectRef.element);
            sb.append(',');
            C20982316x0 c20982316x0LJI = C20901916k2.LJI();
            if (c20982316x0LJI != null && c20982316x0LJI.LJI) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C21223317um.LIZLLL("RevLinkAnchor", StringBuilderCache.release(sb));
            C20982316x0 c20982316x0LJI2 = C20901916k2.LJI();
            if (c20982316x0LJI2 != null && c20982316x0LJI2.LJI) {
                HashMap map = new HashMap();
                map.put("pk_description", "routine");
                map.put("match_type", "single");
                map.put("source", "pk_banner");
                map.put("anchor_connect_status", "0");
                map.put("room_status", "live");
                InterfaceC20946916rI interfaceC20946916rILJJIL = C20901916k2.LJJIL();
                if (interfaceC20946916rILJJIL != null && (c20982116wyLIZIZ = interfaceC20946916rILJJIL.LIZIZ()) != null) {
                    c20982116wyLIZIZ.LIZ(map);
                }
                C20982316x0 c20982316x0LJI3 = C20901916k2.LJI();
                if (c20982316x0LJI3 != null) {
                    c20982316x0LJI3.LIZIZ(AutoMatchSource.Manual);
                }
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                C20903916kM.LIZIZ(c20936016pX);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("match_cancel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
            C173U c173uLJJJ = C20901916k2.LJJJ();
            IRoom iRoomLJIILJJIL = null;
            if (c173uLJJJ != null && c173uLJJJ.LIZJ(-1, 1, null)) {
                C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                if (c20903316kGLJJJJIZL != null) {
                    iRoomLJIILJJIL = c20903316kGLJJJJIZL.LJIILJJIL();
                }
                onCancel(iRoomLJIILJJIL);
                if (this.D) {
                    autoMatchRequestSource = PkAutoMatchManager.AutoMatchRequestSource.FromSeasonRank;
                } else {
                    autoMatchRequestSource = PkAutoMatchManager.AutoMatchRequestSource.FromPkList;
                }
                InterfaceC20946916rI interfaceC20946916rILJJIL2 = C20901916k2.LJJIL();
                if (interfaceC20946916rILJJIL2 != null) {
                    interfaceC20946916rILJJIL2.LJFF(cl1(), this.L, autoMatchRequestSource, new AObjectS204S0200000_43(objectRef, this, 43));
                }
            }
            this.K.onComplete();
            return;
        }
        C21198317qk.LIZ(R.string.__res_0x7f119c84, 0);
    }

    public final void ul1(Pair<String, C210175176k> pair) {
        C210174176j c210174176jFl1;
        boolean enableTab;
        IRivalRankSeasonInfo rankSeasonInfo;
        boolean z = true;
        if (!kl1(1, pair.getFirst())) {
            return;
        }
        IRivalRankRecommendResponse iRivalRankRecommendResponse = pair.getSecond().LIZJ;
        this.x = iRivalRankRecommendResponse.getRivalsExtra();
        this.G |= 1;
        this.L = iRivalRankRecommendResponse.getAutoMatchInfo();
        ml1(pair.getSecond().LIZJ);
        IRivalRankRecommendResponse iRivalRankRecommendResponse2 = pair.getSecond().LIZJ;
        this.R.setValue(new C173X(iRivalRankRecommendResponse2.getAutoMatchInfo(), iRivalRankRecommendResponse2.isNewPkAnchor()));
        this.f4375X.setValue(pair);
        this.f4374O.setValue(xl1(iRivalRankRecommendResponse.getSubTabs()));
        ll1();
        jl1();
        if (!this.D) {
            IRivalRankSeasonInfo rankSeasonInfo2 = iRivalRankRecommendResponse.getRankSeasonInfo();
            if (rankSeasonInfo2 != null) {
                enableTab = rankSeasonInfo2.getEnableTab();
            } else {
                enableTab = false;
            }
            this.V.setValue(Boolean.valueOf(enableTab));
            MutableLiveData<Boolean> mutableLiveData = this.U;
            if (!enableTab || (rankSeasonInfo = iRivalRankRecommendResponse.getRankSeasonInfo()) == null || !rankSeasonInfo.isUnlockedRank()) {
                z = false;
            }
            mutableLiveData.setValue(Boolean.valueOf(z));
        } else {
            this.T.setValue(iRivalRankRecommendResponse.getPopInfo());
        }
        if (hl1() != null && (c210174176jFl1 = C176R.fl1()) != null) {
            long j = c210174176jFl1.LIZJ;
            if (j > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                HashMap map = new HashMap();
                map.put("pk_load_duration", String.valueOf(jCurrentTimeMillis));
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_panel_time", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
        }
        C210174176j c210174176jFl12 = C176R.fl1();
        if (c210174176jFl12 != null) {
            c210174176jFl12.LIZJ = 0L;
        }
        if (hl1() != null) {
            C176Q.LIZJ(IRivalRankRecommendResponse.LoadType.Other.ordinal(), pair.getSecond().LIZLLL, pair.getFirst());
        }
        C210174176j c210174176jFl13 = C176R.fl1();
        if (c210174176jFl13 != null) {
            C210174176j.LJIIIZ(IRivalRankRecommendResponse.LoadType.Other.ordinal(), c210174176jFl13, pair.getFirst());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void yl1(com.bytedance.android.livesdk.link.model.IPkSubTabKey r9) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C176O.yl1(com.bytedance.android.livesdk.link.model.IPkSubTabKey):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tl1(kotlin.Pair<java.lang.String, X.C210175176k> r16) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C176O.tl1(kotlin.Pair):void");
    }

    public final boolean kl1(int i, String str) {
        if ((this.G & i) != i) {
            return true;
        }
        if (i == 2 && !Intrinsics.areEqual(str, "init") && !Intrinsics.areEqual(str, "cache")) {
            return true;
        }
        if (!Intrinsics.areEqual(str, "timer") && !Intrinsics.areEqual(str, "init") && !Intrinsics.areEqual(str, "cache")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.CharSequence] */
    public final void Al1(IGroupRivals iGroupRivals, long j) {
        String groupName;
        boolean z;
        String ownerUserIdString;
        HashSet hashSet;
        List<IBattleRival> rivals;
        int i;
        int i2;
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        List<IBattleRival> sortRivals = iGroupRivals.getSortRivals();
        if (sortRivals != null || (sortRivals = iGroupRivals.getRivals()) != null) {
            if (TextUtils.isEmpty(iGroupRivals.getGroupName())) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119c23);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                groupName = strLJJIII;
            } else {
                groupName = iGroupRivals.getGroupName();
            }
            boolean z2 = false;
            String titleName = groupName;
            if (sl1()) {
                IText groupInfo = iGroupRivals.getGroupInfo();
                if (groupInfo != null) {
                    ?? NG0 = ((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).nG0(groupInfo);
                    titleName = NG0;
                    if (NG0 == 0) {
                        titleName = "";
                    }
                } else {
                    String strValueOf = String.valueOf(sortRivals.size());
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11aa87);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    String str = String.format(strLJJIII2, Arrays.copyOf(new Object[]{strValueOf}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), 6, strValueOf.length() + 6, 17);
                    titleName = spannableStringBuilder;
                }
            }
            MutableLiveData<List<Object>> mutableLiveData = this.N;
            String imprId = iGroupRivals.getImprId();
            if (!sl1() && sortRivals.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            Intrinsics.checkNotNullParameter(titleName, "titleName");
            ArrayList arrayList = new ArrayList();
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
            if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            String strValueOf2 = String.valueOf(ownerUserIdString);
            if (z) {
                AnonymousClass1779 anonymousClass1779 = new AnonymousClass1779();
                anonymousClass1779.LIZ = titleName;
                anonymousClass1779.LIZJ = false;
                arrayList.add(anonymousClass1779);
            }
            C210166176b c210166176bDl1 = C176R.dl1();
            if (c210166176bDl1 != null) {
                hashSet = (HashSet) c210166176bDl1.h.getValue();
                if (hashSet != null) {
                    hashSet.clear();
                }
            } else {
                hashSet = null;
            }
            int size = sortRivals.size();
            Iterator it = sortRivals.iterator();
            int i3 = 0;
            int i4 = 0;
            boolean z3 = false;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int i5 = i3 + 1;
                IBattleRival iBattleRival = (IBattleRival) it.next();
                if (iBattleRival.getRoom().getOwnerUserIdString() != null && hashSet != null) {
                    hashSet.add(iBattleRival.getRoom().getOwnerUserIdString());
                }
                if (!this.a && i3 == (i2 = this.b) && i2 < size) {
                    arrayList.add(Yk1(z2));
                    break;
                }
                if (iBattleRival.getServerInviteType() == 105) {
                    i = 105;
                } else {
                    i = 1;
                }
                C210148175j c210148175jZk1 = C176R.Zk1(i, j, iBattleRival, imprId);
                c210148175jZk1.LJIILLIIL = i4;
                c210148175jZk1.LJIIIIZZ = false;
                if (iBattleRival.getServerInviteType() == 105 && !((HashSet) AnonymousClass1768.LJJLIIIIJ.getValue(null, AnonymousClass1768.LIZ[58])).contains(strValueOf2) && !z3) {
                    c210148175jZk1.LJIILL = true;
                    z3 = true;
                }
                arrayList.add(c210148175jZk1);
                i4++;
                i3 = i5;
                z2 = false;
            }
            if (this.a) {
                arrayList.add(Yk1(true));
            }
            AnonymousClass1779 value2 = this.W.getValue();
            if (value2 != null) {
                IGroupRivals iGroupRivals2 = this.M;
                if (((iGroupRivals2 != null && (rivals = iGroupRivals2.getSortRivals()) != null) || (rivals = iGroupRivals.getRivals()) != null) && !rivals.isEmpty()) {
                    value2.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119c62);
                }
                arrayList.add(value2);
            }
            mutableLiveData.setValue(arrayList);
        }
    }

    public static void ol1(final C176O c176o, final String activityId, final String source, final int i) {
        String str;
        String str2;
        Observable map;
        c176o.getClass();
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(source, "source");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zAreEqual = Intrinsics.areEqual(source, "init");
        if (Intrinsics.areEqual(source, "init")) {
            str = "";
        } else {
            str = "common_pk";
        }
        InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
        int iLIZ = C0Q6Q.LIZ.LIZ();
        if (Intrinsics.areEqual(source, "timer")) {
            str2 = "cache";
        } else {
            str2 = "ai";
            if (!Intrinsics.areEqual(source, "ai")) {
                str2 = "";
            }
        }
        Observable observableLJIIJJI = interfaceC20981816wvLIZ.LJIIJJI(5, str, activityId, iLIZ, 0, i, zAreEqual ? 1 : 0, "", str2);
        if (observableLJIIJJI != null && (map = observableLJIIJJI.map(new AFunctionS475S0100000_43((Object) new AObjectS65S1100000_43(c176o, activityId, 10), 87))) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = map.compose(new C945080aal());
            if (observableCompose != null) {
                observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.176U
                    public final /* synthetic */ int d = 5;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) throws JSONException {
                        ExtraResponse extraResponse;
                        IRivalRankRecommendResponse iRivalRankRecommendResponse;
                        InterfaceC1162304Zu interfaceC1162304Zu;
                        long j = jCurrentTimeMillis;
                        int i2 = i;
                        C176O c176o2 = c176o;
                        int i3 = this.d;
                        String str3 = source;
                        String str4 = activityId;
                        Pair pair = (Pair) obj;
                        C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
                        if (c20924616nhLJIILLIIL != null) {
                            C20924616nh.LJIJ(c20924616nhLJIILLIIL, "battle/rivals/recommend", System.currentTimeMillis() - j, i2, 0, null, 24);
                        }
                        if (pair != null && (extraResponse = (ExtraResponse) pair.getFirst()) != null && (iRivalRankRecommendResponse = (IRivalRankRecommendResponse) extraResponse.LIZJ) != null) {
                            c176o2.Z.setValue(iRivalRankRecommendResponse);
                            if (i3 == 5) {
                                Pair<String, C210175176k> pair2 = TuplesKt.to(str3, new C210175176k(i2, str4, iRivalRankRecommendResponse, j, System.currentTimeMillis(), null));
                                c176o2.tl1(pair2);
                                c176o2.wl1(pair2);
                                c176o2.ul1(pair2);
                                c176o2.P.setValue(Boolean.TRUE);
                                c176o2.S.setValue(iRivalRankRecommendResponse.getRankSeasonInfo());
                                C210166176b c210166176bDl1 = C176R.dl1();
                                if (c210166176bDl1 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c210166176bDl1.o.LIZ(c210166176bDl1, C210166176b.f4389t[5])) != null) {
                                    interfaceC1162304Zu.setValue(pair2);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), new AConsumerS130S0100000_43((Object) new AObjectS1S0001100_43(i, jCurrentTimeMillis, 0), 512));
            }
        }
    }

    @Override // X.InterfaceC210188176x
    public final /* bridge */ /* synthetic */ void onInvite(IRoom iRoom, int i, IRivalExtraInfo iRivalExtraInfo, int i2, IBattleRival iBattleRival, List list, int i3, int i4, String str, HashMap map, Boolean bool) {
        vl1(iRoom, i, iRivalExtraInfo, i2, iBattleRival, list, i3, i4, str, map, bool.booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vl1(IRoom targetRoom, int i, IRivalExtraInfo iRivalExtraInfo, int i2, IBattleRival iBattleRival, List<IBattleRivalTag> list, int i3, int i4, String str, HashMap<String, String> logMap, boolean z) {
        IRoom iRoomBl1;
        InterfaceC20941316qO interfaceC20941316qO;
        List<IBaseUser> listLLILII;
        C173U c173uLJJJ;
        String battleAttachedInfo;
        long jLIZ;
        IBattleConfigSetting iBattleConfigSetting;
        String strLIZ;
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        String secUid;
        C20982316x0 c20982316x0LJI;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (this.p || (iRoomBl1 = bl1()) == null) {
            return;
        }
        if (C170G.LIZ) {
            Preference preference = AnonymousClass1768.LJJLL;
            KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
            if (!((Boolean) preference.getValue(null, kPropertyArr[70])).booleanValue()) {
                C21198317qk.LIZ(R.string.__res_0x7f118f1a, 0);
                preference.setValue(null, kPropertyArr[70], Boolean.TRUE);
            }
        } else {
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null && c20903316kGLJJJJIZL.LJIJJ() && (interfaceC20941316qO = (InterfaceC20941316qO) this.H0.getValue()) != null && (listLLILII = interfaceC20941316qO.LLILII()) != null && listLLILII.size() == 1) {
                Preference preference2 = AnonymousClass1768.LJJLIIIJ;
                KProperty<?>[] kPropertyArr2 = AnonymousClass1768.LIZ;
                int iIntValue = ((Number) preference2.getValue(null, kPropertyArr2[59])).intValue();
                if (iIntValue < 2) {
                    C21198317qk.LIZ(R.string.__res_0x7f11aaa5, 0);
                    preference2.setValue(null, kPropertyArr2[59], Integer.valueOf(iIntValue + 1));
                }
            }
        }
        C173U c173uLJJJ2 = C20901916k2.LJJJ();
        if (c173uLJJJ2 != null && c173uLJJJ2.LIZJ(i, 0, targetRoom.getOwnerUserIdString()) && (c173uLJJJ = C20901916k2.LJJJ()) != null && c173uLJJJ.LIZ(i, targetRoom.getOwnerUserIdString())) {
            C20982316x0 c20982316x0LJI2 = C20901916k2.LJI();
            if (c20982316x0LJI2 != null && c20982316x0LJI2.LJI && (c20982316x0LJI = C20901916k2.LJI()) != null) {
                c20982316x0LJI.LIZIZ(AutoMatchSource.Manual);
            }
            iRoomBl1.getId();
            AnonymousClass1768.LJIIJ();
            AnonymousClass1768.LJII();
            String str2 = "";
            if (iBattleRival == null) {
                battleAttachedInfo = "";
            } else {
                battleAttachedInfo = iBattleRival.getBattleAttachedInfo();
            }
            C210164175z c210164175zGl1 = gl1();
            if (c210164175zGl1 != null) {
                jLIZ = c210164175zGl1.LIZ();
            } else {
                jLIZ = 0;
            }
            Intrinsics.checkNotNullParameter(targetRoom, "targetRoom");
            if (!this.p) {
                this.o = targetRoom;
                this.p = true;
                this.q = targetRoom.getOwnerUserIdString();
                this.E = iRivalExtraInfo;
                this.F = i2;
                this.f4373J.setValue(Boolean.TRUE);
                if (z) {
                    iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                    iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.SeasonRank.getType());
                } else {
                    iBattleConfigSetting = null;
                }
                IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
                if (iPKLinkBizDataServiceLJJJI != null) {
                    long id = targetRoom.getId();
                    IBaseUser owner = targetRoom.getOwner();
                    if (owner == null || (strLIZ = C1639270seQ.LIZ(owner)) == null) {
                        strLIZ = "";
                    }
                    IBaseUser owner2 = targetRoom.getOwner();
                    if (owner2 != null && (secUid = owner2.getSecUid()) != null) {
                        str2 = secUid;
                    }
                    String strLJIIJ = AnonymousClass1768.LJIIJ();
                    int iLJII = AnonymousClass1768.LJII();
                    Intrinsics.checkNotNull("");
                    C20939916qA c20939916qALJII = C20901916k2.LJII();
                    if (c20939916qALJII != null) {
                        iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qALJII, C20932316ow.LIZJ, null, str, String.valueOf(i4 + 1), null, null, 112);
                    } else {
                        iClientAttachedInfoLIZIZ = null;
                    }
                    iPKLinkBizDataServiceLJJJI.mK(targetRoom, id, strLIZ, str2, 0, i, new C20940916qK(list, strLJIIJ, iLJII, "", 0, iBattleConfigSetting, battleAttachedInfo, i4, jLIZ, iClientAttachedInfoLIZIZ, null, logMap, 2048));
                }
            }
            C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
            if (c20955616shLJJJLIIL != null) {
                c20955616shLJJJLIIL.LIZIZ(i3);
            }
        }
    }
}
