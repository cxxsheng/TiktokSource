package com.bytedance.android.btm.api;

import android.app.Activity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes20.dex */
public final class ActivityPageInstance extends BtmPageInstanceV2<Activity> {
    public final boolean auto;
    public final String btm;
    public final Activity page;
    public final boolean reuse;
    public final boolean singleton;
    public final String sourceBtmToken;

    private final Activity component1() {
        return this.page;
    }

    private final String component2() {
        return this.btm;
    }

    private final boolean component3() {
        return this.auto;
    }

    private final boolean component4() {
        return this.singleton;
    }

    private final boolean component5() {
        return this.reuse;
    }

    private final String component6() {
        return this.sourceBtmToken;
    }

    private Object[] getObjects() {
        return new Object[]{this.page, this.btm, Boolean.valueOf(this.auto), Boolean.valueOf(this.singleton), Boolean.valueOf(this.reuse), this.sourceBtmToken};
    }

    public final ActivityPageInstance copy(Activity activity, String str, boolean z, boolean z2, boolean z3, String str2) {
        return new ActivityPageInstance(activity, str, z, z2, z3, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActivityPageInstance) {
            return CheckNpe.checkEqual(((ActivityPageInstance) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ActivityPageInstance:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public ActivityPageInstance(Activity activity, String str, boolean z, boolean z2, boolean z3, String str2) {
        super(activity, str, z, z2, z3, str2);
        this.page = activity;
        this.btm = str;
        this.auto = z;
        this.singleton = z2;
        this.reuse = z3;
        this.sourceBtmToken = str2;
    }
}
