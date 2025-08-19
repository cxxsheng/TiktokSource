package com.bytedance.android.ec.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ECAnnieSchemaSetting {

    @SerializedName("hook_schema_list")
    public final List<AnnieSchemaItem> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECAnnieSchemaSetting) && Intrinsics.areEqual(this.LIZ, ((ECAnnieSchemaSetting) obj).LIZ);
    }

    public final int hashCode() {
        List<AnnieSchemaItem> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAnnieSchemaSetting(hookSchemaSetting=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AnnieSchemaItem> getHookSchemaSetting() {
        return this.LIZ;
    }

    public ECAnnieSchemaSetting() {
        this(null);
    }

    public ECAnnieSchemaSetting(List<AnnieSchemaItem> list) {
        this.LIZ = list;
    }
}
