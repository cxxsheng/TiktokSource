package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566260qkf implements QModel {
    public final Fragment a;
    public final View b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final C1566190qkY g;
    public final C1566280qkh h;
    public final AdLynxContainerModel i;
    public final IBridgeMethodProvider j;
    public final Bundle k;
    public final InterfaceC1573350qw6 l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3434m;
    public final Function1<C959550ay6, Unit> n;
    public final Function2<Context, Function0<Unit>, Unit> o;
    public final Function3<Context, String, Function0<Unit>, Unit> p;
    public final int q;
    public final String r;
    public final AwemeRawAd s;

    /* renamed from: t, reason: collision with root package name */
    public final Bundle f3435t;
    public final ContextProviderFactory u;
    public final Function0<Integer> v;
    public final InterfaceC1573060qvd<AwemeRawAd> w;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1566260qkf)) {
            return false;
        }
        C1566260qkf c1566260qkf = (C1566260qkf) obj;
        return Intrinsics.areEqual(this.a, c1566260qkf.a) && Intrinsics.areEqual(this.b, c1566260qkf.b) && Intrinsics.areEqual(this.c, c1566260qkf.c) && Intrinsics.areEqual(this.d, c1566260qkf.d) && this.e == c1566260qkf.e && this.f == c1566260qkf.f && Intrinsics.areEqual(this.g, c1566260qkf.g) && Intrinsics.areEqual(this.h, c1566260qkf.h) && Intrinsics.areEqual(this.i, c1566260qkf.i) && Intrinsics.areEqual(this.j, c1566260qkf.j) && Intrinsics.areEqual(this.k, c1566260qkf.k) && Intrinsics.areEqual(this.l, c1566260qkf.l) && this.f3434m == c1566260qkf.f3434m && Intrinsics.areEqual(this.n, c1566260qkf.n) && Intrinsics.areEqual(this.o, c1566260qkf.o) && Intrinsics.areEqual(this.p, c1566260qkf.p) && this.q == c1566260qkf.q && Intrinsics.areEqual(this.r, c1566260qkf.r) && Intrinsics.areEqual(this.s, c1566260qkf.s) && Intrinsics.areEqual(this.f3435t, c1566260qkf.f3435t) && Intrinsics.areEqual(this.u, c1566260qkf.u) && Intrinsics.areEqual(this.v, c1566260qkf.v) && Intrinsics.areEqual(this.w, c1566260qkf.w);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31;
        AdLynxContainerModel adLynxContainerModel = this.i;
        int iHashCode2 = (((iHashCode + (adLynxContainerModel == null ? 0 : adLynxContainerModel.hashCode())) * 31) + this.j.hashCode()) * 31;
        Bundle bundle = this.k;
        int iHashCode3 = (iHashCode2 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        InterfaceC1573350qw6 interfaceC1573350qw6 = this.l;
        int iHashCode4 = (((((iHashCode3 + (interfaceC1573350qw6 == null ? 0 : interfaceC1573350qw6.hashCode())) * 31) + (this.f3434m ? 1231 : 1237)) * 31) + this.n.hashCode()) * 31;
        Function2<Context, Function0<Unit>, Unit> function2 = this.o;
        int iHashCode5 = (iHashCode4 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function3<Context, String, Function0<Unit>, Unit> function3 = this.p;
        int iHashCode6 = (((iHashCode5 + (function3 == null ? 0 : function3.hashCode())) * 31) + this.q) * 31;
        String str = this.r;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        AwemeRawAd awemeRawAd = this.s;
        int iHashCode8 = (iHashCode7 + (awemeRawAd == null ? 0 : awemeRawAd.hashCode())) * 31;
        Bundle bundle2 = this.f3435t;
        int iHashCode9 = (iHashCode8 + (bundle2 == null ? 0 : bundle2.hashCode())) * 31;
        ContextProviderFactory contextProviderFactory = this.u;
        int iHashCode10 = (iHashCode9 + (contextProviderFactory == null ? 0 : contextProviderFactory.hashCode())) * 31;
        Function0<Integer> function0 = this.v;
        int iHashCode11 = (iHashCode10 + (function0 == null ? 0 : function0.hashCode())) * 31;
        InterfaceC1573060qvd<AwemeRawAd> interfaceC1573060qvd = this.w;
        return iHashCode11 + (interfaceC1573060qvd != null ? interfaceC1573060qvd.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        return "AdLynxCardModel(fragment=" + this.a + ", containerView=" + this.b + ", aid=" + this.c + ", uid=" + this.d + ", imagesSize=" + this.e + ", adType=" + this.f + ", logModel=" + this.g + ", traceModel=" + this.h + ", containerModel=" + this.i + ", bridgeProvider=" + this.j + ", bundle=" + this.k + ", mixCardDepend=" + this.l + ", isSplashAd=" + this.f3434m + ", failBack=" + this.n + ", goToProfile=" + this.o + ", goToOpenSchema=" + this.p + ", mFeedFromPage=" + this.q + ", webUrl=" + this.r + ", awemeRawAd=" + this.s + ", lanpageBundle=" + this.f3435t + ", bridgeContextProviderFactory=" + this.u + ", calculateNativeAreaHeight=" + this.v + ", componentRenderMonitor=" + this.w + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1566260qkf(Fragment fragment, View containerView, String aid, String uid, int i, int i2, C1566190qkY logModel, C1566280qkh traceModel, AdLynxContainerModel adLynxContainerModel, IBridgeMethodProvider bridgeProvider, Bundle bundle, InterfaceC1573350qw6 interfaceC1573350qw6, boolean z, Function1<? super C959550ay6, Unit> failBack, Function2<? super Context, ? super Function0<Unit>, Unit> function2, Function3<? super Context, ? super String, ? super Function0<Unit>, Unit> function3, int i3, String str, AwemeRawAd awemeRawAd, Bundle bundle2, ContextProviderFactory contextProviderFactory, Function0<Integer> function0, InterfaceC1573060qvd<AwemeRawAd> interfaceC1573060qvd) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        Intrinsics.checkNotNullParameter(traceModel, "traceModel");
        Intrinsics.checkNotNullParameter(bridgeProvider, "bridgeProvider");
        Intrinsics.checkNotNullParameter(failBack, "failBack");
        this.a = fragment;
        this.b = containerView;
        this.c = aid;
        this.d = uid;
        this.e = i;
        this.f = i2;
        this.g = logModel;
        this.h = traceModel;
        this.i = adLynxContainerModel;
        this.j = bridgeProvider;
        this.k = bundle;
        this.l = interfaceC1573350qw6;
        this.f3434m = z;
        this.n = failBack;
        this.o = function2;
        this.p = function3;
        this.q = i3;
        this.r = str;
        this.s = awemeRawAd;
        this.f3435t = bundle2;
        this.u = contextProviderFactory;
        this.v = function0;
        this.w = interfaceC1573060qvd;
    }
}
