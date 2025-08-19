package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R0T, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R0T {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final String LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StartRecordingCommandEvent{recordType=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0R0T(int i, String str, int i2) {
        String str2;
        String str3 = (i2 & 8) != 0 ? "general" : str;
        if ((i2 & 16) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        this(i, 0, str3, str2, false);
    }

    public C0R0T(int i, int i2, String recordLocation, String countDownByHand, boolean z) {
        Intrinsics.checkNotNullParameter(recordLocation, "recordLocation");
        Intrinsics.checkNotNullParameter(countDownByHand, "countDownByHand");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = recordLocation;
        this.LJ = countDownByHand;
    }
}
