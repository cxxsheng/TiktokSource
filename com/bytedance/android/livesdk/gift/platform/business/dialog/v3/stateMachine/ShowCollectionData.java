package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class ShowCollectionData {
    public final boolean canShow;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.canShow)};
    }

    public final ShowCollectionData copy(boolean z) {
        return new ShowCollectionData(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShowCollectionData) {
            return CheckNpe.checkEqual(((ShowCollectionData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShowCollectionData:%s", getObjects());
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public ShowCollectionData() {
        this(false);
    }

    public ShowCollectionData(boolean z) {
        this.canShow = z;
    }
}
