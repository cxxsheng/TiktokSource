package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0alj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951880alj {
    public final AwemeRawAd LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C951880alj)) {
            return false;
        }
        C951880alj c951880alj = (C951880alj) obj;
        return Intrinsics.areEqual(this.LIZ, c951880alj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c951880alj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c951880alj.LIZJ);
    }

    public final int hashCode() {
        AwemeRawAd awemeRawAd = this.LIZ;
        int iHashCode = (awemeRawAd == null ? 0 : awemeRawAd.hashCode()) * 31;
        Function0<Unit> function0 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function1<Boolean, Unit> function1 = this.LIZJ;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ads4AdsViewParams(rawAd=");
        sb.append(this.LIZ);
        sb.append(", showCallback=");
        sb.append(this.LIZIZ);
        sb.append(", clickCallback=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C951880alj(AwemeRawAd awemeRawAd, Function0<Unit> function0, Function1<? super Boolean, Unit> function1) {
        this.LIZ = awemeRawAd;
        this.LIZIZ = function0;
        this.LIZJ = function1;
    }
}
