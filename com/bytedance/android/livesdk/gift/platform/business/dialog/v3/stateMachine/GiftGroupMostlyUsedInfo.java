package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes39.dex */
public final class GiftGroupMostlyUsedInfo {
    public final boolean isCurMostlyUsed;
    public final boolean isLoading;
    public final boolean show;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show), Boolean.valueOf(this.isCurMostlyUsed), Boolean.valueOf(this.isLoading)};
    }

    public final GiftGroupMostlyUsedInfo copy(boolean z, boolean z2, boolean z3) {
        return new GiftGroupMostlyUsedInfo(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GiftGroupMostlyUsedInfo) {
            return CheckNpe.checkEqual(((GiftGroupMostlyUsedInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GiftGroupMostlyUsedInfo:%s,%s,%s", getObjects());
    }

    public final boolean getShow() {
        return this.show;
    }

    public final boolean isCurMostlyUsed() {
        return this.isCurMostlyUsed;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public GiftGroupMostlyUsedInfo(boolean z, boolean z2, boolean z3) {
        this.show = z;
        this.isCurMostlyUsed = z2;
        this.isLoading = z3;
    }
}
