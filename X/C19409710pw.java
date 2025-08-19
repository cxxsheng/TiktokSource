package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19409710pw {
    public final CardEntry LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final IProfileCardEntryView LJI;
    public final HashMap<String, String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19409710pw)) {
            return false;
        }
        C19409710pw c19409710pw = (C19409710pw) obj;
        return Intrinsics.areEqual(this.LIZ, c19409710pw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19409710pw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19409710pw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19409710pw.LIZLLL) && this.LJ == c19409710pw.LJ && Intrinsics.areEqual(this.LJFF, c19409710pw.LJFF) && Intrinsics.areEqual(this.LJI, c19409710pw.LJI) && Intrinsics.areEqual(this.LJII, c19409710pw.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        HashMap<String, String> map = this.LJII;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardPageDurationParams(cardEntry=");
        sb.append(this.LIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", index=");
        sb.append(this.LIZLLL);
        sb.append(", isRedDot=");
        sb.append(this.LJ);
        sb.append(", functionPosition=");
        sb.append(this.LJFF);
        sb.append(", view=");
        sb.append(this.LJI);
        sb.append(", mobExt=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19409710pw(CardEntry cardEntry, String toUserId, String type, String index, int i, String functionPosition, IProfileCardEntryView view, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(cardEntry, "cardEntry");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(functionPosition, "functionPosition");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = cardEntry;
        this.LIZIZ = toUserId;
        this.LIZJ = type;
        this.LIZLLL = index;
        this.LJ = i;
        this.LJFF = functionPosition;
        this.LJI = view;
        this.LJII = map;
    }
}
