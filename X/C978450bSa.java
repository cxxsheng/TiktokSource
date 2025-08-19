package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978450bSa {
    public final int LIZ = 3;
    public final int LIZIZ;
    public final int LIZJ;
    public final C978460bSb LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C978450bSa)) {
            return false;
        }
        C978450bSa c978450bSa = (C978450bSa) obj;
        return this.LIZ == c978450bSa.LIZ && this.LIZIZ == c978450bSa.LIZIZ && this.LIZJ == c978450bSa.LIZJ && Intrinsics.areEqual(this.LIZLLL, c978450bSa.LIZLLL);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        C978460bSb c978460bSb = this.LIZLLL;
        return i + (c978460bSb == null ? 0 : c978460bSb.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabNoticeRequestModel(eventType=");
        sb.append(this.LIZ);
        sb.append(", sceneType=");
        sb.append(this.LIZIZ);
        sb.append(", pageType=");
        sb.append(this.LIZJ);
        sb.append(", clickRecommendParam=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C978450bSa(int i, int i2, C978460bSb c978460bSb) {
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = c978460bSb;
    }
}
