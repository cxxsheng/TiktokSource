package com.bytedance.android.ec.yata.common.biz.ability;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class YataHeader {
    public final String name;
    public final String value;

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.name);
        sb.append(": ");
        sb.append(this.value);
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || (!Intrinsics.areEqual(YataHeader.class, obj.getClass()))) {
            return false;
        }
        YataHeader yataHeader = (YataHeader) obj;
        if (true ^ Intrinsics.areEqual(this.name, yataHeader.name)) {
            return false;
        }
        return Intrinsics.areEqual(this.value, yataHeader.value);
    }

    public YataHeader(String str, String str2) {
        this.name = str;
        this.value = str2;
    }
}
