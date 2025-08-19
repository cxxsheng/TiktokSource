package com.bytedance.android.ec.base.pdp;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PDPPreloadStrategy {
    public static final Companion Companion = new Companion();
    public static final PDPPreloadStrategy LIZIZ = new PDPPreloadStrategy(PackDataSource.STANDARD);
    public final PackDataSource LIZ;

    public static final class Companion {
        public final PDPPreloadStrategy getDEFAULT() {
            return PDPPreloadStrategy.LIZIZ;
        }
    }

    public final PackDataSource getDataSource() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PDPPreloadStrategy:%s", this.LIZ);
    }

    public PDPPreloadStrategy(PackDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LIZ = dataSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PDPPreloadStrategy)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((PDPPreloadStrategy) obj).LIZ}, new Object[]{this.LIZ});
    }
}
