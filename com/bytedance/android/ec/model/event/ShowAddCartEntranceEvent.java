package com.bytedance.android.ec.model.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShowAddCartEntranceEvent {
    public final String LIZ;
    public final long LIZIZ;

    public final long getDelay() {
        return this.LIZIZ;
    }

    public final String getSchema() {
        return this.LIZ;
    }

    public ShowAddCartEntranceEvent(String schema, long j) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = schema;
        this.LIZIZ = j;
    }
}
