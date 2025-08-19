package cn.ever.cloud.android.services.task.entity;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ProviderKey {
    public final Long[] inner;

    public final Long[] getInner() {
        return this.inner;
    }

    public ProviderKey(Long[] inner) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        this.inner = inner;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ProviderKey)) {
            return false;
        }
        return Arrays.equals(this.inner, ((ProviderKey) obj).inner);
    }
}
