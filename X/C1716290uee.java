package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716290uee {
    public int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;

    public final String toString() {
        String string;
        boolean z;
        String string2;
        String string3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type is ");
        sb.append(this.LIZ);
        sb.append(" theme is ");
        if (this.LIZJ.length() == 0) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114c8f);
            Intrinsics.checkNotNull(string);
        } else {
            string = this.LIZJ;
        }
        sb.append(string);
        sb.append(" eduBubbleStr ");
        if (this.LIZLLL.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114c90);
            Intrinsics.checkNotNull(string2);
        } else {
            string2 = this.LIZLLL;
        }
        sb.append(string2);
        sb.append(" leadBubbleStr ");
        if (this.LJ.length() == 0) {
            string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114c90);
            Intrinsics.checkNotNull(string3);
        } else {
            string3 = this.LJ;
        }
        sb.append(string3);
        sb.append(" id ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1716290uee(int i, String urgeCycleId) {
        Intrinsics.checkNotNullParameter(urgeCycleId, "urgeCycleId");
        this.LIZ = i;
        this.LIZIZ = urgeCycleId;
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
    }
}
