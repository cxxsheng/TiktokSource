package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kgy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333330kgy {
    public final BulletContainerView LIZ;
    public final ContextProviderFactory LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1333330kgy) {
            return CheckNpe.checkEqual(((C1333330kgy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BulletViewCache:%s,%s", LIZ());
    }

    public C1333330kgy(BulletContainerView bulletView, ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(bulletView, "bulletView");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ = bulletView;
        this.LIZIZ = factory;
    }
}
