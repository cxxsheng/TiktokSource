package X;

import Y.AObjectS159S0300000_43;
import Y.AObjectS345S0200000_43;
import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20974616vl implements InterfaceC20901616jz, InterfaceC20901816k1 {
    public final NextLiveData<Long> A;
    public final NextLiveData<C20977616wF> B;
    public final NextLiveData<AbstractC20975316vs> C;
    public Boolean D;
    public final String a;
    public final boolean b;
    public final long c;
    public final String d;
    public int e;
    public long f;
    public final Function0<Integer> g;
    public final Function0<Integer> h;
    public final LinkScope i;
    public final InterfaceC20901816k1 j;
    public final InterfaceC20968816up k;
    public final InterfaceC20888916hw l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1641590siA f4341m;
    public final InterfaceC1628390sMs n;
    public final InterfaceC20896516jA o;
    public final InterfaceC20897816jN p;
    public final InterfaceC20886116hU q;
    public final InterfaceC20921516nC r;
    public final InterfaceC20883616h5 s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<IRoom> f4342t;
    public final List<Function0<Unit>> u;
    public final List<Function0<Unit>> v;
    public final List<Function1<C0QFA, Unit>> w;
    public final AnchorLinkUserCenterV2 x;
    public final PublishSubject<C405730Fom> y;
    public final PublishSubject<Integer> z;

    @Override // X.InterfaceC20901816k1
    public C20924616nh A() {
        return this.j.A();
    }

    @Override // X.InterfaceC20901816k1
    public C20902216k5 A2() {
        return this.j.A2();
    }

    @Override // X.InterfaceC20901816k1
    public C20888016hn B() {
        return this.j.B();
    }

    @Override // X.InterfaceC20901816k1
    public MultiEnterRoomTracer B0() {
        return this.j.B0();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20935316pQ C2() {
        return this.j.C2();
    }

    @Override // X.InterfaceC20901816k1
    public C20912616ll D() {
        return this.j.D();
    }

    @Override // X.InterfaceC20901816k1
    public C20992216yb D0() {
        return this.j.D0();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20875316fk E0() {
        return this.j.E0();
    }

    @Override // X.InterfaceC20901816k1
    public C20875216fj F0() {
        return this.j.F0();
    }

    @Override // X.InterfaceC20901816k1
    public C20926816o3 F1() {
        return this.j.F1();
    }

    @Override // X.InterfaceC20901816k1
    public C20877916gA G1() {
        return this.j.G1();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20941316qO I0() {
        return this.j.I0();
    }

    @Override // X.InterfaceC20901816k1
    public C20901716k0 I2() {
        return this.j.I2();
    }

    @Override // X.InterfaceC20901816k1
    public C20923916na J() {
        return this.j.J();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC21046917Hs J1() {
        return this.j.J1();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20949216rf K() {
        return this.j.K();
    }

    @Override // X.InterfaceC20901816k1
    public C20881916go K1() {
        return this.j.K1();
    }

    @Override // X.InterfaceC20901816k1
    public C20926516o0 K2() {
        return this.j.K2();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20915016m9 L() {
        return this.j.L();
    }

    @Override // X.InterfaceC20901816k1
    public C20924116nc L2() {
        return this.j.L2();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20862716di LJJZZIII() {
        return this.j.LJJZZIII();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20952416sB LJLILLLLZI() {
        return this.j.LJLILLLLZI();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20932116ou LJLLLLLL() {
        return this.j.LJLLLLLL();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20920216mz LJZ() {
        return this.j.LJZ();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20945216r1 LLFII() {
        return this.j.LLFII();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20938316pu LLILIL() {
        return this.j.LLILIL();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20914916m8 LLJJJIL() {
        return this.j.LLJJJIL();
    }

    @Override // X.InterfaceC20901816k1
    public C20867916eY LLJJJJ() {
        return this.j.LLJJJJ();
    }

    @Override // X.InterfaceC20901816k1
    public C20898716jW LLJJL() {
        return this.j.LLJJL();
    }

    @Override // X.InterfaceC20901816k1
    public C20872716fK LLJLL() {
        return this.j.LLJLL();
    }

    @Override // X.InterfaceC20901816k1
    public C20901016jt LLJLLL() {
        return this.j.LLJLLL();
    }

    @Override // X.InterfaceC20901816k1
    public C20884516hE LLJZIJLIL() {
        return this.j.LLJZIJLIL();
    }

    @Override // X.InterfaceC20901816k1
    public C20955616sh LLLII() {
        return this.j.LLLII();
    }

    @Override // X.InterfaceC20901816k1
    public C20903316kG LLLIIII() {
        return this.j.LLLIIII();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20906416kl LLLIIL() {
        return this.j.LLLIIL();
    }

    @Override // X.InterfaceC20901816k1
    public C20926216nx LLLIILIL() {
        return this.j.LLLIILIL();
    }

    @Override // X.InterfaceC20901816k1
    public void LLLIZZ(C20901416jx c20901416jx) {
        this.j.LLLIZZ(c20901416jx);
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20902416k7 LLLJIL() {
        return this.j.LLLJIL();
    }

    @Override // X.InterfaceC20901816k1
    public C172S LLLJL() {
        return this.j.LLLJL();
    }

    @Override // X.InterfaceC20901816k1
    public <T extends C1627510sLS> T LLLLIIIILLL(Object obj, T dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        return (T) this.j.LLLLIIIILLL(obj, dataContext);
    }

    @Override // X.InterfaceC20901816k1
    public C20939416q5 LLLLIILLL() {
        return this.j.LLLLIILLL();
    }

    @Override // X.InterfaceC20901816k1
    public C20882316gs LLLLJ() {
        return this.j.LLLLJ();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20905916kg LLLLL() {
        return this.j.LLLLL();
    }

    @Override // X.InterfaceC20901816k1
    public C20953416sL LLLLLIL() {
        return this.j.LLLLLIL();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20973416vZ LLLLLJIL() {
        return this.j.LLLLLJIL();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20894716is LLLLLJLJLL() {
        return this.j.LLLLLJLJLL();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20882216gr LLLLLLLLL() {
        return this.j.LLLLLLLLL();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20879816gT LLLLLLLLLL() {
        return this.j.LLLLLLLLLL();
    }

    @Override // X.InterfaceC20901816k1
    public C20952116s8 LLLLLLZ() {
        return this.j.LLLLLLZ();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20893416if LLLLLLZZ() {
        return this.j.LLLLLLZZ();
    }

    @Override // X.InterfaceC20901816k1
    public C20937516pm LLLLLZ() {
        return this.j.LLLLLZ();
    }

    @Override // X.InterfaceC20901816k1
    public C210076172p LLLLLZIL() {
        return this.j.LLLLLZIL();
    }

    @Override // X.InterfaceC20901816k1
    public C20901216jv LLLLZ() {
        return this.j.LLLLZ();
    }

    @Override // X.InterfaceC20901816k1
    public C173U LLLLZI() {
        return this.j.LLLLZI();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20919816mv LLLLZIL() {
        return this.j.LLLLZIL();
    }

    @Override // X.InterfaceC20901816k1
    public C20880916ge LLLLZLL() {
        return this.j.LLLLZLL();
    }

    @Override // X.InterfaceC20901816k1
    public C20901416jx LLLZ() {
        this.j.LLLZ();
        return null;
    }

    @Override // X.InterfaceC20901816k1
    public C20877116g2 LLLZI() {
        return this.j.LLLZI();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC210069172i LLLZIIL() {
        return this.j.LLLZIIL();
    }

    @Override // X.InterfaceC20901816k1
    public C20913816lx LLLZIL() {
        return this.j.LLLZIL();
    }

    @Override // X.InterfaceC20901816k1
    public C20900916js LLLZLZ() {
        return this.j.LLLZLZ();
    }

    @Override // X.InterfaceC20901816k1
    public C20874016fX LLLZZ() {
        return this.j.LLLZZ();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20981816wv LLZ() {
        return this.j.LLZ();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20902316k6 LLZZ() {
        return this.j.LLZZ();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20983416xB LLZZJLIL() {
        return this.j.LLZZJLIL();
    }

    @Override // X.InterfaceC20901816k1
    public C20963816u1 M() {
        return this.j.M();
    }

    @Override // X.InterfaceC20901816k1
    public C20902716kA M1() {
        return this.j.M1();
    }

    @Override // X.InterfaceC20901816k1
    public C20903816kL N() {
        return this.j.N();
    }

    @Override // X.InterfaceC20901816k1
    public C20964516u8 N0() {
        return this.j.N0();
    }

    @Override // X.InterfaceC20901816k1
    public C20914616m5 N1() {
        return this.j.N1();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20887716hk O() {
        return this.j.O();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20872216fF O0() {
        return this.j.O0();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20964616u9 O1() {
        return this.j.O1();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20908616l7 Q() {
        return this.j.Q();
    }

    @Override // X.InterfaceC20901816k1
    public C20939916qA R1() {
        return this.j.R1();
    }

    @Override // X.InterfaceC20901816k1
    public C20874816ff S1() {
        return this.j.S1();
    }

    @Override // X.InterfaceC20901816k1
    public C20884716hG S2() {
        return this.j.S2();
    }

    @Override // X.InterfaceC20901816k1
    public C20992516ye U0() {
        return this.j.U0();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20912116lg U1() {
        return this.j.U1();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20891116iI U2() {
        return this.j.U2();
    }

    @Override // X.InterfaceC20901816k1
    public C20927016o5 X() {
        return this.j.X();
    }

    @Override // X.InterfaceC20901816k1
    public C20916716mQ X0() {
        return this.j.X0();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20971716vI Y() {
        return this.j.Y();
    }

    @Override // X.InterfaceC20901816k1
    public C20906016kh Y1() {
        return this.j.Y1();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20946916rI Z0() {
        return this.j.Z0();
    }

    @Override // X.InterfaceC20901816k1
    public C20910316lO a() {
        return this.j.a();
    }

    @Override // X.InterfaceC20901816k1
    public C20899316jc a0() {
        return this.j.a0();
    }

    @Override // X.InterfaceC20901816k1
    public C20920816n5 a1() {
        return this.j.a1();
    }

    @Override // X.InterfaceC20901816k1
    public C20982316x0 b0() {
        return this.j.b0();
    }

    @Override // X.InterfaceC20901816k1
    public C20953616sN b1() {
        return this.j.b1();
    }

    @Override // X.InterfaceC20901816k1
    public C0POM b2() {
        return this.j.b2();
    }

    @Override // X.InterfaceC20901816k1
    public C20950916rw c() {
        return this.j.c();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC210062172b c0() {
        return this.j.c0();
    }

    @Override // X.InterfaceC20901816k1
    public C20915516mE c1() {
        return this.j.c1();
    }

    @Override // X.InterfaceC20901816k1
    public C20921316nA c2() {
        return this.j.c2();
    }

    @Override // X.InterfaceC20901816k1
    public C20876516fw d1() {
        return this.j.d1();
    }

    @Override // X.InterfaceC20901816k1
    public C20934516pI e() {
        return this.j.e();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20919616mt g() {
        return this.j.g();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC2359281HGx g1() {
        return this.j.g1();
    }

    @Override // X.InterfaceC20901816k1
    public C20905416kb h() {
        return this.j.h();
    }

    @Override // X.InterfaceC20901816k1
    public C20902016k3 h0() {
        return this.j.h0();
    }

    @Override // X.InterfaceC20901816k1
    public C20900116jk i() {
        return this.j.i();
    }

    @Override // X.InterfaceC20901816k1
    public C20875616fn i2() {
        return this.j.i2();
    }

    @Override // X.InterfaceC20901816k1
    public C20875916fq j2() {
        return this.j.j2();
    }

    @Override // X.InterfaceC20901816k1
    public C20875416fl k0() {
        return this.j.k0();
    }

    @Override // X.InterfaceC20901816k1
    public C20866516eK k1() {
        return this.j.k1();
    }

    @Override // X.InterfaceC20901816k1
    public RevLinkMultiChannelDataContext k2() {
        return this.j.k2();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20970616v7 l2() {
        return this.j.l2();
    }

    @Override // X.InterfaceC20901816k1
    public IPKLinkBizDataService m() {
        return this.j.m();
    }

    @Override // X.InterfaceC20901816k1
    public C20902916kC n() {
        return this.j.n();
    }

    @Override // X.InterfaceC20901816k1
    public C210082172v n1() {
        return this.j.n1();
    }

    @Override // X.InterfaceC20901816k1
    public C20876916g0 n2() {
        return this.j.n2();
    }

    @Override // X.InterfaceC20901816k1
    public C20915716mG o2() {
        return this.j.o2();
    }

    @Override // X.C07VH
    public void onStart() {
    }

    @Override // X.C07VH
    public void onStop() {
    }

    @Override // X.InterfaceC20901816k1
    public C172M p0() {
        return this.j.p0();
    }

    @Override // X.InterfaceC20901816k1
    public C20898916jY p2() {
        return this.j.p2();
    }

    @Override // X.InterfaceC20901816k1
    public InterfaceC20907116ks q0() {
        return this.j.q0();
    }

    @Override // X.InterfaceC20901816k1
    public C20924516ng q1() {
        return this.j.q1();
    }

    @Override // X.InterfaceC20901816k1
    public C20901116ju r2() {
        return this.j.r2();
    }

    @Override // X.InterfaceC20901816k1
    public C20900016jj s0() {
        return this.j.s0();
    }

    @Override // X.InterfaceC20901816k1
    public C20876016fr s1() {
        return this.j.s1();
    }

    @Override // X.InterfaceC20901816k1
    public C20910916lU t2() {
        return this.j.t2();
    }

    @Override // X.InterfaceC20901816k1
    public C20884616hF u() {
        return this.j.u();
    }

    @Override // X.InterfaceC20901816k1
    public C20953516sM u0() {
        return this.j.u0();
    }

    @Override // X.InterfaceC20901816k1
    public C20893516ig u2() {
        return this.j.u2();
    }

    @Override // X.InterfaceC20901816k1
    public C20864316dy v() {
        return this.j.v();
    }

    @Override // X.InterfaceC20901816k1
    public IPkAudienceLoadService w2() {
        return this.j.w2();
    }

    @Override // X.InterfaceC20901816k1
    public C20866416eJ x() {
        return this.j.x();
    }

    @Override // X.InterfaceC20901816k1
    public C20939316q4 x1() {
        return this.j.x1();
    }

    @Override // X.InterfaceC20901816k1
    public C0POI z0() {
        return this.j.z0();
    }

    @Override // X.InterfaceC20901616jz
    public PublishSubject<C405730Fom> LJJIII() {
        return this.y;
    }

    @Override // X.InterfaceC20901616jz
    public AnchorLinkUserCenterV2 LJJLJLI() {
        return this.x;
    }

    @Override // X.InterfaceC20901616jz
    public InterfaceC20888916hw LLJJIJIL() {
        return this.l;
    }

    @Override // X.InterfaceC20901616jz
    public InterfaceC20897816jN LLLIIIIL() {
        return this.p;
    }

    @Override // X.InterfaceC20901616jz
    public Boolean LLLLIILL() {
        return this.D;
    }

    @Override // X.InterfaceC20901616jz
    public boolean LLLLLL() {
        return this.b;
    }

    @Override // X.InterfaceC20901616jz
    public String LLZLL() {
        return this.d;
    }

    @Override // X.InterfaceC20901616jz
    public NextLiveData<C20977616wF> W1() {
        return this.B;
    }

    public NextLiveData<Long> Xi() {
        return this.A;
    }

    public String Y5() {
        return this.a;
    }

    @Override // X.InterfaceC20901616jz
    public long getChannelID() {
        return this.f;
    }

    @Override // X.InterfaceC20901616jz
    public InterfaceC20921516nC getCommonService() {
        return this.r;
    }

    public InterfaceC1628390sMs getMessageManagerService() {
        return this.n;
    }

    public InterfaceC1641590siA getMessageService() {
        return this.f4341m;
    }

    public InterfaceC20886116hU getPerformanceMonitor() {
        return this.q;
    }

    @Override // X.InterfaceC20901616jz
    public long getRoomID() {
        return this.c;
    }

    @Override // X.InterfaceC20901616jz
    public int getScene() {
        return this.e;
    }

    public NextLiveData<AbstractC20975316vs> getUiLayout() {
        return this.C;
    }

    public InterfaceC20883616h5 ji() {
        return this.s;
    }

    public PublishSubject<Integer> m5() {
        return this.z;
    }

    @Override // X.InterfaceC20901616jz
    public InterfaceC20968816up n0() {
        return this.k;
    }

    @Override // X.InterfaceC20901616jz
    public InterfaceC20896516jA y() {
        return this.o;
    }

    public int LJIJJLI() {
        return this.g.invoke().intValue();
    }

    public int getContainerHeight() {
        return this.h.invoke().intValue();
    }

    @Override // X.InterfaceC20901616jz
    public IRoom getRoom() {
        return this.f4342t.invoke();
    }

    public final void LJFF() {
        LJIILL(Boolean.FALSE);
        Iterator<Function0<Unit>> it = this.v.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
    }

    public final void LJIIIIZZ() {
        LJIILL(Boolean.TRUE);
        Iterator<Function0<Unit>> it = this.u.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
    }

    public void LJIILJJIL(long j) {
        this.f = j;
    }

    public void LJIILL(Boolean bool) {
        this.D = bool;
    }

    public void LJIILLIIL(int i) {
        this.e = i;
    }

    public final void LJII(C0QFA c0qfa) {
        if (c0qfa == null) {
            return;
        }
        Iterator<Function1<C0QFA, Unit>> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().invoke(c0qfa);
        }
    }

    public final void LJIIZILJ(long j) {
        if (j == getChannelID()) {
            return;
        }
        LJIILJJIL(j);
        Xi().setValue(Long.valueOf(j));
    }

    @Override // X.InterfaceC20901616jz
    public Disposable f(Function1<? super C0QFA, Unit> change) {
        Intrinsics.checkNotNullParameter(change, "change");
        ((ArrayList) this.w).add(change);
        return Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(this, change, 13));
    }

    public Disposable D5(Function0<Unit> onResume) {
        Intrinsics.checkNotNullParameter(onResume, "onResume");
        ((ArrayList) this.u).add(onResume);
        if (Intrinsics.areEqual(LLLLIILL(), Boolean.TRUE)) {
            onResume.invoke();
        }
        return Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(this, onResume, 14));
    }

    public Disposable J4(Function0<Unit> onPause) {
        Intrinsics.checkNotNullParameter(onPause, "onPause");
        ((ArrayList) this.v).add(onPause);
        if (Intrinsics.areEqual(LLLLIILL(), Boolean.FALSE)) {
            onPause.invoke();
        }
        return Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(this, onPause, 12));
    }

    public static final Unit LJIIIZ(C20974616vl c20974616vl, Function0 function0) {
        ((ArrayList) c20974616vl.v).remove(function0);
        return Unit.INSTANCE;
    }

    public static final Unit LJIIJ(C20974616vl c20974616vl, Function0 function0) {
        ((ArrayList) c20974616vl.u).remove(function0);
        return Unit.INSTANCE;
    }

    public static final Unit LJIIJJI(C20974616vl c20974616vl, Function1 function1) {
        ((ArrayList) c20974616vl.w).remove(function1);
        return Unit.INSTANCE;
    }

    public Disposable gd(Function0<Unit> onResume, Function0<Unit> onPause) {
        Intrinsics.checkNotNullParameter(onResume, "onResume");
        Intrinsics.checkNotNullParameter(onPause, "onPause");
        ((ArrayList) this.u).add(onResume);
        ((ArrayList) this.v).add(onPause);
        Boolean boolLLLLIILL = LLLLIILL();
        if (Intrinsics.areEqual(boolLLLLIILL, Boolean.TRUE)) {
            onResume.invoke();
        } else if (Intrinsics.areEqual(boolLLLLIILL, Boolean.FALSE)) {
            onPause.invoke();
        }
        return Disposables.INSTANCE.fromAction(new AObjectS159S0300000_43(this, onResume, onPause, 4));
    }

    public static final Unit LJIILIIL(C20974616vl c20974616vl, Function0 function0, Function0 function02) {
        ((ArrayList) c20974616vl.u).remove(function0);
        ((ArrayList) c20974616vl.v).remove(function02);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20974616vl(String selfUID, boolean z, long j, String roomOwnerID, int i, long j2, Function0<Integer> containerWidthFn, Function0<Integer> containerHeightFn, LinkScope linkScope, InterfaceC20901816k1 linkInstanceService, InterfaceC20968816up lynxCentralService, InterfaceC20888916hw roomDataCenterService, InterfaceC1641590siA messageService, InterfaceC1628390sMs messageManagerService, InterfaceC20896516jA linkDataSet, InterfaceC20897816jN internalLinkService, InterfaceC20886116hU performanceMonitor, InterfaceC20921516nC commonService, InterfaceC20883616h5 windowService, Function0<? extends IRoom> roomFn) {
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2;
        Intrinsics.checkNotNullParameter(selfUID, "selfUID");
        Intrinsics.checkNotNullParameter(roomOwnerID, "roomOwnerID");
        Intrinsics.checkNotNullParameter(containerWidthFn, "containerWidthFn");
        Intrinsics.checkNotNullParameter(containerHeightFn, "containerHeightFn");
        Intrinsics.checkNotNullParameter(linkScope, "linkScope");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        Intrinsics.checkNotNullParameter(lynxCentralService, "lynxCentralService");
        Intrinsics.checkNotNullParameter(roomDataCenterService, "roomDataCenterService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        Intrinsics.checkNotNullParameter(linkDataSet, "linkDataSet");
        Intrinsics.checkNotNullParameter(internalLinkService, "internalLinkService");
        Intrinsics.checkNotNullParameter(performanceMonitor, "performanceMonitor");
        Intrinsics.checkNotNullParameter(commonService, "commonService");
        Intrinsics.checkNotNullParameter(windowService, "windowService");
        Intrinsics.checkNotNullParameter(roomFn, "roomFn");
        this.a = selfUID;
        this.b = z;
        this.c = j;
        this.d = roomOwnerID;
        this.e = i;
        this.f = j2;
        this.g = containerWidthFn;
        this.h = containerHeightFn;
        this.i = linkScope;
        this.j = linkInstanceService;
        this.k = lynxCentralService;
        this.l = roomDataCenterService;
        this.f4341m = messageService;
        this.n = messageManagerService;
        this.o = linkDataSet;
        this.p = internalLinkService;
        this.q = performanceMonitor;
        this.r = commonService;
        this.s = windowService;
        this.f4342t = roomFn;
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.w = new ArrayList();
        InterfaceC20941316qO interfaceC20941316qOI0 = linkInstanceService.I0();
        if ((interfaceC20941316qOI0 instanceof AnchorLinkUserCenterV2) && (anchorLinkUserCenterV2 = (AnchorLinkUserCenterV2) interfaceC20941316qOI0) != null) {
            this.x = anchorLinkUserCenterV2;
            PublishSubject<C405730Fom> publishSubjectCreate = PublishSubject.create();
            Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
            this.y = publishSubjectCreate;
            PublishSubject<Integer> publishSubjectCreate2 = PublishSubject.create();
            Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create()");
            this.z = publishSubjectCreate2;
            this.A = new NextLiveData<>();
            this.B = new NextLiveData<>();
            this.C = new NextLiveData<>();
            return;
        }
        throw new Error("null instance");
    }
}
