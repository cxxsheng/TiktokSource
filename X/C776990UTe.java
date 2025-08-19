package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchGuessDataRequestPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776990UTe {
    public final int LIZ;
    public final String LIZIZ;
    public final ECSearchGuessDataRequestPresenter.ResultType LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C776990UTe)) {
            return false;
        }
        C776990UTe c776990UTe = (C776990UTe) obj;
        return this.LIZ == c776990UTe.LIZ && Intrinsics.areEqual(this.LIZIZ, c776990UTe.LIZIZ) && this.LIZJ == c776990UTe.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(code=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C776990UTe(int i, String str, int i2) {
        str = (i2 & 2) != 0 ? null : str;
        ECSearchGuessDataRequestPresenter.ResultType type = (i2 & 4) != 0 ? ECSearchGuessDataRequestPresenter.ResultType.GUESS_WORDS : null;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = type;
    }
}
