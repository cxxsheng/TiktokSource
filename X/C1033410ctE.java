package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033410ctE {
    public final Context LIZ;
    public final C1082020e9d LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1033410ctE) {
            return CheckNpe.checkEqual(((C1033410ctE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SharePanelHeadContext:%s,%s", LIZ());
    }

    public C1033410ctE(Context context, C1082020e9d config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = context;
        this.LIZIZ = config;
    }
}
