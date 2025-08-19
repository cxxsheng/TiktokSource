package X;

import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20974716vm implements InterfaceC20900716jq, InterfaceC20901616jz {
    public final C20974616vl a;
    public final boolean b;
    public final Map<Long, String> c;
    public final Map<Long, String> d;
    public final Map<Long, String> e;
    public final Map<Long, String> f;
    public InterfaceC20864116dw g;
    public InterfaceC20895316iy h;
    public final Function0<InterfaceC20938716py> i;
    public final InterfaceC20908316l4 j;
    public final InterfaceC20913016lp k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4343m;
    public boolean n;
    public final C14OB o;
    public final InterfaceC20894416ip p;
    public final InterfaceC20883616h5 q;
    public final NextLiveData<C967820bBR> r;
    public final NextLiveData<C0AKV> s;

    /* renamed from: t, reason: collision with root package name */
    public Function1<? super Boolean, Unit> f4344t;

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20924616nh A() {
        return this.a.A();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20902216k5 A2() {
        return this.a.A2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20888016hn B() {
        return this.a.B();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public MultiEnterRoomTracer B0() {
        return this.a.B0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20935316pQ C2() {
        return this.a.C2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20912616ll D() {
        return this.a.D();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20992216yb D0() {
        return this.a.D0();
    }

    @Override // X.InterfaceC20900716jq
    public Disposable D5(Function0<Unit> onResume) {
        Intrinsics.checkNotNullParameter(onResume, "onResume");
        return this.a.D5(onResume);
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20875316fk E0() {
        return this.a.E0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20875216fj F0() {
        return this.a.F0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20926816o3 F1() {
        return this.a.F1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20877916gA G1() {
        return this.a.G1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20941316qO I0() {
        return this.a.I0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20901716k0 I2() {
        return this.a.I2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20923916na J() {
        return this.a.J();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC21046917Hs J1() {
        return this.a.J1();
    }

    @Override // X.InterfaceC20900716jq
    public Disposable J4(Function0<Unit> onPause) {
        Intrinsics.checkNotNullParameter(onPause, "onPause");
        return this.a.J4(onPause);
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20949216rf K() {
        return this.a.K();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20881916go K1() {
        return this.a.K1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20926516o0 K2() {
        return this.a.K2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20915016m9 L() {
        return this.a.L();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20924116nc L2() {
        return this.a.L2();
    }

    @Override // X.InterfaceC20900716jq
    public int LJIJJLI() {
        return this.a.LJIJJLI();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public PublishSubject<C405730Fom> LJJIII() {
        return this.a.LJJIII();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public AnchorLinkUserCenterV2 LJJLJLI() {
        return this.a.LJJLJLI();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20862716di LJJZZIII() {
        return this.a.LJJZZIII();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20952416sB LJLILLLLZI() {
        return this.a.LJLILLLLZI();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20932116ou LJLLLLLL() {
        return this.a.LJLLLLLL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20920216mz LJZ() {
        return this.a.LJZ();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20945216r1 LLFII() {
        return this.a.LLFII();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20938316pu LLILIL() {
        return this.a.LLILIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public InterfaceC20888916hw LLJJIJIL() {
        return this.a.LLJJIJIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20914916m8 LLJJJIL() {
        return this.a.LLJJJIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20867916eY LLJJJJ() {
        return this.a.LLJJJJ();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20898716jW LLJJL() {
        return this.a.LLJJL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20872716fK LLJLL() {
        return this.a.LLJLL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20901016jt LLJLLL() {
        return this.a.LLJLLL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20884516hE LLJZIJLIL() {
        return this.a.LLJZIJLIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20955616sh LLLII() {
        return this.a.LLLII();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20903316kG LLLIIII() {
        return this.a.LLLIIII();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public InterfaceC20897816jN LLLIIIIL() {
        return this.a.LLLIIIIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20906416kl LLLIIL() {
        return this.a.LLLIIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20926216nx LLLIILIL() {
        return this.a.LLLIILIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public void LLLIZZ(C20901416jx c20901416jx) {
        this.a.LLLIZZ(c20901416jx);
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20902416k7 LLLJIL() {
        return this.a.LLLJIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C172S LLLJL() {
        return this.a.LLLJL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public <T extends C1627510sLS> T LLLLIIIILLL(Object obj, T dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        return (T) this.a.LLLLIIIILLL(obj, dataContext);
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public Boolean LLLLIILL() {
        return this.a.LLLLIILL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20939416q5 LLLLIILLL() {
        return this.a.LLLLIILLL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20882316gs LLLLJ() {
        return this.a.LLLLJ();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20905916kg LLLLL() {
        return this.a.LLLLL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20953416sL LLLLLIL() {
        return this.a.LLLLLIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20973416vZ LLLLLJIL() {
        return this.a.LLLLLJIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20894716is LLLLLJLJLL() {
        return this.a.LLLLLJLJLL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public boolean LLLLLL() {
        return this.a.LLLLLL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20882216gr LLLLLLLLL() {
        return this.a.LLLLLLLLL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20879816gT LLLLLLLLLL() {
        return this.a.LLLLLLLLLL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20952116s8 LLLLLLZ() {
        return this.a.LLLLLLZ();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20893416if LLLLLLZZ() {
        return this.a.LLLLLLZZ();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20937516pm LLLLLZ() {
        return this.a.LLLLLZ();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C210076172p LLLLLZIL() {
        return this.a.LLLLLZIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20901216jv LLLLZ() {
        return this.a.LLLLZ();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C173U LLLLZI() {
        return this.a.LLLLZI();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20919816mv LLLLZIL() {
        return this.a.LLLLZIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20880916ge LLLLZLL() {
        return this.a.LLLLZLL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20901416jx LLLZ() {
        this.a.LLLZ();
        return null;
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20877116g2 LLLZI() {
        return this.a.LLLZI();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC210069172i LLLZIIL() {
        return this.a.LLLZIIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20913816lx LLLZIL() {
        return this.a.LLLZIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20900916js LLLZLZ() {
        return this.a.LLLZLZ();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20874016fX LLLZZ() {
        return this.a.LLLZZ();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20981816wv LLZ() {
        return this.a.LLZ();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public String LLZLL() {
        return this.a.LLZLL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20902316k6 LLZZ() {
        return this.a.LLZZ();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20983416xB LLZZJLIL() {
        return this.a.LLZZJLIL();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20963816u1 M() {
        return this.a.M();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20902716kA M1() {
        return this.a.M1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20903816kL N() {
        return this.a.N();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20964516u8 N0() {
        return this.a.N0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20914616m5 N1() {
        return this.a.N1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20887716hk O() {
        return this.a.O();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20872216fF O0() {
        return this.a.O0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20964616u9 O1() {
        return this.a.O1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20908616l7 Q() {
        return this.a.Q();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20939916qA R1() {
        return this.a.R1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20874816ff S1() {
        return this.a.S1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20884716hG S2() {
        return this.a.S2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20992516ye U0() {
        return this.a.U0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20912116lg U1() {
        return this.a.U1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20891116iI U2() {
        return this.a.U2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public NextLiveData<C20977616wF> W1() {
        return this.a.W1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20927016o5 X() {
        return this.a.X();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20916716mQ X0() {
        return this.a.X0();
    }

    @Override // X.InterfaceC20900716jq
    public NextLiveData<Long> Xi() {
        return this.a.Xi();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20971716vI Y() {
        return this.a.Y();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20906016kh Y1() {
        return this.a.Y1();
    }

    @Override // X.InterfaceC20900716jq
    public String Y5() {
        return this.a.Y5();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20946916rI Z0() {
        return this.a.Z0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20910316lO a() {
        return this.a.a();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20899316jc a0() {
        return this.a.a0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20920816n5 a1() {
        return this.a.a1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20982316x0 b0() {
        return this.a.b0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20953616sN b1() {
        return this.a.b1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C0POM b2() {
        return this.a.b2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20950916rw c() {
        return this.a.c();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC210062172b c0() {
        return this.a.c0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20915516mE c1() {
        return this.a.c1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20921316nA c2() {
        return this.a.c2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20876516fw d1() {
        return this.a.d1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20934516pI e() {
        return this.a.e();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public Disposable f(Function1<? super C0QFA, Unit> change) {
        Intrinsics.checkNotNullParameter(change, "change");
        return this.a.f(change);
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20919616mt g() {
        return this.a.g();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC2359281HGx g1() {
        return this.a.g1();
    }

    @Override // X.InterfaceC20900716jq
    public Disposable gd(Function0<Unit> onResume, Function0<Unit> onPause) {
        Intrinsics.checkNotNullParameter(onResume, "onResume");
        Intrinsics.checkNotNullParameter(onPause, "onPause");
        return this.a.gd(onResume, onPause);
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public long getChannelID() {
        return this.a.getChannelID();
    }

    @Override // X.InterfaceC20900716jq
    public int getContainerHeight() {
        return this.a.getContainerHeight();
    }

    @Override // X.InterfaceC20900716jq
    public InterfaceC1628390sMs getMessageManagerService() {
        return this.a.getMessageManagerService();
    }

    @Override // X.InterfaceC20900716jq
    public InterfaceC1641590siA getMessageService() {
        return this.a.getMessageService();
    }

    @Override // X.InterfaceC20900716jq
    public InterfaceC20886116hU getPerformanceMonitor() {
        return this.a.getPerformanceMonitor();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public IRoom getRoom() {
        return this.a.getRoom();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public long getRoomID() {
        return this.a.getRoomID();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public int getScene() {
        return this.a.getScene();
    }

    @Override // X.InterfaceC20900716jq
    public NextLiveData<AbstractC20975316vs> getUiLayout() {
        return this.a.getUiLayout();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20905416kb h() {
        return this.a.h();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20902016k3 h0() {
        return this.a.h0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20900116jk i() {
        return this.a.i();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20875616fn i2() {
        return this.a.i2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20875916fq j2() {
        return this.a.j2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20875416fl k0() {
        return this.a.k0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20866516eK k1() {
        return this.a.k1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public RevLinkMultiChannelDataContext k2() {
        return this.a.k2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20970616v7 l2() {
        return this.a.l2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public IPKLinkBizDataService m() {
        return this.a.m();
    }

    @Override // X.InterfaceC20900716jq
    public PublishSubject<Integer> m5() {
        return this.a.m5();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20902916kC n() {
        return this.a.n();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public InterfaceC20968816up n0() {
        return this.a.n0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C210082172v n1() {
        return this.a.n1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20876916g0 n2() {
        return this.a.n2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20915716mG o2() {
        return this.a.o2();
    }

    @Override // X.InterfaceC20900716jq, X.C07VH
    public void onStart() {
        this.a.onStart();
    }

    @Override // X.InterfaceC20900716jq, X.C07VH
    public void onStop() {
        this.a.onStop();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C172M p0() {
        return this.a.p0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20898916jY p2() {
        return this.a.p2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public InterfaceC20907116ks q0() {
        return this.a.q0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20924516ng q1() {
        return this.a.q1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20901116ju r2() {
        return this.a.r2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20900016jj s0() {
        return this.a.s0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20876016fr s1() {
        return this.a.s1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20910916lU t2() {
        return this.a.t2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20884616hF u() {
        return this.a.u();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20953516sM u0() {
        return this.a.u0();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20893516ig u2() {
        return this.a.u2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20864316dy v() {
        return this.a.v();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public IPkAudienceLoadService w2() {
        return this.a.w2();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20866416eJ x() {
        return this.a.x();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C20939316q4 x1() {
        return this.a.x1();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public InterfaceC20896516jA y() {
        return this.a.y();
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901816k1
    public C0POI z0() {
        return this.a.z0();
    }

    @Override // X.InterfaceC20900716jq
    public Map<Long, String> HZ() {
        return this.e;
    }

    @Override // X.InterfaceC20900716jq
    public InterfaceC20908316l4 It0() {
        return this.j;
    }

    @Override // X.InterfaceC20900716jq
    public Function1<Boolean, Unit> Kj0() {
        return this.f4344t;
    }

    public final C20974616vl LIZ() {
        return this.a;
    }

    public final NextLiveData<C0AKV> LIZIZ() {
        return this.s;
    }

    @Override // X.InterfaceC20900716jq
    public Map<Long, String> LJ() {
        return this.c;
    }

    @Override // X.InterfaceC20900716jq
    public Map<Long, String> WH() {
        return this.f;
    }

    @Override // X.InterfaceC20900716jq
    public NextLiveData<C967820bBR> Yx0() {
        return this.r;
    }

    @Override // X.InterfaceC20900716jq
    public boolean cI() {
        return this.n;
    }

    @Override // X.InterfaceC20900716jq
    public boolean f90() {
        return this.b;
    }

    @Override // X.InterfaceC20900716jq
    public Map<Long, String> fR0() {
        return this.d;
    }

    @Override // X.InterfaceC20900716jq, X.InterfaceC20901616jz
    public InterfaceC20894416ip getCommonService() {
        return this.p;
    }

    @Override // X.InterfaceC20900716jq
    public int getPreviewHeight() {
        return this.l;
    }

    @Override // X.InterfaceC20900716jq
    public InterfaceC20883616h5 ji() {
        return this.q;
    }

    @Override // X.InterfaceC20900716jq
    public InterfaceC20913016lp mj0() {
        return this.k;
    }

    @Override // X.InterfaceC20900716jq
    public boolean oE0() {
        return this.f4343m;
    }

    @Override // X.InterfaceC20900716jq
    public InterfaceC20895316iy q51() {
        return this.h;
    }

    @Override // X.InterfaceC20900716jq
    public C14OB uH() {
        return this.o;
    }

    @Override // X.InterfaceC20900716jq
    public InterfaceC20864116dw vP0() {
        return this.g;
    }

    @Override // X.InterfaceC20900716jq
    public String Gc1() {
        String interactId;
        IAnchorLinkUser guestInfo = LJJLJLI().getGuestInfo(LLZLL(), null);
        if (guestInfo == null || (interactId = guestInfo.getInteractId()) == null) {
            return "";
        }
        return interactId;
    }

    @Override // X.InterfaceC20900716jq
    public InterfaceC20938716py getLiveVideoClientFactory() {
        InterfaceC20938716py interfaceC20938716pyInvoke = this.i.invoke();
        if (interfaceC20938716pyInvoke != null) {
            return interfaceC20938716pyInvoke;
        }
        throw new Error("null instance");
    }

    public void LIZJ(boolean z) {
        this.f4343m = z;
    }

    public void LIZLLL(InterfaceC20864116dw interfaceC20864116dw) {
        this.g = interfaceC20864116dw;
    }

    public void LJFF(boolean z) {
        this.n = z;
    }

    public void LJII(InterfaceC20895316iy interfaceC20895316iy) {
        this.h = interfaceC20895316iy;
    }

    public void LJIIIIZZ(Function1<? super Boolean, Unit> function1) {
        this.f4344t = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20974716vm(C20974616vl baseContext, boolean z, Map<Long, String> map, Map<Long, String> map2, Map<Long, String> map3, Map<Long, String> map4, InterfaceC20864116dw interfaceC20864116dw, InterfaceC20895316iy interfaceC20895316iy, Function0<? extends InterfaceC20938716py> liveVideoClientFactoryGetter, InterfaceC20908316l4 frameRenderService, InterfaceC20913016lp dialogLaunchService, int i, boolean z2, boolean z3, C14OB rtcLinkerService, InterfaceC20894416ip commonService, InterfaceC20883616h5 windowService) {
        Intrinsics.checkNotNullParameter(baseContext, "baseContext");
        Intrinsics.checkNotNullParameter(liveVideoClientFactoryGetter, "liveVideoClientFactoryGetter");
        Intrinsics.checkNotNullParameter(frameRenderService, "frameRenderService");
        Intrinsics.checkNotNullParameter(dialogLaunchService, "dialogLaunchService");
        Intrinsics.checkNotNullParameter(rtcLinkerService, "rtcLinkerService");
        Intrinsics.checkNotNullParameter(commonService, "commonService");
        Intrinsics.checkNotNullParameter(windowService, "windowService");
        this.a = baseContext;
        this.b = z;
        this.c = map;
        this.d = map2;
        this.e = map3;
        this.f = map4;
        this.g = interfaceC20864116dw;
        this.h = interfaceC20895316iy;
        this.i = liveVideoClientFactoryGetter;
        this.j = frameRenderService;
        this.k = dialogLaunchService;
        this.l = i;
        this.f4343m = z2;
        this.n = z3;
        this.o = rtcLinkerService;
        this.p = commonService;
        this.q = windowService;
        this.r = new NextLiveData<>();
        this.s = new NextLiveData<>();
    }
}
