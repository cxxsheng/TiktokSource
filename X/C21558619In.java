package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19In, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21558619In implements QModel {
    public Fragment a;
    public final String b;
    public final String c;
    public final Aweme d;
    public final AwemeRawAd e;
    public final Long f;
    public InterfaceC21559619Ix g;
    public InterfaceC1556770qVM h;
    public final boolean i;
    public final boolean j;
    public C1653660t1d k;
    public Function2<? super String, ? super JSONObject, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Unit> f4500m;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21558619In)) {
            return false;
        }
        C21558619In c21558619In = (C21558619In) obj;
        return Intrinsics.areEqual(this.a, c21558619In.a) && Intrinsics.areEqual(this.b, c21558619In.b) && Intrinsics.areEqual(this.c, c21558619In.c) && Intrinsics.areEqual(this.d, c21558619In.d) && Intrinsics.areEqual(this.e, c21558619In.e) && Intrinsics.areEqual(this.f, c21558619In.f) && Intrinsics.areEqual(this.g, c21558619In.g) && Intrinsics.areEqual(this.h, c21558619In.h) && this.i == c21558619In.i && this.j == c21558619In.j && Intrinsics.areEqual(this.k, c21558619In.k) && Intrinsics.areEqual(this.l, c21558619In.l) && Intrinsics.areEqual(this.f4500m, c21558619In.f4500m);
    }

    public final int hashCode() {
        Fragment fragment = this.a;
        int iHashCode = (fragment == null ? 0 : fragment.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.c.hashCode()) * 31;
        Aweme aweme = this.d;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        AwemeRawAd awemeRawAd = this.e;
        int iHashCode4 = (iHashCode3 + (awemeRawAd == null ? 0 : awemeRawAd.hashCode())) * 31;
        Long l = this.f;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        InterfaceC21559619Ix interfaceC21559619Ix = this.g;
        int iHashCode6 = (iHashCode5 + (interfaceC21559619Ix == null ? 0 : interfaceC21559619Ix.hashCode())) * 31;
        InterfaceC1556770qVM interfaceC1556770qVM = this.h;
        int iHashCode7 = (((((iHashCode6 + (interfaceC1556770qVM == null ? 0 : interfaceC1556770qVM.hashCode())) * 31) + (this.i ? 1231 : 1237)) * 31) + (this.j ? 1231 : 1237)) * 31;
        C1653660t1d c1653660t1d = this.k;
        int iHashCode8 = (iHashCode7 + (c1653660t1d == null ? 0 : c1653660t1d.hashCode())) * 31;
        Function2<? super String, ? super JSONObject, Unit> function2 = this.l;
        int iHashCode9 = (iHashCode8 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function0<Unit> function0 = this.f4500m;
        return iHashCode9 + (function0 != null ? function0.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        return "FeedPlayableModel(fragment=" + this.a + ", originAid=" + this.b + ", aid=" + this.c + ", aweme=" + this.d + ", awemeRawAd=" + this.e + ", preRenderDelayTime=" + this.f + ", playerCallback=" + this.g + ", longPressPanelCallback=" + this.h + ", isAdaptingBottom=" + this.i + ", isImmersion=" + this.j + ", isResumedFromOtherVideo=" + this.k + ", logAdPlayerEvent=" + this.l + ", openSharePanel=" + this.f4500m + ')';
    }

    public C21558619In(C1025120cfr c1025120cfr, String str, String aid, Aweme aweme, AwemeRawAd awemeRawAd, Long l, C1684490tpM c1684490tpM, C1653640t1b c1653640t1b, boolean z, boolean z2, C1653660t1d c1653660t1d, Function2 function2, Function0 function0) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.a = c1025120cfr;
        this.b = str;
        this.c = aid;
        this.d = aweme;
        this.e = awemeRawAd;
        this.f = l;
        this.g = c1684490tpM;
        this.h = c1653640t1b;
        this.i = z;
        this.j = z2;
        this.k = c1653660t1d;
        this.l = function2;
        this.f4500m = function0;
    }
}
