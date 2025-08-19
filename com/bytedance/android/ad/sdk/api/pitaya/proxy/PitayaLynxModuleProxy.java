package com.bytedance.android.ad.sdk.api.pitaya.proxy;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PitayaLynxModuleProxy {
    public final Class<?> module;
    public final String name;
    public final String params;

    public PitayaLynxModuleProxy() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.name, this.module, this.params};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PitayaLynxModuleProxy) {
            return CheckNpe.checkEqual(((PitayaLynxModuleProxy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PitayaLynxModuleProxy:%s,%s,%s", LIZ());
    }

    public final Class<?> getModule() {
        return this.module;
    }

    public final String getName() {
        return this.name;
    }

    public final String getParams() {
        return this.params;
    }

    public PitayaLynxModuleProxy(Class module, String params) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(params, "params");
        this.name = "PTYLynxBridgeModule";
        this.module = module;
        this.params = params;
    }
}
