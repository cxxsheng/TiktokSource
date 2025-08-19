package X;

import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.ability.common.PaidPreloadDataType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07W6, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07W6 {
    public final String LIZ;
    public final PaidSceneEnum LIZIZ;
    public final PaidPreloadDataType LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07W6)) {
            return false;
        }
        C07W6 c07w6 = (C07W6) obj;
        return Intrinsics.areEqual(this.LIZ, c07w6.LIZ) && this.LIZIZ == c07w6.LIZIZ && this.LIZJ == c07w6.LIZJ && Intrinsics.areEqual(this.LIZLLL, c07w6.LIZLLL);
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenWithDataInfo(sceneEnum=");
        sb.append(this.LIZIZ);
        sb.append(", dataType=");
        sb.append(this.LIZJ);
        sb.append(", ticketEntrance='");
        sb.append(this.LIZLLL);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C07W6(String urlString, PaidSceneEnum sceneEnum, PaidPreloadDataType dataType, String ticketEntrance) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
        this.LIZ = urlString;
        this.LIZIZ = sceneEnum;
        this.LIZJ = dataType;
        this.LIZLLL = ticketEntrance;
    }
}
