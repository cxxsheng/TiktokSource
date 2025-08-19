package com.bytedance.android.ecom.arch.slice.action;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes53.dex */
public final class ExecuteContext {
    public final Function2<String, Map<String, ? extends Object>, Unit> LIZ;
    public final Map<String, Object> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExecuteContext) {
            return CheckNpe.checkEqual(((ExecuteContext) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExecuteContext:%s,%s", LIZ());
    }

    public final Function2<String, Map<String, ? extends Object>, Unit> getNext() {
        return this.LIZ;
    }

    public final Map<String, Object> getPreResult() {
        return this.LIZIZ;
    }

    public ExecuteContext(Map map, Function2 function2) {
        this.LIZ = function2;
        this.LIZIZ = map;
    }
}
