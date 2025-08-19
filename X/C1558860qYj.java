package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558860qYj {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final Uri LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Object LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final Function2<Boolean, String, Unit> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1558860qYj)) {
            return false;
        }
        C1558860qYj c1558860qYj = (C1558860qYj) obj;
        return Intrinsics.areEqual(this.LIZ, c1558860qYj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1558860qYj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1558860qYj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1558860qYj.LIZLLL) && Intrinsics.areEqual(this.LJ, c1558860qYj.LJ) && Intrinsics.areEqual(this.LJFF, c1558860qYj.LJFF) && Intrinsics.areEqual(this.LJI, c1558860qYj.LJI) && this.LJII == c1558860qYj.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1558860qYj.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1558860qYj.LJIIIZ);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj = this.LJI;
        int iHashCode7 = (((iHashCode6 + (obj == null ? 0 : obj.hashCode())) * 31) + this.LJII) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Function2<Boolean, String, Unit> function2 = this.LJIIIZ;
        return iHashCode8 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcomUrlModel(context=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", openUrl=");
        sb.append(this.LIZJ);
        sb.append(", uri=");
        sb.append(this.LIZLLL);
        sb.append(", creativeIdStr=");
        sb.append(this.LJ);
        sb.append(", logExtra=");
        sb.append(this.LJFF);
        sb.append(", brandCoupon=");
        sb.append(this.LJI);
        sb.append(", clickFrom=");
        sb.append(this.LJII);
        sb.append(", btmToken=");
        sb.append(this.LJIIIIZZ);
        sb.append(", requestCouponCallback=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1558860qYj(Context context, Aweme aweme, String str, Uri uri, String str2, String str3, Object obj, int i, String str4, Function2<? super Boolean, ? super String, Unit> function2) {
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = str;
        this.LIZLLL = uri;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = obj;
        this.LJII = i;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = function2;
    }
}
