package X;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.views.MentionTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e3G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078070e3G {
    public final RecyclerView.ViewHolder LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final TextView LIZLLL;
    public final Comment LJ;
    public final boolean LJFF;
    public final Boolean LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1078070e3G)) {
            return false;
        }
        C1078070e3G c1078070e3G = (C1078070e3G) obj;
        return Intrinsics.areEqual(this.LIZ, c1078070e3G.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1078070e3G.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1078070e3G.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1078070e3G.LIZLLL) && Intrinsics.areEqual(this.LJ, c1078070e3G.LJ) && this.LJFF == c1078070e3G.LJFF && Intrinsics.areEqual(this.LJI, c1078070e3G.LJI) && this.LJII == c1078070e3G.LJII;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        TextView textView = this.LIZLLL;
        int iHashCode2 = (iHashCode + (textView == null ? 0 : textView.hashCode())) * 31;
        Comment comment = this.LJ;
        int iHashCode3 = (((iHashCode2 + (comment == null ? 0 : comment.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Boolean bool = this.LJI;
        return ((iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeNewStyleParams(holder=");
        sb.append(this.LIZ);
        sb.append(", textContent=");
        sb.append(this.LIZIZ);
        sb.append(", time=");
        sb.append(this.LIZJ);
        sb.append(", textView=");
        sb.append(this.LIZLLL);
        sb.append(", comment=");
        sb.append(this.LJ);
        sb.append(", isDeleted=");
        sb.append(this.LJFF);
        sb.append(", isNoDisturb=");
        sb.append(this.LJI);
        sb.append(", endColor=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1078070e3G(RecyclerView.ViewHolder holder, String textContent, String time, MentionTextView mentionTextView, Comment comment, boolean z, Boolean bool, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        Intrinsics.checkNotNullParameter(time, "time");
        this.LIZ = holder;
        this.LIZIZ = textContent;
        this.LIZJ = time;
        this.LIZLLL = mentionTextView;
        this.LJ = comment;
        this.LJFF = z;
        this.LJI = bool;
        this.LJII = i;
    }
}
