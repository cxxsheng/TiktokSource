package X;

import android.os.Bundle;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.118g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194935118g {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Function1<Bundle, AbsFragment> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C194935118g) {
            return CheckNpe.checkEqual(((C194935118g) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabItemConfig:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C194935118g(String tabName, String tabText, String tabEnterFrom, Function1<? super Bundle, ? extends AbsFragment> fragmentCreator) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(tabText, "tabText");
        Intrinsics.checkNotNullParameter(tabEnterFrom, "tabEnterFrom");
        Intrinsics.checkNotNullParameter(fragmentCreator, "fragmentCreator");
        this.LIZ = tabName;
        this.LIZIZ = tabText;
        this.LIZJ = tabEnterFrom;
        this.LIZLLL = fragmentCreator;
    }
}
