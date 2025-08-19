package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.model.FrequencyControlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16At, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20774016At implements AnonymousClass1688 {
    public static final C20774016At LJIIIZ = new C20774016At(0);
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final long LJI;
    public final long LJII;
    public final FrequencyControlStruct LJIIIIZZ;

    public C20774016At() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20774016At)) {
            return false;
        }
        C20774016At c20774016At = (C20774016At) obj;
        return this.LIZ == c20774016At.LIZ && Intrinsics.areEqual(this.LIZIZ, c20774016At.LIZIZ) && this.LIZJ == c20774016At.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20774016At.LIZLLL) && this.LJ == c20774016At.LJ && this.LJFF == c20774016At.LJFF && this.LJI == c20774016At.LJI && this.LJII == c20774016At.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c20774016At.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        long j = this.LJI;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJII;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        FrequencyControlStruct frequencyControlStruct = this.LJIIIIZZ;
        return i2 + (frequencyControlStruct == null ? 0 : frequencyControlStruct.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupViewState(type=");
        sb.append(this.LIZ);
        sb.append(", uniqueId=");
        sb.append(this.LIZIZ);
        sb.append(", enable=");
        sb.append(this.LIZJ);
        sb.append(", text=");
        sb.append(this.LIZLLL);
        sb.append(", textColor=");
        sb.append(this.LJ);
        sb.append(", bubbleColor=");
        sb.append(this.LJFF);
        sb.append(", showDurationInMillions=");
        sb.append(this.LJI);
        sb.append(", showAtTimeInMillions=");
        sb.append(this.LJII);
        sb.append(", frequencyControl=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C20774016At(int i) {
        this(0, "", false, "", 0, 0, -1L, -1L, null);
    }

    public C20774016At(int i, String uniqueId, boolean z, String text, int i2, int i3, long j, long j2, FrequencyControlStruct frequencyControlStruct) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = i;
        this.LIZIZ = uniqueId;
        this.LIZJ = z;
        this.LIZLLL = text;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = j;
        this.LJII = j2;
        this.LJIIIIZZ = frequencyControlStruct;
    }
}
