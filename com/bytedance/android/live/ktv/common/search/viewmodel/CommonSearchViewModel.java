package com.bytedance.android.live.ktv.common.search.viewmodel;

import X.C0PS7;
import X.C268710AYg;
import X.C270760AcZ;
import X.C271350AdW;
import X.C289860BHp;
import X.C289910BHu;
import X.C309490Bxw;
import X.C633800Oml;
import X.C651350PZy;
import X.InterfaceC271260AdN;
import X.InterfaceC651360PZz;
import X.InterfaceC655600Pgp;
import Y.AObjectS153S0100000_15;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.HotWord;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommonSearchViewModel extends ViewModel implements InterfaceC655600Pgp {
    public static final /* synthetic */ int v = 0;
    public final InterfaceC271260AdN a;
    public int b;
    public final int c;
    public C0PS7 d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public List<String> k;
    public final List<MusicPanel> l;

    /* renamed from: m, reason: collision with root package name */
    public String f5828m;
    public int n;
    public boolean o;
    public boolean p;
    public String q;
    public String r;
    public C271350AdW s;

    /* renamed from: t, reason: collision with root package name */
    public String f5829t;
    public boolean u;

    @Override // X.InterfaceC655600Pgp
    public final void Cm0() {
        this.f5828m = null;
    }

    @Override // X.InterfaceC655600Pgp
    public final String Ob0() {
        return this.r;
    }

    @Override // X.InterfaceC655600Pgp
    public final C271350AdW Pp0() {
        return this.s;
    }

    @Override // X.InterfaceC655600Pgp
    public final String Sv0() {
        return this.f5829t;
    }

    @Override // X.InterfaceC655600Pgp
    public final String b41() {
        return this.f5828m;
    }

    @Override // X.InterfaceC655600Pgp
    public final C0PS7 gD0() {
        return this.d;
    }

    @Override // X.InterfaceC655600Pgp
    public final boolean kb1() {
        return this.o;
    }

    @Override // X.InterfaceC655600Pgp
    public final void RW() {
        if (!(!C633800Oml.LIZ.booleanValue())) {
            this.b = 12;
        }
    }

    public final MutableLiveData<List<MusicPanel>> Zk1() {
        return (MutableLiveData) this.g.getValue();
    }

    @Override // X.InterfaceC655600Pgp
    public final List<MusicPanel> cD() {
        return Zk1().getValue();
    }

    @Override // X.InterfaceC655600Pgp
    public final void KQ0() {
        Object objLIZ = ((C289860BHp) this.j.getValue()).LIZ();
        Intrinsics.checkNotNullExpressionValue(objLIZ, "getValue(...)");
        this.k = (List) objLIZ;
        ((LiveData) this.f.getValue()).setValue(this.k);
    }

    @Override // X.InterfaceC655600Pgp
    public final void eQ0() {
        Disposable disposableLIZLLL = C268710AYg.LIZ.LIZLLL(System.currentTimeMillis(), this.a.getRoomInfo().LIZ, this.a.LJII(), new ALambdaS889S0100000_5(this, 37), AFLambdaS357S0000000_5.get$arr$(10));
        if (disposableLIZLLL != null) {
            RxUtilKt.LIZIZ(disposableLIZLLL, (CompositeDisposable) this.e.getValue());
        }
    }

    @Override // X.InterfaceC655600Pgp
    public final void NK(String str) {
        this.f5829t = str;
    }

    @Override // X.InterfaceC655600Pgp
    public final void CR(C271350AdW extraRequestData) {
        Intrinsics.checkNotNullParameter(extraRequestData, "extraRequestData");
        this.s = extraRequestData;
    }

    @Override // X.InterfaceC655600Pgp
    public final void aJ0(C0PS7 predicateContent) {
        Intrinsics.checkNotNullParameter(predicateContent, "predicateContent");
        this.d = predicateContent;
    }

    @Override // X.InterfaceC655600Pgp
    public final void in(List<MusicPanel> list) {
        if (list != null && (!list.isEmpty())) {
            Zk1().setValue(CollectionsKt___CollectionsKt.toMutableList((Collection) list));
        } else {
            Zk1().setValue(cD());
        }
    }

    @Override // X.InterfaceC655600Pgp
    public final void jO(String history) {
        Intrinsics.checkNotNullParameter(history, "history");
        this.k.remove(history);
        C289860BHp c289860BHp = (C289860BHp) this.j.getValue();
        List<String> list = this.k;
        c289860BHp.getClass();
        C289910BHu.LJ(c289860BHp, list);
        ((LiveData) this.f.getValue()).setValue(this.k);
    }

    @Override // X.InterfaceC655600Pgp
    public final void wO(String keyWord) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Disposable disposableLJFF = C268710AYg.LIZ.LJFF(System.currentTimeMillis(), keyWord, this.a.getRoomInfo().LIZ, this.a.LJII(), new ALambdaS889S0100000_5(this, 36), AFLambdaS357S0000000_5.get$arr$(9));
        if (disposableLJFF != null) {
            RxUtilKt.LIZIZ(disposableLJFF, (CompositeDisposable) this.e.getValue());
        }
    }

    public CommonSearchViewModel(InterfaceC271260AdN orderSongHandler) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(orderSongHandler, "orderSongHandler");
        this.a = orderSongHandler;
        if (!C633800Oml.LIZ.booleanValue()) {
            Integer num = C633800Oml.LIZJ;
            Intrinsics.checkNotNullExpressionValue(num, "getOverseaSearchCount(...)");
            iIntValue = num.intValue();
        } else {
            iIntValue = 8;
        }
        this.b = iIntValue;
        this.c = 10;
        this.d = new C0PS7("", "");
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(544));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(31));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(30));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(545));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(546));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(29));
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.n = 1;
        this.o = true;
        this.q = "";
        this.r = "";
        this.s = new C271350AdW(null, 7);
        this.f5829t = "";
    }

    @Override // X.InterfaceC655600Pgp
    public final void JJ0(LifecycleOwner owner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((LiveData) this.f.getValue()).observe(owner, observer);
    }

    @Override // X.InterfaceC655600Pgp
    public final void Lg0(String hotWord, boolean z) {
        Intrinsics.checkNotNullParameter(hotWord, "hotWord");
        InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
        if (interfaceC651360PZz != null) {
            interfaceC651360PZz.LJIILJJIL(hotWord, C270760AcZ.LIZLLL(), C270760AcZ.LIZ(null), z, C309490Bxw.LJ());
        }
    }

    @Override // X.InterfaceC655600Pgp
    public final void Sr(LifecycleOwner owner, Observer<List<HotWord>> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((LiveData) this.i.getValue()).observe(owner, observer);
    }

    @Override // X.InterfaceC655600Pgp
    public final void ik0(LifecycleOwner owner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Zk1().observe(owner, observer);
    }

    @Override // X.InterfaceC655600Pgp
    public final void o91(LifecycleOwner owner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((LiveData) this.h.getValue()).observe(owner, observer);
    }

    @Override // X.InterfaceC655600Pgp
    public final void at0(String keyWord, String searchContentType, boolean z) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(searchContentType, "searchContentType");
        this.r = searchContentType;
        this.u = z;
        Yk1(keyWord, searchContentType, AFLambdaS357S0000000_5.get$arr$(8), true, z);
    }

    @Override // X.InterfaceC655600Pgp
    public final void d90(String fromRequestPage, String subTab, Function1<? super Boolean, Unit> requestCallback) {
        Intrinsics.checkNotNullParameter(fromRequestPage, "fromRequestPage");
        Intrinsics.checkNotNullParameter(subTab, "subTab");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        String str = this.f5828m;
        if (str == null) {
            str = "";
        }
        Yk1(str, this.r, requestCallback, false, this.u);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1(final java.lang.String r25, final java.lang.String r26, final kotlin.jvm.functions.Function1 r27, final boolean r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.search.viewmodel.CommonSearchViewModel.Yk1(java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, boolean, boolean):void");
    }
}
