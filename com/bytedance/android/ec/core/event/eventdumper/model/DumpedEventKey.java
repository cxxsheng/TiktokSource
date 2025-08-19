package com.bytedance.android.ec.core.event.eventdumper.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DumpedEventKey implements Serializable {

    @SerializedName("is_declared")
    public boolean isDeclared;

    @SerializedName("key_name")
    public String keyName;

    public final DumpedEventKey copy(String str, boolean z) {
        return new DumpedEventKey(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DumpedEventKey)) {
            return false;
        }
        DumpedEventKey dumpedEventKey = (DumpedEventKey) obj;
        return Intrinsics.areEqual(this.keyName, dumpedEventKey.keyName) && this.isDeclared == dumpedEventKey.isDeclared;
    }

    public int hashCode() {
        String str = this.keyName;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.isDeclared ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DumpedEventKey(keyName=");
        sb.append(this.keyName);
        sb.append(", isDeclared=");
        sb.append(this.isDeclared);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getKeyName() {
        return this.keyName;
    }

    public final boolean isDeclared() {
        return this.isDeclared;
    }

    public DumpedEventKey() {
        this(null, false);
    }

    public final void setDeclared(boolean z) {
        this.isDeclared = z;
    }

    public final void setKeyName(String str) {
        this.keyName = str;
    }

    public DumpedEventKey(String str, boolean z) {
        this.keyName = str;
        this.isDeclared = z;
    }
}
