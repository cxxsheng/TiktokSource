package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.common.applog.TeaAgent;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Krg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534930Krg {

    @SerializedName("longitude")
    public final Double LIZ;

    @SerializedName("latitude")
    public final Double LIZIZ;

    @SerializedName("opts")
    public final List<String> LIZJ;

    @SerializedName("appid")
    public final String LIZLLL;

    @SerializedName("device_id")
    public final String LJ;

    @SerializedName("lang")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534930Krg)) {
            return false;
        }
        C534930Krg c534930Krg = (C534930Krg) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c534930Krg.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c534930Krg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c534930Krg.LIZJ);
    }

    public final int hashCode() {
        Double d = this.LIZ;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationRequest(longitude=");
        sb.append(this.LIZ);
        sb.append(", latitude=");
        sb.append(this.LIZIZ);
        sb.append(", opts=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C534930Krg() {
        this(null, null, null);
    }

    public C534930Krg(Double d, Double d2, List<String> list) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = list;
        this.LIZLLL = String.valueOf(C765500Tth.LIZ());
        C2268221DjV.LIZ().getApplicationService().getClass();
        this.LJ = TeaAgent.getServerDeviceId();
        String languageTag = Locale.CHINA.toLanguageTag();
        Intrinsics.checkNotNullExpressionValue(languageTag, "toLanguageTag(...)");
        this.LJFF = languageTag;
    }
}
