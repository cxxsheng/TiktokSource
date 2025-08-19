package com.bytedance.android.ec.window.base.shop;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public abstract class WindowPrefetchJobKey<T> implements Serializable {

    @SerializedName("clazz")
    public final Class<T> clazz;
    public final Lazy hash$delegate;

    @SerializedName("job_id")
    public final String jobId;

    @SerializedName("job_name")
    public final String jobName;

    public WindowPrefetchJobKey() {
        this(null, String.valueOf(System.nanoTime()), "");
    }

    public int hashCode() {
        return ((Number) this.hash$delegate.getValue()).intValue();
    }

    public final int genHashCode() {
        int iHashCode;
        int iHashCode2;
        Class<T> cls = this.clazz;
        int iHashCode3 = 0;
        if (cls != null) {
            iHashCode = cls.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.jobId;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.jobName;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        }
        return i2 + iHashCode3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowPrefetchJobKey)) {
            return false;
        }
        WindowPrefetchJobKey windowPrefetchJobKey = (WindowPrefetchJobKey) obj;
        if (Intrinsics.areEqual(this.clazz, windowPrefetchJobKey.clazz) && Intrinsics.areEqual(this.jobId, windowPrefetchJobKey.jobId) && Intrinsics.areEqual(this.jobName, windowPrefetchJobKey.jobName)) {
            return true;
        }
        return false;
    }

    public WindowPrefetchJobKey(Class<T> cls, String str, String str2) {
        this.clazz = cls;
        this.jobId = str;
        this.jobName = str2;
        this.hash$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 11));
    }
}
