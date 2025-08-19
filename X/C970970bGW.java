package X;

import com.bytedance.kmp.live.base.RoomBaseContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.disposables.Disposable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bGW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970970bGW {
    public final C970930bGS LIZ;
    public final Disposable LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C970970bGW) {
            return CheckNpe.checkEqual(((C970970bGW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SharedDataContextStore$Entry:%s,%s", LIZ());
    }

    public C970970bGW(RoomBaseContext dataContext, Disposable subscription) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        this.LIZ = dataContext;
        this.LIZIZ = subscription;
    }
}
