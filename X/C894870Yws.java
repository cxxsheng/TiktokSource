package X;

import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894870Yws {
    public final BulletContainerView LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C894870Yws) {
            return CheckNpe.checkEqual(((C894870Yws) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BulletViewCache:%s,%s,%s", LIZ());
    }

    public C894870Yws(BulletContainerView bulletView, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(bulletView, "bulletView");
        this.LIZ = bulletView;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
