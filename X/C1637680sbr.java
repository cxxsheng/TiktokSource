package X;

import com.bytedance.android.live.core.utils.functional.Optional;
import defpackage.ECShopBackgroundModuleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sbr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637680sbr<T> extends AbstractC1637700sbt<T> {
    public Optional<T> LIZ;

    @Override // X.AbstractC1637700sbt
    public final void LIZ(Function1<? super T, Unit> next) {
        Intrinsics.checkNotNullParameter(next, "next");
        Optional<T> optional = this.LIZ;
        if (optional != null) {
            ECShopBackgroundModuleV2 eCShopBackgroundModuleV2 = optional.LIZ;
            if (eCShopBackgroundModuleV2 == null) {
                eCShopBackgroundModuleV2 = null;
            }
            next.invoke(eCShopBackgroundModuleV2);
            this.LIZ = null;
        }
    }

    @Override // X.AbstractC1637700sbt
    public final void LIZIZ(T t2, Function1<? super T, Unit> next) {
        Intrinsics.checkNotNullParameter(next, "next");
        this.LIZ = Optional.LIZJ(t2);
    }
}
