package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06N3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06N3 {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public C06N3() {
        int i = 0;
        this(i, i, NitaOptAB.OPEN_ALL);
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTips(state=");
        int i = this.LIZ;
        String str2 = "unknown";
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    str = "unknown";
                } else {
                    str = "hide";
                }
            } else {
                str = "show";
            }
        } else {
            str = "init";
        }
        sb.append(str);
        sb.append(", source=");
        int i2 = this.LIZIZ;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    str2 = "recommend";
                }
            } else {
                str2 = "stall";
            }
        } else {
            str2 = "none";
        }
        sb.append(str2);
        sb.append(", content='");
        sb.append(this.LIZJ);
        sb.append("', agreeText='");
        sb.append(this.LIZLLL);
        sb.append("', enableClose=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C06N3(int i, int i2, int i3) {
        String str;
        int i4 = i2;
        int i5 = (i3 & 1) != 0 ? 0 : i;
        i4 = (i3 & 2) != 0 ? 0 : i4;
        if ((i3 & 4) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(i5, i4, str, (i3 & 8) == 0 ? null : "", (i3 & 16) != 0, null, null);
    }

    public C06N3(int i, int i2, String content, String agreeText, boolean z, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(agreeText, "agreeText");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = content;
        this.LIZLLL = agreeText;
        this.LJ = z;
        this.LJFF = function0;
        this.LJI = function02;
    }
}
