package com.bytedance.android.ec.store.prefetch;

import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class PrefetchJobKey<T> implements Serializable {
    public final Class<T> clazz;
    public final Lazy hash$delegate;
    public final String jobId;
    public final String jobName;

    public int hashCode() {
        return ((Number) this.hash$delegate.getValue()).intValue();
    }

    public final int genHashCode() {
        return (((this.clazz.hashCode() * 31) + this.jobId.hashCode()) * 31) + this.jobName.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrefetchJobKey)) {
            return false;
        }
        PrefetchJobKey prefetchJobKey = (PrefetchJobKey) obj;
        if (Intrinsics.areEqual(this.clazz, prefetchJobKey.clazz) && Intrinsics.areEqual(this.jobId, prefetchJobKey.jobId) && Intrinsics.areEqual(this.jobName, prefetchJobKey.jobName)) {
            return true;
        }
        return false;
    }

    public PrefetchJobKey(Class<T> clazz, String jobId, String jobName) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(jobName, "jobName");
        this.clazz = clazz;
        this.jobId = jobId;
        this.jobName = jobName;
        this.hash$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Integer>(this) { // from class: com.bytedance.android.ec.store.prefetch.PrefetchJobKey$hash$2
            public final /* synthetic */ PrefetchJobKey<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(this.this$0.genHashCode());
            }
        });
    }
}
