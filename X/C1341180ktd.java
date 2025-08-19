package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ktd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341180ktd {
    public final Function0<Unit> LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final Function0<Unit> LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public Boolean LJIIIZ;

    public C1341180ktd() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1341180ktd)) {
            return false;
        }
        C1341180ktd c1341180ktd = (C1341180ktd) obj;
        return Intrinsics.areEqual(this.LIZ, c1341180ktd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1341180ktd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1341180ktd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1341180ktd.LIZLLL) && this.LJ == c1341180ktd.LJ && Intrinsics.areEqual(this.LJFF, c1341180ktd.LJFF);
    }

    public final int hashCode() {
        Function0<Unit> function0 = this.LIZ;
        int iHashCode = (((((((((function0 == null ? 0 : function0.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Function0<Unit> function02 = this.LJFF;
        return iHashCode + (function02 != null ? function02.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InvokeChooseFoldersDialogWhenClickBean(triggerClick=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", clickFrom=");
        sb.append(this.LIZLLL);
        sb.append(", needNoticeAfterCancel=");
        sb.append(this.LJ);
        sb.append(", mobCallBack=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1341180ktd(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = null;
        this.LIZIZ = aweme;
        this.LIZJ = enterFrom;
        this.LIZLLL = "favourite_folder_add_btn";
        this.LJ = false;
        this.LJFF = null;
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
    }
}
