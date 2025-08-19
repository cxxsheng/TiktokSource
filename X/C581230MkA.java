package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581230MkA {
    public CharSequence LIZ;
    public final int LIZIZ;
    public final SystemContent.Key[] LIZJ;
    public final int[] LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C581230MkA)) {
            return false;
        }
        C581230MkA c581230MkA = (C581230MkA) obj;
        return Intrinsics.areEqual(this.LIZ, c581230MkA.LIZ) && this.LIZIZ == c581230MkA.LIZIZ && Intrinsics.areEqual(this.LIZJ, c581230MkA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c581230MkA.LIZLLL) && this.LJ == c581230MkA.LJ;
    }

    public final int hashCode() {
        CharSequence charSequence = this.LIZ;
        int iHashCode = (((charSequence == null ? 0 : charSequence.hashCode()) * 31) + this.LIZIZ) * 31;
        SystemContent.Key[] keyArr = this.LIZJ;
        int iHashCode2 = (iHashCode + (keyArr == null ? 0 : Arrays.hashCode(keyArr))) * 31;
        int[] iArr = this.LIZLLL;
        return ((iHashCode2 + (iArr != null ? Arrays.hashCode(iArr) : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TipsInfo(tip=");
        sb.append((Object) this.LIZ);
        sb.append(", SpannableType=");
        sb.append(this.LIZIZ);
        sb.append(", templates=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", indexOfPlaceHolder=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(", adjustEmojiColor=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C581230MkA(CharSequence charSequence, int i, SystemContent.Key[] keyArr, int[] iArr, boolean z) {
        this.LIZ = charSequence;
        this.LIZIZ = i;
        this.LIZJ = keyArr;
        this.LIZLLL = iArr;
        this.LJ = z;
    }

    public /* synthetic */ C581230MkA(CharSequence charSequence, int i, SystemContent.Key[] keyArr, int[] iArr, int i2) {
        this(charSequence, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? null : keyArr, (i2 & 8) == 0 ? iArr : null, false);
    }
}
