package com.bytedance.android.btm.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes47.dex */
public final class BtmPageClass {
    public final boolean auto;
    public final String btm;
    public final Class<?> clazz;
    public final String clazzName;
    public final boolean reuse;
    public final boolean singleton;

    private Object[] getObjects() {
        return new Object[]{this.clazz, this.clazzName, this.btm, Boolean.valueOf(this.auto), Boolean.valueOf(this.singleton), Boolean.valueOf(this.reuse)};
    }

    public final BtmPageClass copy(Class<?> cls, String str, String str2, boolean z, boolean z2, boolean z3) {
        return new BtmPageClass(cls, str, str2, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BtmPageClass) {
            return CheckNpe.checkEqual(((BtmPageClass) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BtmPageClass:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getAuto() {
        return this.auto;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final Class<?> getClazz() {
        return this.clazz;
    }

    public final String getClazzName() {
        return this.clazzName;
    }

    public final boolean getReuse() {
        return this.reuse;
    }

    public final boolean getSingleton() {
        return this.singleton;
    }

    public BtmPageClass(Class<?> cls, String str, String str2, boolean z, boolean z2, boolean z3) {
        this.clazz = cls;
        this.clazzName = str;
        this.btm = str2;
        this.auto = z;
        this.singleton = z2;
        this.reuse = z3;
    }
}
