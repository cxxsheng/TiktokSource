package com.bytedance.android.btm.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* loaded from: classes47.dex */
public final class BtmPageInstance {
    public final boolean auto;
    public final String btm;
    public final WeakReference<Object> pageRef;
    public final boolean reuse;
    public final boolean singleton;
    public final String sourceBtmToken;

    private Object[] getObjects() {
        return new Object[]{this.pageRef, this.btm, Boolean.valueOf(this.auto), Boolean.valueOf(this.singleton), Boolean.valueOf(this.reuse), this.sourceBtmToken};
    }

    public final BtmPageInstance copy(WeakReference<Object> weakReference, String str, boolean z, boolean z2, boolean z3, String str2) {
        return new BtmPageInstance(weakReference, str, z, z2, z3, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BtmPageInstance) {
            return CheckNpe.checkEqual(((BtmPageInstance) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BtmPageInstance:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getAuto() {
        return this.auto;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final WeakReference<Object> getPageRef() {
        return this.pageRef;
    }

    public final boolean getReuse() {
        return this.reuse;
    }

    public final boolean getSingleton() {
        return this.singleton;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final PageProp getProp() {
        return new PageProp(this.btm, this.auto, this.singleton, this.reuse, this.sourceBtmToken);
    }

    public BtmPageInstance(WeakReference<Object> weakReference, String str, boolean z, boolean z2, boolean z3, String str2) {
        this.pageRef = weakReference;
        this.btm = str;
        this.auto = z;
        this.singleton = z2;
        this.reuse = z3;
        this.sourceBtmToken = str2;
    }
}
