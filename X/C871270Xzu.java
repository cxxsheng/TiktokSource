package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xzu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871270Xzu {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final ImageView LIZLLL;
    public final TextView LJ;
    public InterfaceC871320Xzz LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C871270Xzu)) {
            return false;
        }
        C871270Xzu c871270Xzu = (C871270Xzu) obj;
        return Intrinsics.areEqual(this.LIZ, c871270Xzu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c871270Xzu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c871270Xzu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c871270Xzu.LIZLLL) && Intrinsics.areEqual(this.LJ, c871270Xzu.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        ImageView imageView = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (imageView == null ? 0 : imageView.hashCode())) * 31;
        TextView textView = this.LJ;
        return iHashCode3 + (textView != null ? textView.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggAndDialogData(context=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", diggView=");
        sb.append(this.LIZLLL);
        sb.append(", diggCountView=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C871270Xzu(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = "general_search";
        this.LIZLLL = null;
        this.LJ = null;
    }
}
