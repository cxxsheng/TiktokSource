package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046840dEt {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final InputContent LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1046840dEt() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1046840dEt)) {
            return false;
        }
        C1046840dEt c1046840dEt = (C1046840dEt) obj;
        return Intrinsics.areEqual(this.LIZ, c1046840dEt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1046840dEt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1046840dEt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1046840dEt.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        InputContent inputContent = this.LIZLLL;
        return iHashCode3 + (inputContent != null ? inputContent.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowKeyboardParam(showImage=");
        sb.append(this.LIZ);
        sb.append(", showEmoji=");
        sb.append(this.LIZIZ);
        sb.append(", showAt=");
        sb.append(this.LIZJ);
        sb.append(", defaultInputContent=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1046840dEt(Boolean bool, Boolean bool2, Boolean bool3, InputContent inputContent) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = inputContent;
    }

    public /* synthetic */ C1046840dEt(Boolean bool, Boolean bool2, Boolean bool3, InputContent inputContent, int i) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? Boolean.FALSE : bool2, (i & 4) != 0 ? Boolean.FALSE : bool3, (i & 8) != 0 ? null : inputContent);
    }
}
