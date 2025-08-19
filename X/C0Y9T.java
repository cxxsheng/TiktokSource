package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y9T, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y9T {
    public final String LIZ;
    public final InterfaceC872350Y3y<Aweme> LIZIZ;
    public final View LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0Y9T) {
            return CheckNpe.checkEqual(((C0Y9T) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeObserverBundle:%s,%s,%s", LIZ());
    }

    public C0Y9T(View itemView, InterfaceC872350Y3y observer, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = key;
        this.LIZIZ = observer;
        this.LIZJ = itemView;
    }
}
