package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.AbstractC20871316f6;
import X.AbstractC20930516oe;
import X.C0ZSE;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1419670mwE;
import X.C17AR;
import X.C20871116f4;
import X.C20871616f9;
import X.C20872716fK;
import X.C20875416fl;
import X.C20883016gz;
import X.C20883916h8;
import X.C20884316hC;
import X.C20885516hO;
import X.C20885616hP;
import X.C20889416i1;
import X.C20893216id;
import X.C20894116im;
import X.C20900316jm;
import X.C20936016pX;
import X.C20951916s6;
import X.C20953416sL;
import X.C21034117Cu;
import X.C21120817eF;
import X.C21198317qk;
import X.C21223317um;
import X.C658270Pl8;
import X.C906450ZaS;
import X.C907440Zc3;
import X.InterfaceC1641590siA;
import X.InterfaceC20867216eR;
import X.InterfaceC20875316fk;
import X.InterfaceC20880116gW;
import X.InterfaceC20883516h4;
import X.InterfaceC20883616h5;
import X.InterfaceC20886316hW;
import X.InterfaceC20887716hk;
import X.InterfaceC20896516jA;
import X.InterfaceC20899116ja;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20908616l7;
import X.InterfaceC20912116lg;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS104S1100000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.livesdk.link.model.ILinkerLeaveContent;
import com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class MultiAudienceOtherComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final InterfaceC1641590siA b;
    public final C20893216id c;
    public final InterfaceC20896516jA d;
    public final C20883916h8 e;
    public final C20885516hO f;
    public final C20883016gz g;
    public final C20894116im h;
    public final String i;
    public final CompositeDisposable j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f6132m;
    public long n;
    public long o;
    public long p;
    public boolean q;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.i;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.a;
    }

    public final void LIZJ() {
        InterfaceC20875316fk interfaceC20875316fkE0;
        Map<String, String> mapGV;
        if (this.p != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("link_game_name_duration_landscape", String.valueOf((System.currentTimeMillis() - this.p) / 1000));
            linkedHashMap.put("connection_type", "anchor");
            linkedHashMap.put("anchor_cnt", String.valueOf(this.k));
            linkedHashMap.put("anchor_connect_status", "2");
            linkedHashMap.put("from_multi_anchor", ProfileManager.VERSION);
            linkedHashMap.put("linkmic_scene", "7");
            C20900316jm.LJJJIL(this).LJIIIZ(linkedHashMap);
            String string = this.c.Zk1().getValue().toString();
            String str = "";
            if (string == null) {
                string = "";
            }
            linkedHashMap.put("unload_source", string);
            linkedHashMap.put("user_id", String.valueOf(C20900316jm.LJJLIIIJLJLI(this).LJ()));
            String strValueOf = String.valueOf(this.c.getChannelId().getValue().longValue());
            if (strValueOf != null) {
                str = strValueOf;
            }
            linkedHashMap.put("channel_id", str);
            InterfaceC20900516jo interfaceC20900516jo = this.a;
            if (interfaceC20900516jo != null && (interfaceC20875316fkE0 = interfaceC20900516jo.E0()) != null && (mapGV = interfaceC20875316fkE0.GV()) != null && (!mapGV.isEmpty())) {
                for (Object obj : mapGV.keySet()) {
                    linkedHashMap.put(obj, String.valueOf(mapGV.get(obj)));
                }
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            C20900316jm.LJIJJ(this).LJIIL(c20936016pX);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_cg_pk_game_landscape_duration", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        this.p = 0L;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        LiveData<List<InterfaceC20899116ja>> liveDataEi;
        this.q = false;
        this.j.clear();
        this.a.LLJJIJIL().dl0(true);
        DisposableKt.bind(this.c.YN0().onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 472)), this.j);
        C21223317um.LJ("ttlive_anchor_link", "MultiLinkAudienceWidget onDestroy", null);
        if (!C20900316jm.LJIILL(this).LIZIZ) {
            if (this.n > 0) {
                this.o += System.currentTimeMillis() - this.n;
                this.n = 0L;
            }
            LIZ(this.o, null);
        }
        Disposable disposable = this.g.LIZIZ.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        C20875416fl c20875416flLJIILL = C20900316jm.LJIILL(this);
        boolean z = C20900316jm.LJIILL(this).LIZIZ;
        long j = this.o;
        if (!z) {
            c20875416flLJIILL.LJ = 0L;
            c20875416flLJIILL.LJI = 0L;
        } else {
            c20875416flLJIILL.LJI += j;
        }
        c20875416flLJIILL.LIZLLL = false;
        MultiEnterRoomTracer multiEnterRoomTracerLJJJIL = C20900316jm.LJJJIL(this);
        multiEnterRoomTracerLJJJIL.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset source=");
        sb.append(multiEnterRoomTracerLJJJIL.LIZIZ);
        C21223317um.LJ("MultiEnterRoomTracer", StringBuilderCache.release(sb), null);
        multiEnterRoomTracerLJJJIL.LIZIZ = null;
        multiEnterRoomTracerLJJJIL.LIZJ = false;
        multiEnterRoomTracerLJJJIL.LJII = 0L;
        multiEnterRoomTracerLJJJIL.LJIIIIZZ = 0L;
        multiEnterRoomTracerLJJJIL.LJIIIZ = 0L;
        multiEnterRoomTracerLJJJIL.LJIIJJI = 0L;
        multiEnterRoomTracerLJJJIL.LJIIL = 0L;
        multiEnterRoomTracerLJJJIL.LJJIII = false;
        multiEnterRoomTracerLJJJIL.LJJIIJ = Boolean.FALSE;
        multiEnterRoomTracerLJJJIL.LJIIJ = 0L;
        multiEnterRoomTracerLJJJIL.LJIILIIL = 0L;
        multiEnterRoomTracerLJJJIL.LJIILJJIL = 0L;
        multiEnterRoomTracerLJJJIL.LJIILL = 0L;
        multiEnterRoomTracerLJJJIL.LJIILLIIL = 0L;
        multiEnterRoomTracerLJJJIL.LJJIFFI = 0L;
        multiEnterRoomTracerLJJJIL.LJIJI = false;
        multiEnterRoomTracerLJJJIL.LJIJJ = false;
        multiEnterRoomTracerLJJJIL.LJJI = MultiEnterRoomTracer.FirstSeiType.Empty;
        multiEnterRoomTracerLJJJIL.LJIL = false;
        multiEnterRoomTracerLJJJIL.LJI = 0L;
        multiEnterRoomTracerLJJJIL.LJJII = 0L;
        multiEnterRoomTracerLJJJIL.LJJ = null;
        multiEnterRoomTracerLJJJIL.LIZLLL = 0L;
        multiEnterRoomTracerLJJJIL.LJ = 0L;
        multiEnterRoomTracerLJJJIL.LJFF = 0L;
        multiEnterRoomTracerLJJJIL.LJIIZILJ = 0L;
        multiEnterRoomTracerLJJJIL.LJIJ = 0L;
        this.f.LIZ();
        C20884316hC.LIZJ("default");
        C20883916h8 c20883916h8 = this.e;
        InterfaceC20908616l7 interfaceC20908616l7 = c20883916h8.e;
        if (interfaceC20908616l7 != null && (liveDataEi = interfaceC20908616l7.ei()) != null) {
            liveDataEi.removeObserver(c20883916h8.f);
        }
        C20953416sL c20953416sLLJJLJ = C20900316jm.LJJLJ(this);
        if (c20953416sLLJJLJ != null) {
            c20953416sLLJJLJ.fl1();
        }
        C20900316jm.LJJIJLIJ(this).LIZ();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        String strRelease;
        long j;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        AbstractC20871316f6 abstractC20871316f6;
        long j2;
        Disposable disposableSubscribe;
        LiveData<List<InterfaceC20899116ja>> liveDataEi;
        LiveData<AbstractC20930516oe> liveDataN61;
        Disposable disposableLIZLLL;
        C20872716fK c20872716fKLLJLL;
        this.q = true;
        MultiEnterRoomTracer multiEnterRoomTracerLJJJIL = C20900316jm.LJJJIL(this);
        multiEnterRoomTracerLJJJIL.getClass();
        multiEnterRoomTracerLJJJIL.LJIIIIZZ = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiLinkLoaded source=");
        sb.append(multiEnterRoomTracerLJJJIL.LIZIZ);
        sb.append(' ');
        InterfaceC20901816k1 interfaceC20901816k1 = multiEnterRoomTracerLJJJIL.LIZ;
        if (interfaceC20901816k1 != null && (c20872716fKLLJLL = interfaceC20901816k1.LLJLL()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("EnterRoomOpt: switch=");
            sb2.append(((Boolean) c20872716fKLLJLL.LIZ.getValue()).booleanValue());
            sb2.append(' ');
            InterfaceC20880116gW interfaceC20880116gW = (InterfaceC20880116gW) c20872716fKLLJLL.LIZIZ.getValue();
            Intrinsics.checkNotNullParameter(interfaceC20880116gW, "<this>");
            StringBuilder sb3 = new StringBuilder("AnchorLinkEnterRoomOptConfig{");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("sync_load=");
            sb4.append(interfaceC20880116gW.getSyncLoadControlWidget());
            sb4.append(',');
            sb3.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("preload_list=");
            sb5.append(interfaceC20880116gW.getPreloadLinkmicList());
            sb5.append(',');
            sb3.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("delay_load_widget=");
            sb6.append(interfaceC20880116gW.getDelayLoadLinkWidget());
            sb3.append(StringBuilderCache.release(sb6));
            sb3.append("}");
            String string = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb2.append(string);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        sb.append(strRelease);
        C21223317um.LJ("MultiEnterRoomTracer", StringBuilderCache.release(sb), null);
        multiEnterRoomTracerLJJJIL.LJIJI = false;
        C20875416fl c20875416flLJIILL = C20900316jm.LJIILL(this);
        if (c20875416flLJIILL.LIZLLL) {
            c20875416flLJIILL.LJ = c20875416flLJIILL.LIZJ;
            c20875416flLJIILL.LIZJ = 0L;
        } else {
            c20875416flLJIILL.LJ = System.currentTimeMillis();
            c20875416flLJIILL.LJI = 0L;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("MultiLinkAudienceWidget onCreate channelId:");
        C20871616f9 c20871616f9LJJJI = C20900316jm.LJJJI(this);
        if (c20871616f9LJJJI != null) {
            j = c20871616f9LJJJI.LIZ;
        } else {
            j = 0;
        }
        sb7.append(j);
        sb7.append(" sei: ");
        C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb7), null);
        DisposableKt.bind(C20900316jm.LJJIIZ(this).LJ(new MultiAudienceOtherComponent$attach$1(this)), this.j);
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && (liveDataN61 = interfaceC20912116lgLJJL.n61()) != null && (disposableLIZLLL = C17AR.LIZLLL(liveDataN61, new MultiAudienceOtherComponent$attach$2(this))) != null) {
            DisposableKt.bind(disposableLIZLLL, this.j);
        }
        this.f6132m = System.currentTimeMillis();
        this.a.LLJJIJIL().dl0(false);
        InterfaceC20896516jA interfaceC20896516jA = this.d;
        MultiEnterRoomTracer multiEnterRoomTracerLJJJIL2 = C20900316jm.LJJJIL(this);
        Long value = interfaceC20896516jA.xh1().getValue();
        if (value != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = 0;
        }
        multiEnterRoomTracerLJJJIL2.LIZLLL = jLongValue;
        MultiEnterRoomTracer multiEnterRoomTracerLJJJIL3 = C20900316jm.LJJJIL(this);
        Long value2 = interfaceC20896516jA.IQ().getValue();
        if (value2 != null) {
            jLongValue2 = value2.longValue();
        } else {
            jLongValue2 = 0;
        }
        multiEnterRoomTracerLJJJIL3.LJ = jLongValue2;
        MultiEnterRoomTracer multiEnterRoomTracerLJJJIL4 = C20900316jm.LJJJIL(this);
        Long value3 = interfaceC20896516jA.sq0().getValue();
        if (value3 != null) {
            jLongValue3 = value3.longValue();
        } else {
            jLongValue3 = 0;
        }
        multiEnterRoomTracerLJJJIL4.LJFF = jLongValue3;
        MultiEnterRoomTracer multiEnterRoomTracerLJJJIL5 = C20900316jm.LJJJIL(this);
        multiEnterRoomTracerLJJJIL5.getClass();
        multiEnterRoomTracerLJJJIL5.LJIIIZ = System.currentTimeMillis();
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("multiLinkCreated source=");
        sb8.append(multiEnterRoomTracerLJJJIL5.LIZIZ);
        C21223317um.LJ("MultiEnterRoomTracer", StringBuilderCache.release(sb8), null);
        multiEnterRoomTracerLJJJIL5.LJI();
        C20884316hC.LIZJ("multi_linker");
        C20883916h8 c20883916h8 = this.e;
        c20883916h8.c = c20883916h8.b.U1();
        InterfaceC20908616l7 interfaceC20908616l7Q = c20883916h8.b.Q();
        c20883916h8.e = interfaceC20908616l7Q;
        if (interfaceC20908616l7Q != null && (liveDataEi = interfaceC20908616l7Q.ei()) != null) {
            liveDataEi.observeForever(c20883916h8.f);
        }
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
        if (interfaceC20887716hkLJJIFFI != null && interfaceC20887716hkLJJIFFI.ka()) {
            this.n = System.currentTimeMillis();
        }
        this.f.LIZIZ();
        this.a.LLJJIJIL().Ts("8");
        DisposableKt.bind(C17AR.LJII(this.a.Xi(), new MultiAudienceOtherComponent$attach$3(this)), this.j);
        DisposableKt.bind(this.a.gd(new MultiAudienceOtherComponent$attach$4(this), new MultiAudienceOtherComponent$attach$5(this)), this.j);
        Observable<Integer> observableKw = ((IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class)).Kw();
        if (observableKw != null && (disposableSubscribe = observableKw.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 236), 471))) != null) {
            DisposableKt.bind(disposableSubscribe, this.j);
        }
        C20871616f9 c20871616f9LJJJI2 = C20900316jm.LJJJI(this);
        if (c20871616f9LJJJI2 != null) {
            abstractC20871316f6 = c20871616f9LJJJI2.LIZIZ;
        } else {
            abstractC20871316f6 = null;
        }
        long jLIZIZ = C20951916s6.LIZ.LIZIZ();
        String value4 = this.d.Ar().getValue();
        if (value4 == null) {
            value4 = "";
        }
        if (value4.length() > 0) {
            MultiEnterRoomTracer multiEnterRoomTracerLJJJIL6 = C20900316jm.LJJJIL(this);
            multiEnterRoomTracerLJJJIL6.getClass();
            multiEnterRoomTracerLJJJIL6.LJJI = MultiEnterRoomTracer.FirstSeiType.InnerSei;
        }
        if (jLIZIZ != 0 && (abstractC20871316f6 instanceof C20871116f4) && !StringsKt__StringsKt.contains$default((CharSequence) value4, (CharSequence) "app_data", false, 2, (Object) null)) {
            C906450ZaS c906450ZaSBw0 = ((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).bw0();
            if (c906450ZaSBw0 == null) {
                C20900316jm.LJJJIL(this).LJJII = 10002L;
            } else if (System.currentTimeMillis() - C907440Zc3.LIZ(c906450ZaSBw0) >= jLIZIZ) {
                C20900316jm.LJJJIL(this).LJJII = 10001L;
            } else {
                RevSeiFrame value5 = this.a.KJ0().getValue();
                if (value5 != null && value5.LIZ() != null) {
                    C20900316jm.LJJJIL(this).LJIJJ = true;
                }
                String str = c906450ZaSBw0.LIZIZ;
                if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null)) {
                    MultiEnterRoomTracer multiEnterRoomTracerLJJJIL7 = C20900316jm.LJJJIL(this);
                    multiEnterRoomTracerLJJJIL7.getClass();
                    multiEnterRoomTracerLJJJIL7.LJJI = MultiEnterRoomTracer.FirstSeiType.PlayerSei;
                    value4 = str;
                } else {
                    MultiEnterRoomTracer multiEnterRoomTracerLJJJIL8 = C20900316jm.LJJJIL(this);
                    if (str == null) {
                        multiEnterRoomTracerLJJJIL8.LJJ = "";
                        multiEnterRoomTracerLJJJIL8.LJJII = 10005L;
                    } else {
                        multiEnterRoomTracerLJJJIL8.LJJ = str;
                        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null)) {
                            j2 = 10004;
                        } else {
                            j2 = 10003;
                        }
                        multiEnterRoomTracerLJJJIL8.LJJII = j2;
                    }
                }
            }
        }
        C21120817eF.LIZ(0L, false, true, new AObjectS104S1100000_43(this, value4, 3), 3);
        this.c.La().setValue(Boolean.valueOf(C21034117Cu.LIZIZ()));
        this.a.y().Ar().setValue("");
        C0ZSE.LIZ(this.c.La(), new AObjectS332S0100000_43(this, 237));
        this.a.LLJJIJIL().WA0();
    }

    /* renamed from: com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceOtherComponent$detach$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C20885616hP, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, MultiAudienceOtherComponent.class, "onAnchorLeave", "onAnchorLeave(Lcom/bytedance/android/live/revlink/impl/multianchor/vm/AnchorLeaveEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C20885616hP c20885616hP) {
            invoke2(c20885616hP);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C20885616hP p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            MultiAudienceOtherComponent multiAudienceOtherComponent = (MultiAudienceOtherComponent) this.receiver;
            multiAudienceOtherComponent.getClass();
            IBaseUser user = p0.LIZ.getUser();
            if (user != null) {
                if (multiAudienceOtherComponent.h.h.i.Ov0().LIZIZ()) {
                    ILinkerLeaveContent iLinkerLeaveContent = p0.LIZIZ;
                    if (iLinkerLeaveContent != null && iLinkerLeaveContent.getLeaveSource() == 1) {
                        return;
                    }
                    C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f118f09, user.getNickName()), 0);
                    return;
                }
                multiAudienceOtherComponent.h.h.bl1(user);
            }
        }
    }

    public final void onEvent(Integer num) {
        if (num != null) {
            num.intValue();
            String str = "";
            if (num.intValue() == 30) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("interact_function", "anchor_connect");
                linkedHashMap.put("anchor_status", "background");
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_suspend_reminder_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    InterfaceC20883616h5 interfaceC20883616h5Ji = this.a.ji();
                    String strLIZ = C20889416i1.LIZ(this, this.a.LLZLL());
                    if (strLIZ != null) {
                        str = strLIZ;
                    }
                    interfaceC20883616h5Ji.setStatus(str, false);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
            if (num.intValue() != 31) {
                return;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("interact_function", "anchor_connect");
            linkedHashMap2.put("anchor_status", "suspend");
            C1148580fsz c1148580fsz2 = new C1148580fsz();
            new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(linkedHashMap2);
            C20936016pX c20936016pX2 = new C20936016pX();
            c20936016pX2.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            c20936016pX2.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
            RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_anchor_suspend_reminder_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                InterfaceC20883616h5 interfaceC20883616h5Ji2 = this.a.ji();
                String strLIZ2 = C20889416i1.LIZ(this, this.a.LLZLL());
                if (strLIZ2 != null) {
                    str = strLIZ2;
                }
                interfaceC20883616h5Ji2.setStatus(str, true);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public final void LIZ(long j, String str) {
        long j2;
        InterfaceC20875316fk interfaceC20875316fkE0;
        Map<String, String> mapGV;
        InterfaceC20875316fk interfaceC20875316fkE02;
        if (C20900316jm.LJIILL(this).LJ > 0) {
            j2 = C20900316jm.LJIILL(this).LJ;
        } else {
            j2 = this.f6132m;
        }
        if (j2 != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis() - j2;
            if (jCurrentTimeMillis > j) {
                jCurrentTimeMillis -= j;
            }
            if (jCurrentTimeMillis > C20900316jm.LJIILL(this).LJI) {
                jCurrentTimeMillis -= C20900316jm.LJIILL(this).LJI;
            }
            if (jCurrentTimeMillis < 1000) {
                linkedHashMap.put("watch_connection_duration", String.valueOf(jCurrentTimeMillis / 1000.0f));
            } else {
                linkedHashMap.put("watch_connection_duration", String.valueOf(jCurrentTimeMillis / 1000));
            }
            linkedHashMap.put("connection_type", "anchor");
            linkedHashMap.put("anchor_cnt", String.valueOf(this.k));
            if (str == null) {
                int i = this.k;
                if (i <= 1) {
                    str = "2";
                } else {
                    str = String.valueOf(i);
                }
            }
            linkedHashMap.put("anchor_connect_status", str);
            linkedHashMap.put("from_multi_anchor", ProfileManager.VERSION);
            linkedHashMap.put("linkmic_scene", "7");
            C20900316jm.LJJJIL(this).LJIIIZ(linkedHashMap);
            String string = this.c.Zk1().getValue().toString();
            String str2 = "";
            if (string == null) {
                string = "";
            }
            linkedHashMap.put("unload_source", string);
            linkedHashMap.put("user_id", String.valueOf(C20900316jm.LJJLIIIJLJLI(this).LJ()));
            String strValueOf = String.valueOf(this.c.getChannelId().getValue().longValue());
            if (strValueOf != null) {
                str2 = strValueOf;
            }
            linkedHashMap.put("channel_id", str2);
            LIZJ();
            InterfaceC20900516jo interfaceC20900516jo = this.a;
            if (interfaceC20900516jo != null && (interfaceC20875316fkE0 = interfaceC20900516jo.E0()) != null && (mapGV = interfaceC20875316fkE0.GV()) != null) {
                if (!mapGV.isEmpty()) {
                    for (Object obj : mapGV.keySet()) {
                        linkedHashMap.put(obj, String.valueOf(mapGV.get(obj)));
                    }
                }
                InterfaceC20900516jo interfaceC20900516jo2 = this.a;
                if (interfaceC20900516jo2 != null && (interfaceC20875316fkE02 = interfaceC20900516jo2.E0()) != null && interfaceC20875316fkE02.fW() == IProfitGameStatusMessage.GameStatus.BizEnd.ordinal()) {
                    mapGV.clear();
                }
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            C20900316jm.LJIJJ(this).LJIIL(c20936016pX);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_watch_duration", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public MultiAudienceOtherComponent(InterfaceC20900516jo context, InterfaceC1641590siA messageService, C20893216id linkContext, InterfaceC20896516jA linkDataSet, C20883916h8 pkProfitReportService, C20885516hO multiPkScopeService, C20883016gz bizDataContext, C20894116im pkContextHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(linkContext, "linkContext");
        Intrinsics.checkNotNullParameter(linkDataSet, "linkDataSet");
        Intrinsics.checkNotNullParameter(pkProfitReportService, "pkProfitReportService");
        Intrinsics.checkNotNullParameter(multiPkScopeService, "multiPkScopeService");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(pkContextHolder, "pkContextHolder");
        this.a = context;
        this.b = messageService;
        this.c = linkContext;
        this.d = linkDataSet;
        this.e = pkProfitReportService;
        this.f = multiPkScopeService;
        this.g = bizDataContext;
        this.h = pkContextHolder;
        this.i = "MultiAudienceOtherComponent";
        this.j = new CompositeDisposable();
        this.k = 1;
        this.l = true;
    }
}
