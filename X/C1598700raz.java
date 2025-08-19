package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0raz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598700raz implements InterfaceC775090ULw {
    public final String a;
    public final String b;
    public final String c;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1598700raz) {
            return CheckNpe.checkEqual(((C1598700raz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BusinessDanmakuInfo:%s,%s,%s", LIZ());
    }

    public C1598700raz(String businessId, String resourceId, String resourceScene) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(resourceScene, "resourceScene");
        this.a = businessId;
        this.b = resourceId;
        this.c = resourceScene;
    }
}
