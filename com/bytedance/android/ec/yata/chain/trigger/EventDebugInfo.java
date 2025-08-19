package com.bytedance.android.ec.yata.chain.trigger;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public final class EventDebugInfo implements Serializable {
    public final Map<String, Object> totalDebugParams;

    public final EventDebugInfo copy(Map<String, Object> map) {
        return new EventDebugInfo(map);
    }

    public EventDebugInfo() {
        this(new LinkedHashMap());
    }

    public int hashCode() {
        return Objects.hash(this.totalDebugParams);
    }

    public String toString() {
        return CheckNpe.toStringFormat("EventDebugInfo:%s", this.totalDebugParams);
    }

    public EventDebugInfo(Map<String, Object> map) {
        this.totalDebugParams = map;
    }

    public final Object getDebugInfo(String str) {
        return this.totalDebugParams.get(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventDebugInfo)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((EventDebugInfo) obj).totalDebugParams}, new Object[]{this.totalDebugParams});
    }

    public final void addDebugInfo(String str, Function0<? extends Object> function0) {
        this.totalDebugParams.put(str, function0.invoke());
    }
}
