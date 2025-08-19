package com.bytedance.android.live.ai.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RechargeFeatureData {
    public long balance;
    public List<Long> dealList;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.balance), this.dealList};
    }

    public final RechargeFeatureData copy(long j, List<Long> dealList) {
        Intrinsics.checkNotNullParameter(dealList, "dealList");
        return new RechargeFeatureData(j, dealList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RechargeFeatureData) {
            return CheckNpe.checkEqual(((RechargeFeatureData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RechargeFeatureData:%s,%s", getObjects());
    }

    public final long getBalance() {
        return this.balance;
    }

    public final List<Long> getDealList() {
        return this.dealList;
    }

    public final void setBalance(long j) {
        this.balance = j;
    }

    public final void setDealList(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dealList = list;
    }

    public RechargeFeatureData(long j, List<Long> dealList) {
        Intrinsics.checkNotNullParameter(dealList, "dealList");
        this.balance = j;
        this.dealList = dealList;
    }
}
