package com.bytedance.android.btm.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class HybridContainerClass {
    public final Class<?> clazz;
    public final String clazzName;

    private Object[] getObjects() {
        return new Object[]{this.clazz, this.clazzName};
    }

    public final HybridContainerClass copy(Class<?> cls, String str) {
        return new HybridContainerClass(cls, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HybridContainerClass) {
            return CheckNpe.checkEqual(((HybridContainerClass) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HybridContainerClass:%s,%s", getObjects());
    }

    public final Class<?> getClazz() {
        return this.clazz;
    }

    public final String getClazzName() {
        return this.clazzName;
    }

    public HybridContainerClass() {
        this(null, "");
    }

    public HybridContainerClass(Class<?> cls, String str) {
        this.clazz = cls;
        this.clazzName = str;
    }
}
