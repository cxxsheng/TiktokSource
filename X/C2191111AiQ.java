package X;

import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AiQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191111AiQ {
    public final TabInfo LIZ;
    public final String LIZIZ;
    public final LinearLayout.LayoutParams LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2191111AiQ) {
            return CheckNpe.checkEqual(((C2191111AiQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabItemCreateConfig:%s,%s,%s", LIZ());
    }

    public C2191111AiQ(TabInfo tabInfo, String title, LinearLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        this.LIZ = tabInfo;
        this.LIZIZ = title;
        this.LIZJ = layoutParams;
    }
}
