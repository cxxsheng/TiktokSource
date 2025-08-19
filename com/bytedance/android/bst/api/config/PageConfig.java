package com.bytedance.android.bst.api.config;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PageConfig {
    public boolean useHighFrequencyDrawEvent;

    public final boolean getUseHighFrequencyDrawEvent() {
        return this.useHighFrequencyDrawEvent;
    }

    public int hashCode() {
        if (this.useHighFrequencyDrawEvent) {
            return 1231;
        }
        return 1237;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageConfig(useHighFrequencyDrawEvent=");
        sb.append(this.useHighFrequencyDrawEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setUseHighFrequencyDrawEvent(boolean z) {
        this.useHighFrequencyDrawEvent = z;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(PageConfig.class, cls)) {
            return false;
        }
        if (obj != null) {
            if (this.useHighFrequencyDrawEvent == ((PageConfig) obj).useHighFrequencyDrawEvent) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.bst.api.config.PageConfig");
    }
}
