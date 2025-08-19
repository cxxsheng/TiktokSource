package com.bytedance.android.btm.api;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes20.dex */
public final class FragmentPageInstance extends BtmPageInstanceV2<Fragment> {
    public final boolean auto;
    public final String btm;
    public final Fragment page;
    public final boolean reuse;
    public final boolean singleton;
    public final String sourceBtmToken;

    private final Fragment component1() {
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

    public final FragmentPageInstance copy(Fragment fragment, String str, boolean z, boolean z2, boolean z3, String str2) {
        return new FragmentPageInstance(fragment, str, z, z2, z3, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FragmentPageInstance) {
            return CheckNpe.checkEqual(((FragmentPageInstance) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FragmentPageInstance:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public FragmentPageInstance(Fragment fragment, String str, boolean z, boolean z2, boolean z3, String str2) {
        super(fragment, str, z, z2, z3, str2);
        this.page = fragment;
        this.btm = str;
        this.auto = z;
        this.singleton = z2;
        this.reuse = z3;
        this.sourceBtmToken = str2;
    }
}
