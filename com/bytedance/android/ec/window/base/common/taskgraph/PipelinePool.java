package com.bytedance.android.ec.window.base.common.taskgraph;

import X.C1G3B;
import X.C610310Npy;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PipelinePool {
    public static final AtomicLong LIZ = new AtomicLong(Long.MIN_VALUE);
    public static final ConcurrentHashMap<PipelineId, C1G3B<?>> LIZIZ = new ConcurrentHashMap<>();

    public static final class PipelineId implements Serializable {
        public static final C610310Npy Companion = new Object() { // from class: X.0Npy
        };
        public final long id;

        public int hashCode() {
            long j = this.id;
            return (int) (j ^ (j >>> 32));
        }

        public PipelineId(long j) {
            this.id = j;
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
            if (!Intrinsics.areEqual(PipelineId.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.common.taskgraph.PipelinePool.PipelineId");
            if (this.id == ((PipelineId) obj).id) {
                return true;
            }
            return false;
        }
    }
}
