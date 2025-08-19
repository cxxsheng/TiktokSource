package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.EditChangeType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063820dgH {
    public final EditChangeType LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final CharSequence LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1063820dgH)) {
            return false;
        }
        C1063820dgH c1063820dgH = (C1063820dgH) obj;
        return this.LIZ == c1063820dgH.LIZ && this.LIZIZ == c1063820dgH.LIZIZ && this.LIZJ == c1063820dgH.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1063820dgH.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        CharSequence charSequence = this.LIZLLL;
        return iHashCode + (charSequence == null ? 0 : charSequence.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeEditParam(changeType=");
        sb.append(this.LIZ);
        sb.append(", start=");
        sb.append(this.LIZIZ);
        sb.append(", end=");
        sb.append(this.LIZJ);
        sb.append(", text=");
        sb.append((Object) this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1063820dgH(EditChangeType changeType, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.LIZ = changeType;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = charSequence;
    }
}
