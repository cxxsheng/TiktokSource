package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11aO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19568111aO {
    public final AwemeRawAd LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C19568111aO() {
        this((AwemeRawAd) null, (String) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19568111aO)) {
            return false;
        }
        C19568111aO c19568111aO = (C19568111aO) obj;
        return Intrinsics.areEqual(this.LIZ, c19568111aO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19568111aO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19568111aO.LIZJ);
    }

    public final int hashCode() {
        AwemeRawAd awemeRawAd = this.LIZ;
        int iHashCode = (awemeRawAd == null ? 0 : awemeRawAd.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdDownloadExtObj(rawAd=");
        sb.append(this.LIZ);
        sb.append(", refer=");
        sb.append(this.LIZIZ);
        sb.append(", adExtraData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19568111aO(AwemeRawAd awemeRawAd, String str, JSONObject jSONObject) {
        this.LIZ = awemeRawAd;
        this.LIZIZ = str;
        this.LIZJ = jSONObject;
    }

    public /* synthetic */ C19568111aO(AwemeRawAd awemeRawAd, String str, int i) {
        this((i & 1) != 0 ? null : awemeRawAd, (i & 2) != 0 ? null : str, (JSONObject) null);
    }
}
