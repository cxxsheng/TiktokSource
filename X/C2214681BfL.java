package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1BfL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214681BfL {
    public final SeedlingCard LIZ;
    public final int LIZIZ;
    public final JSONObject LIZJ;

    public C2214681BfL(SeedlingCard card, int i, JSONObject params) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = card;
        this.LIZIZ = i;
        this.LIZJ = params;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2214681BfL)) {
            return false;
        }
        C2214681BfL c2214681BfL = (C2214681BfL) obj;
        return Intrinsics.areEqual(this.LIZ, c2214681BfL.LIZ) && this.LIZIZ == c2214681BfL.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2214681BfL.LIZJ);
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeedlingCardEvent(card=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
