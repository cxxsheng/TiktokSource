package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BYS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BYS extends AbstractC2210941BYj {
    public final String LIZ;
    public final CharSequence LIZIZ;
    public final Integer LIZJ;
    public final PinTopStyle LIZLLL;

    public C1BYS() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BYS)) {
            return false;
        }
        C1BYS c1bys = (C1BYS) obj;
        return Intrinsics.areEqual(this.LIZ, c1bys.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1bys.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1bys.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CharSequence charSequence = this.LIZIZ;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormalSnackBarStyleConfig(confirmText=");
        sb.append(this.LIZ);
        sb.append(", titleText=");
        sb.append((Object) this.LIZIZ);
        sb.append(", stayDurationSec=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2210941BYj
    public final PinTopStyle LIZ() {
        return this.LIZLLL;
    }

    public /* synthetic */ C1BYS(CharSequence charSequence, int i) {
        this(null, (i & 2) != 0 ? null : charSequence, null);
    }

    public C1BYS(String str, CharSequence charSequence, Integer num) {
        this.LIZ = str;
        this.LIZIZ = charSequence;
        this.LIZJ = num;
        this.LIZLLL = PinTopStyle.NORMAL_SNACK_BAR;
    }
}
