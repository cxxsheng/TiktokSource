package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ysn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892340Ysn implements C0YYE {
    public final String a;
    public final String b;
    public final boolean c;
    public final DynamicCardData d;
    public final FeedStructModel e;
    public final String f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public JSONObject k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public final int f2644m;
    public final long n;
    public final boolean o;
    public JSONObject p;
    public final boolean q;
    public boolean r;
    public final Object s;

    @Override // X.C0YYE
    public final boolean enableCardQuality() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C892340Ysn)) {
            return false;
        }
        C892340Ysn c892340Ysn = (C892340Ysn) obj;
        return Intrinsics.areEqual(this.a, c892340Ysn.a) && Intrinsics.areEqual(this.b, c892340Ysn.b) && this.c == c892340Ysn.c && Intrinsics.areEqual(this.d, c892340Ysn.d) && Intrinsics.areEqual(this.e, c892340Ysn.e) && Intrinsics.areEqual(this.f, c892340Ysn.f) && Intrinsics.areEqual(this.g, c892340Ysn.g) && this.h == c892340Ysn.h && this.i == c892340Ysn.i && this.j == c892340Ysn.j && Intrinsics.areEqual(this.k, c892340Ysn.k) && Intrinsics.areEqual(this.l, c892340Ysn.l) && this.f2644m == c892340Ysn.f2644m && this.n == c892340Ysn.n && this.o == c892340Ysn.o && Intrinsics.areEqual(this.p, c892340Ysn.p) && this.q == c892340Ysn.q && this.r == c892340Ysn.r && Intrinsics.areEqual(this.s, c892340Ysn.s);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.c ? 1231 : 1237)) * 31;
        DynamicCardData dynamicCardData = this.d;
        int iHashCode3 = (iHashCode2 + (dynamicCardData == null ? 0 : dynamicCardData.hashCode())) * 31;
        FeedStructModel feedStructModel = this.e;
        int iHashCode4 = (iHashCode3 + (feedStructModel == null ? 0 : feedStructModel.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode6 = (((((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.h ? 1231 : 1237)) * 31) + (this.i ? 1231 : 1237)) * 31) + (this.j ? 1231 : 1237)) * 31;
        JSONObject jSONObject = this.k;
        int iHashCode7 = (iHashCode6 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        Integer num = this.l;
        int iHashCode8 = (((iHashCode7 + (num == null ? 0 : num.hashCode())) * 31) + this.f2644m) * 31;
        long j = this.n;
        int i = (((iHashCode8 + ((int) (j ^ (j >>> 32)))) * 31) + (this.o ? 1231 : 1237)) * 31;
        JSONObject jSONObject2 = this.p;
        int iHashCode9 = (((((i + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31) + (this.q ? 1231 : 1237)) * 31) + (this.r ? 1231 : 1237)) * 31;
        Object obj = this.s;
        return iHashCode9 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        return "SearchWebViewConfig(schema=" + this.a + ", scene=" + this.b + ", enableReuse=" + this.c + ", dynamicCardData=" + this.d + ", feedStructModel=" + this.e + ", searchId=" + this.f + ", structId=" + this.g + ", useByteSync=" + this.h + ", usePersistByteSync=" + this.i + ", registerByteSyncOnAttach=" + this.j + ", logData=" + this.k + ", forceHeight=" + this.l + ", bindPosition=" + this.f2644m + ", resizeTimeout=" + this.n + ", resizeOnScrollIdle=" + this.o + ", extraClientData=" + this.p + ", delaySendPageScrollShow=" + this.q + ", showLoading=" + this.r + ", dynamicCardContext=" + this.s + ')';
    }

    @Override // X.C0YYE
    public final int getCardRankInSubList() {
        DynamicCardData dynamicCardData = this.d;
        if (dynamicCardData != null) {
            return dynamicCardData.getCardTotalCountInParent();
        }
        return -1;
    }

    @Override // X.C0YYE
    public final int getCardTotalCountInParent() {
        DynamicCardData dynamicCardData = this.d;
        if (dynamicCardData != null) {
            return dynamicCardData.getCardTotalCountInParent();
        }
        return -1;
    }

    @Override // X.C0YYE
    public final SearchCardUiInfo obtainUiInfo() {
        DynamicCardData dynamicCardData = this.d;
        if (dynamicCardData != null) {
            return dynamicCardData.obtainUiInfo();
        }
        return null;
    }

    @Override // X.C0YYE
    public final void setAlignStyleLayout(int i) {
        DynamicCardData dynamicCardData = this.d;
        if (dynamicCardData != null) {
            dynamicCardData.setAlignStyleLayout(i);
        }
    }

    public C892340Ysn(String str, String str2, boolean z, DynamicCardData dynamicCardData, FeedStructModel feedStructModel, String str3, String str4, boolean z2, int i, boolean z3, int i2) {
        boolean z4;
        str = (i2 & 1) != 0 ? null : str;
        str2 = (i2 & 2) != 0 ? null : str2;
        z = (i2 & 4) != 0 ? false : z;
        dynamicCardData = (i2 & 8) != 0 ? null : dynamicCardData;
        feedStructModel = (i2 & 16) != 0 ? null : feedStructModel;
        str3 = (i2 & 32) != 0 ? null : str3;
        str4 = (i2 & 64) != 0 ? null : str4;
        z2 = (i2 & 128) != 0 ? false : z2;
        z3 = (65536 & i2) != 0 ? false : z3;
        if ((i2 & 131072) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = dynamicCardData;
        this.e = feedStructModel;
        this.f = str3;
        this.g = str4;
        this.h = z2;
        this.i = false;
        this.j = false;
        this.k = null;
        this.l = null;
        this.f2644m = i;
        this.n = 0L;
        this.o = false;
        this.p = null;
        this.q = z3;
        this.r = z4;
        this.s = null;
    }
}
