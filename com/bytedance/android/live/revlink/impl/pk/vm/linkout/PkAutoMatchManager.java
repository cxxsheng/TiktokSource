package com.bytedance.android.live.revlink.impl.pk.vm.linkout;

import X.AnonymousClass1768;
import X.C0POB;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C20872616fJ;
import X.C20887516hi;
import X.C20900016jj;
import X.C20974516vk;
import X.C20982116wy;
import X.C20982316x0;
import X.C20983516xC;
import X.C210030170v;
import X.C210148175j;
import X.C21223317um;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1487320ohL;
import X.InterfaceC1616790s4A;
import X.InterfaceC1641590siA;
import X.InterfaceC1702506eq;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20946916rI;
import X.InterfaceC20983216x9;
import X.InterfaceC20983316xA;
import X.InterfaceC20983416xB;
import X.InterfaceC20984416xL;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class PkAutoMatchManager implements InterfaceC20946916rI {
    public final InterfaceC20983316xA LIZ;
    public final InterfaceC20896516jA LIZIZ;
    public final InterfaceC1487320ohL LIZJ;
    public final InterfaceC20901816k1 LIZLLL;
    public final InterfaceC1641590siA LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public final CompositeDisposable LJIIIIZZ;
    public final PkAutoMatchDataContext LJIIIZ;
    public C210030170v LJIIJ;
    public final String LJIIJJI;
    public final AObjectS180S0100000_43 LJIIL;
    public final AObjectS180S0100000_43 LJIILIIL;
    public final AObjectS180S0100000_43 LJIILJJIL;

    @Override // X.InterfaceC20946916rI
    public final boolean LJ() {
        return this.LJI;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AutoMatchRequestSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AutoMatchRequestSource[] $VALUES;
        public static final AutoMatchRequestSource FromJsb;
        public static final AutoMatchRequestSource FromPkList;
        public static final AutoMatchRequestSource FromRecordList;
        public static final AutoMatchRequestSource FromSeasonRank;

        public static EnumEntries<AutoMatchRequestSource> getEntries() {
            return $ENTRIES;
        }

        public static AutoMatchRequestSource[] values() {
            return (AutoMatchRequestSource[]) $VALUES.clone();
        }

        static {
            AutoMatchRequestSource autoMatchRequestSource = new AutoMatchRequestSource("FromPkList", 0);
            FromPkList = autoMatchRequestSource;
            AutoMatchRequestSource autoMatchRequestSource2 = new AutoMatchRequestSource("FromRecordList", 1);
            FromRecordList = autoMatchRequestSource2;
            AutoMatchRequestSource autoMatchRequestSource3 = new AutoMatchRequestSource("FromJsb", 2);
            FromJsb = autoMatchRequestSource3;
            AutoMatchRequestSource autoMatchRequestSource4 = new AutoMatchRequestSource("FromSeasonRank", 3);
            FromSeasonRank = autoMatchRequestSource4;
            AutoMatchRequestSource[] autoMatchRequestSourceArr = {autoMatchRequestSource, autoMatchRequestSource2, autoMatchRequestSource3, autoMatchRequestSource4};
            $VALUES = autoMatchRequestSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(autoMatchRequestSourceArr);
        }

        public static AutoMatchRequestSource valueOf(String str) {
            return (AutoMatchRequestSource) Enum.valueOf(AutoMatchRequestSource.class, str);
        }

        public AutoMatchRequestSource(String str, int i) {
        }
    }

    @Override // X.InterfaceC20946916rI
    public final C20982116wy LIZIZ() {
        PkAutoMatchDataContext pkAutoMatchDataContext = this.LJIIIZ;
        if (pkAutoMatchDataContext != null) {
            return pkAutoMatchDataContext.p;
        }
        return null;
    }

    @Override // X.InterfaceC20946916rI
    public final NextLiveData<C210148175j> LJI() {
        NextLiveData<C210148175j> nextLiveData;
        PkAutoMatchDataContext pkAutoMatchDataContext = this.LJIIIZ;
        if (pkAutoMatchDataContext == null || (nextLiveData = pkAutoMatchDataContext.s) == null) {
            return new NextLiveData<>();
        }
        return nextLiveData;
    }

    public final C20900016jj LJIIJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZLLL;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.s0();
        }
        return null;
    }

    public final InterfaceC20983416xB LJIIJJI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZLLL;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLZZJLIL();
        }
        return null;
    }

    @Override // X.InterfaceC20946916rI
    public final void dismissDialog() {
        this.LIZ.LLZL();
        this.LJFF = false;
    }

    @Override // X.InterfaceC20946916rI
    public final List<InterfaceC20983216x9> getListeners() {
        C20982316x0 c20982316x0B0;
        PkAutoMatchDataContext pkAutoMatchDataContext = this.LJIIIZ;
        if (pkAutoMatchDataContext == null || (c20982316x0B0 = pkAutoMatchDataContext.b0()) == null) {
            return null;
        }
        return c20982316x0B0.LIZIZ;
    }

    @Override // X.InterfaceC20946916rI
    public final boolean isInviting() {
        PkAutoMatchDataContext pkAutoMatchDataContext = this.LJIIIZ;
        if (pkAutoMatchDataContext == null) {
            return false;
        }
        if (!pkAutoMatchDataContext.j && pkAutoMatchDataContext.s.getValue() == null) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Pair pairLIZ = C183P.LIZ(new AObjectS46S0000000_43(352));
        C210030170v c210030170v = (C210030170v) pairLIZ.getFirst();
        this.LJIIJ = c210030170v;
        if (c210030170v != null && (interfaceC1162204ZtZk1 = c210030170v.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.valueOf(AnonymousClass1768.LIZJ()));
        }
        C210030170v c210030170v2 = this.LJIIJ;
        if (c210030170v2 != null) {
            C183Q.LIZ("random_check_data_context", c210030170v2);
        }
        this.LJIIIIZZ.add((Disposable) pairLIZ.getSecond());
    }

    public final void LJIIL() {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        this.LJIIIIZZ.dispose();
        PkAutoMatchDataContext pkAutoMatchDataContext = this.LJIIIZ;
        if (pkAutoMatchDataContext != null && (mutableLiveData3 = pkAutoMatchDataContext.D) != null) {
            mutableLiveData3.removeObserver(this.LJIIL);
        }
        PkAutoMatchDataContext pkAutoMatchDataContext2 = this.LJIIIZ;
        if (pkAutoMatchDataContext2 != null && (mutableLiveData2 = pkAutoMatchDataContext2.B) != null) {
            mutableLiveData2.removeObserver(this.LJIILIIL);
        }
        PkAutoMatchDataContext pkAutoMatchDataContext3 = this.LJIIIZ;
        if (pkAutoMatchDataContext3 != null && (mutableLiveData = pkAutoMatchDataContext3.z) != null) {
            mutableLiveData.removeObserver(this.LJIILJJIL);
        }
        PkAutoMatchDataContext pkAutoMatchDataContext4 = this.LJIIIZ;
        if (pkAutoMatchDataContext4 != null) {
            pkAutoMatchDataContext4.onCleared();
        }
    }

    @Override // X.InterfaceC20946916rI
    public final void LIZJ(ILinkerMessage linkerMessage) {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        PkAutoMatchDataContext pkAutoMatchDataContext = this.LJIIIZ;
        if (pkAutoMatchDataContext != null) {
            pkAutoMatchDataContext.Zk1(linkerMessage);
        }
    }

    @Override // X.InterfaceC20946916rI
    public final void LJIIIIZZ(AutoMatchSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        PkAutoMatchDataContext pkAutoMatchDataContext = this.LJIIIZ;
        if (pkAutoMatchDataContext != null) {
            pkAutoMatchDataContext.bl1(source);
        }
        this.LIZ.LLLZIIL();
        this.LJFF = false;
        this.LJII = false;
    }

    @Override // X.InterfaceC20946916rI
    public final boolean LJII(ILinkerMessage linkerMessage) {
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ;
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        if (((int) C20872616fJ.LIZIZ(linkerMessage)) != 1 || (iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(linkerMessage)) == null || ((int) iBattleLinkerInviteMessageExtraLIZ.getMatchType()) != 1 || LJI().getValue() == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.16xH] */
    @Override // X.InterfaceC20946916rI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final X.InterfaceC20863716ds r8) {
        /*
            r7 = this;
            com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext r2 = r7.LJIIIZ
            if (r2 == 0) goto L14
            X.16xI r0 = r2.u
        L6:
            r1 = 0
            if (r0 != 0) goto L16
            boolean r0 = X.C20954616sX.LIZ
            if (r0 != 0) goto L16
            r0 = 2131862246(0x7f11a2e6, float:1.9358388E38)
            X.C21198317qk.LIZ(r0, r1)
            return
        L14:
            r0 = 0
            goto L6
        L16:
            r4 = 1
            if (r2 == 0) goto L67
            androidx.lifecycle.MutableLiveData r0 = r2.D
            if (r0 == 0) goto L67
            java.lang.Object r0 = r0.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L67
            long r5 = r0.longValue()
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L67
            com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext r0 = r7.LJIIIZ
            if (r0 == 0) goto L67
            boolean r0 = r0.E
            if (r0 != 0) goto L67
            boolean r0 = r7.LJII
            if (r0 != 0) goto L67
            X.16zy r3 = X.C21000716zy.LIZ
            r3.getClass()
            kotlin.properties.ReadOnlyProperty r2 = X.C21000716zy.LJI
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C21000716zy.LIZIZ
            r0 = 4
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L67
            X.16xA r0 = r7.LIZ
            r0.LLILZ()
            r7.LJII = r4
        L5a:
            X.16xA r1 = r7.LIZ
            X.16xH r0 = new X.16xH
            r0.<init>()
            r1.LLLIIL(r0)
            r7.LJFF = r4
            return
        L67:
            X.16xA r1 = r7.LIZ
            com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext r0 = r7.LJIIIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.LLZIL(r0)
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchManager.LIZ(X.16ds):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00da  */
    @Override // X.InterfaceC20946916rI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C20982616x3 r14) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchManager.LIZLLL(X.16x3):void");
    }

    @Override // X.InterfaceC20946916rI
    public final void LJFF(long j, InterfaceC20984416xL interfaceC20984416xL, AutoMatchRequestSource rqs, Function1 function1) {
        Intrinsics.checkNotNullParameter(rqs, "rqs");
        this.LJII = false;
        int i = 1;
        if (C20983516xC.LIZ[rqs.ordinal()] == 1) {
            i = 13;
        }
        PkAutoMatchDataContext pkAutoMatchDataContext = this.LJIIIZ;
        if (pkAutoMatchDataContext != null) {
            KProperty<Object>[] kPropertyArr = PkAutoMatchDataContext.S;
            pkAutoMatchDataContext.rl1(j, interfaceC20984416xL, i, 0, "", "", function1);
        }
        C21223317um.LIZLLL("PkAutoMatchManager", "startMatch");
    }

    public PkAutoMatchManager(InterfaceC20983316xA host, InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA) {
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        PublishSubject publishSubjectOnEvent3;
        Disposable disposableSubscribe3;
        PublishSubject publishSubjectOnEvent4;
        Disposable disposableSubscribe4;
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = host;
        this.LIZIZ = interfaceC20896516jA;
        this.LIZJ = interfaceC1487320ohL;
        this.LIZLLL = interfaceC20901816k1;
        this.LJ = interfaceC1641590siA;
        AutoMatchRequestSource autoMatchRequestSource = AutoMatchRequestSource.FromPkList;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJIIIIZZ = compositeDisposable;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_anim_pk_random_point.webp");
        this.LJIIJJI = StringBuilderCache.release(sb);
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 137);
        this.LJIIL = aObjectS180S0100000_43;
        AObjectS180S0100000_43 aObjectS180S0100000_432 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 138);
        this.LJIILIIL = aObjectS180S0100000_432;
        AObjectS180S0100000_43 aObjectS180S0100000_433 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 139);
        this.LJIILJJIL = aObjectS180S0100000_433;
        PkAutoMatchDataContext pkAutoMatchDataContext = new PkAutoMatchDataContext(interfaceC20896516jA, interfaceC1487320ohL, interfaceC20901816k1, interfaceC1641590siA);
        this.LJIIIZ = pkAutoMatchDataContext;
        InterfaceC1616790s4A<String> interfaceC1616790s4AHl1 = pkAutoMatchDataContext.hl1();
        if (interfaceC1616790s4AHl1 != null && (publishSubjectOnEvent4 = interfaceC1616790s4AHl1.onEvent()) != null && (disposableSubscribe4 = publishSubjectOnEvent4.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 490), 841))) != null) {
            DisposableKt.bind(disposableSubscribe4, compositeDisposable);
        }
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4ADl1 = pkAutoMatchDataContext.dl1();
        if (interfaceC1616790s4ADl1 != null && (publishSubjectOnEvent3 = interfaceC1616790s4ADl1.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent3.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 493), 848))) != null) {
            DisposableKt.bind(disposableSubscribe3, compositeDisposable);
        }
        C951570alE c951570alE = pkAutoMatchDataContext.H;
        KProperty<?>[] kPropertyArr = PkAutoMatchDataContext.S;
        InterfaceC1616790s4A interfaceC1616790s4A = (InterfaceC1616790s4A) c951570alE.LIZ(pkAutoMatchDataContext, kPropertyArr[2]);
        if (interfaceC1616790s4A != null && (publishSubjectOnEvent2 = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 496), 853))) != null) {
            DisposableKt.bind(disposableSubscribe2, compositeDisposable);
        }
        InterfaceC1616790s4A interfaceC1616790s4A2 = (InterfaceC1616790s4A) pkAutoMatchDataContext.I.LIZ(pkAutoMatchDataContext, kPropertyArr[3]);
        if (interfaceC1616790s4A2 != null && (publishSubjectOnEvent = interfaceC1616790s4A2.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 481), 836))) != null) {
            DisposableKt.bind(disposableSubscribe, compositeDisposable);
        }
        MutableLiveData mutableLiveData = pkAutoMatchDataContext.D;
        if (mutableLiveData != null) {
            mutableLiveData.observeForever(aObjectS180S0100000_43);
        }
        MutableLiveData mutableLiveData2 = pkAutoMatchDataContext.B;
        if (mutableLiveData2 != null) {
            mutableLiveData2.observeForever(aObjectS180S0100000_432);
        }
        MutableLiveData mutableLiveData3 = pkAutoMatchDataContext.z;
        if (mutableLiveData3 != null) {
            mutableLiveData3.observeForever(aObjectS180S0100000_433);
        }
        Pair pairLIZ = C183P.LIZ(PkAutoMatchManager$pair$1.INSTANCE);
        C0POB c0pob = (C0POB) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c0pob.b.LIZ(c0pob, C0POB.c[0])).LIZLLL(this);
        C20974516vk.LIZ((C1627510sLS) pairLIZ.getFirst(), "IPKAutoMatchService", interfaceC20901816k1);
        LJIIIZ();
        compositeDisposable.add((Disposable) pairLIZ.getSecond());
    }
}
