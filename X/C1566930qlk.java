package X;

import android.view.ViewGroup;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.commercialize.feed.preload.PreloadData;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qlk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566930qlk implements QModel {
    public final String a;
    public final long b;
    public final boolean c;
    public final String d;
    public final ViewGroup e;
    public final String f;
    public final String g;
    public final String h;
    public final Map<String, CardStruct> i;
    public final int j;
    public final PreloadData k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3436m;
    public final boolean n;
    public final int o;
    public final int p;
    public final C934540aJl q;
    public final Function1<ContextProviderFactory, List<IBridgeMethod>> r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final String f3437t;
    public final String u;
    public final Function1<ContextProviderFactory, Unit> v;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1566930qlk)) {
            return false;
        }
        C1566930qlk c1566930qlk = (C1566930qlk) obj;
        return Intrinsics.areEqual(this.a, c1566930qlk.a) && this.b == c1566930qlk.b && this.c == c1566930qlk.c && Intrinsics.areEqual(this.d, c1566930qlk.d) && Intrinsics.areEqual(this.e, c1566930qlk.e) && Intrinsics.areEqual(this.f, c1566930qlk.f) && Intrinsics.areEqual(this.g, c1566930qlk.g) && Intrinsics.areEqual(this.h, c1566930qlk.h) && Intrinsics.areEqual(this.i, c1566930qlk.i) && this.j == c1566930qlk.j && Intrinsics.areEqual(this.k, c1566930qlk.k) && Intrinsics.areEqual(this.l, c1566930qlk.l) && this.f3436m == c1566930qlk.f3436m && this.n == c1566930qlk.n && this.o == c1566930qlk.o && this.p == c1566930qlk.p && Intrinsics.areEqual(this.q, c1566930qlk.q) && Intrinsics.areEqual(this.r, c1566930qlk.r) && this.s == c1566930qlk.s && Intrinsics.areEqual(this.f3437t, c1566930qlk.f3437t) && Intrinsics.areEqual(this.u, c1566930qlk.u) && Intrinsics.areEqual(this.v, c1566930qlk.v);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.b;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.c ? 1231 : 1237)) * 31;
        String str2 = this.d;
        int iHashCode2 = (((i + (str2 == null ? 0 : str2.hashCode())) * 31) + this.e.hashCode()) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.i.hashCode()) * 31) + this.j) * 31;
        PreloadData preloadData = this.k;
        int iHashCode6 = (iHashCode5 + (preloadData == null ? 0 : preloadData.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode7 = (((((((((((((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.f3436m) * 31) + (this.n ? 1231 : 1237)) * 31) + this.o) * 31) + this.p) * 31) + this.q.hashCode()) * 31) + this.r.hashCode()) * 31) + this.s) * 31;
        String str7 = this.f3437t;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.u;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Function1<ContextProviderFactory, Unit> function1 = this.v;
        return iHashCode9 + (function1 != null ? function1.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 1;
    }

    public final String toString() {
        return "WebMaskModel(aid=" + this.a + ", creativeId=" + this.b + ", isAd=" + this.c + ", type=" + this.d + ", container=" + this.e + ", downloadUrl=" + this.f + ", webUrl=" + this.g + ", formUrl=" + this.h + ", cardInfo=" + this.i + ", preloadWeb=" + this.j + ", preloadData=" + this.k + ", quickAppUrl=" + this.l + ", systemOrigin=" + this.f3436m + ", hideWebButton=" + this.n + ", maskTopMargin=" + this.o + ", maskBottomMargin=" + this.p + ", logModel=" + this.q + ", bridgeProvider=" + this.r + ", followStatus=" + this.s + ", advSecUserId=" + this.f3437t + ", recommendExtra=" + this.u + ", requestMultiMaterialFun=" + this.v + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1566930qlk(String str, long j, boolean z, String str2, ViewGroup container, String str3, String str4, String str5, Map<String, ? extends CardStruct> cardInfo, int i, PreloadData preloadData, String str6, int i2, boolean z2, int i3, int i4, C934540aJl logModel, Function1<? super ContextProviderFactory, ? extends List<? extends IBridgeMethod>> bridgeProvider, int i5, String str7, String str8, Function1<? super ContextProviderFactory, Unit> function1) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        Intrinsics.checkNotNullParameter(bridgeProvider, "bridgeProvider");
        this.a = str;
        this.b = j;
        this.c = z;
        this.d = str2;
        this.e = container;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = cardInfo;
        this.j = i;
        this.k = preloadData;
        this.l = str6;
        this.f3436m = i2;
        this.n = z2;
        this.o = i3;
        this.p = i4;
        this.q = logModel;
        this.r = bridgeProvider;
        this.s = i5;
        this.f3437t = str7;
        this.u = str8;
        this.v = function1;
    }
}
