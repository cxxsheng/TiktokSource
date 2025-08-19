package X;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193700h3l {
    public final String LIZ;
    public final LinearLayout LIZIZ;
    public final TextView LIZJ;
    public final ImageView LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1193700h3l) {
            return CheckNpe.checkEqual(((C1193700h3l) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchInterestFilterViewHolder$ClickableAreaView:%s,%s,%s,%s", LIZ());
    }

    public C1193700h3l(String key, LinearLayout containerView, TextView textView, ImageView indicatorView) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(indicatorView, "indicatorView");
        this.LIZ = key;
        this.LIZIZ = containerView;
        this.LIZJ = textView;
        this.LIZLLL = indicatorView;
    }
}
