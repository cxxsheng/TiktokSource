package com.bytedance.android.annie.service.resource;

import X.C1482800oa3;
import android.webkit.WebResourceRequest;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class RequestConfig {
    public final AnnieResType LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public String LJII;
    public final boolean LJIIIIZZ;
    public final Lazy LJIIIZ;
    public WebResourceRequest LJIIJ;
    public boolean LJIIJJI;

    public final Map<String, Object> LIZ() {
        return (Map) this.LJIIIZ.getValue();
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestConfig:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestConfig)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((RequestConfig) obj).LIZ}, new Object[]{this.LIZ});
    }

    public RequestConfig(AnnieResType resType) {
        boolean z;
        Intrinsics.checkNotNullParameter(resType, "resType");
        this.LIZ = resType;
        if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZ) {
            z = false;
        } else {
            z = true;
        }
        this.LJIIIIZZ = z;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(2));
    }
}
