package X;

import android.view.View;
import com.ss.android.ugc.aweme.profile.experiment.CardTitleConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11EY, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11EY {
    public final String LIZ;
    public final int LIZIZ;
    public CardTitleConfig LIZJ;
    public final View.OnClickListener LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11EY) {
            return CheckNpe.checkEqual(((C11EY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskConfig:%s,%s,%s,%s", LIZ());
    }

    public C11EY(String type, int i, CardTitleConfig cardTitleConfig, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cardTitleConfig, "cardTitleConfig");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = cardTitleConfig;
        this.LIZLLL = onClickListener;
    }
}
