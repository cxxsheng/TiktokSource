package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tZH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674520tZH {
    public final View LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Aweme LJII;
    public final Function1<Boolean, Unit> LJIIIIZZ;
    public final Function2<Boolean, Integer, Unit> LJIIIZ;

    public C1674520tZH() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1674520tZH)) {
            return false;
        }
        C1674520tZH c1674520tZH = (C1674520tZH) obj;
        return Intrinsics.areEqual(this.LIZ, c1674520tZH.LIZ) && this.LIZIZ == c1674520tZH.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1674520tZH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1674520tZH.LIZLLL) && Intrinsics.areEqual(this.LJ, c1674520tZH.LJ) && Intrinsics.areEqual(this.LJFF, c1674520tZH.LJFF) && Intrinsics.areEqual(this.LJI, c1674520tZH.LJI) && Intrinsics.areEqual(this.LJII, c1674520tZH.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1674520tZH.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1674520tZH.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Aweme aweme = this.LJII;
        int iHashCode6 = (((iHashCode5 + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        Function2<Boolean, Integer, Unit> function2 = this.LJIIIZ;
        return iHashCode6 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentNotesDiggParams(view=");
        sb.append(this.LIZ);
        sb.append(", isDiggBefore=");
        sb.append(this.LIZIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZJ);
        sb.append(", uid=");
        sb.append(this.LIZLLL);
        sb.append(", preDiggCount=");
        sb.append(this.LJ);
        sb.append(", notesType=");
        sb.append(this.LJFF);
        sb.append(", notesScope=");
        sb.append(this.LJI);
        sb.append(", aweme=");
        sb.append(this.LJII);
        sb.append(", updateDiggCallBack=");
        sb.append(this.LJIIIIZZ);
        sb.append(", successCallback=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1674520tZH(View view, boolean z, String str, String uid, String str2, Integer num, Integer num2, Aweme aweme, Function1 updateDiggCallBack) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(updateDiggCallBack, "updateDiggCallBack");
        this.LIZ = view;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = uid;
        this.LJ = str2;
        this.LJFF = num;
        this.LJI = num2;
        this.LJII = aweme;
        this.LJIIIIZZ = updateDiggCallBack;
        this.LJIIIZ = null;
    }
}
