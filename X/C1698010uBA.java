package X;

import android.view.View;
import com.ss.android.ugc.aweme.playlet.common.SeriesTabEnum;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uBA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698010uBA {
    public final String LIZ;
    public final View LIZIZ;
    public final SeriesTabEnum LIZJ;
    public int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1698010uBA) {
            return CheckNpe.checkEqual(((C1698010uBA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PocketVideoListDialog$PocketPage:%s,%s,%s,%s", LIZ());
    }

    public C1698010uBA(String name, View view, SeriesTabEnum tabType, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ = name;
        this.LIZIZ = view;
        this.LIZJ = tabType;
        this.LIZLLL = i;
    }
}
