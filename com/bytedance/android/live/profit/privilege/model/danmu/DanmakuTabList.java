package com.bytedance.android.live.profit.privilege.model.danmu;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DanmakuTabList {
    public final int adminTabIndex;
    public final String errorReason;
    public final boolean hasAdminTab;
    public final boolean isPrivilegeBarrageAvailable;
    public final List<ITabItem> list;
    public final int shadowType;

    private Object[] getObjects() {
        return new Object[]{this.list, Boolean.valueOf(this.isPrivilegeBarrageAvailable), Boolean.valueOf(this.hasAdminTab), Integer.valueOf(this.adminTabIndex), Integer.valueOf(this.shadowType), this.errorReason};
    }

    public final DanmakuTabList copy(List<ITabItem> list, boolean z, boolean z2, int i, int i2, String errorReason) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(errorReason, "errorReason");
        return new DanmakuTabList(list, z, z2, i, i2, errorReason);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DanmakuTabList) {
            return CheckNpe.checkEqual(((DanmakuTabList) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DanmakuTabList:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getAdminTabIndex() {
        return this.adminTabIndex;
    }

    public final String getErrorReason() {
        return this.errorReason;
    }

    public final boolean getHasAdminTab() {
        return this.hasAdminTab;
    }

    public final List<ITabItem> getList() {
        return this.list;
    }

    public final int getShadowType() {
        return this.shadowType;
    }

    public final boolean isPrivilegeBarrageAvailable() {
        return this.isPrivilegeBarrageAvailable;
    }

    public final boolean isEmpty() {
        return this.list.isEmpty();
    }

    public DanmakuTabList() {
        this(new ArrayList(), true, false, -1, 0, "");
    }

    public DanmakuTabList(List<ITabItem> list, boolean z, boolean z2, int i, int i2, String errorReason) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(errorReason, "errorReason");
        this.list = list;
        this.isPrivilegeBarrageAvailable = z;
        this.hasAdminTab = z2;
        this.adminTabIndex = i;
        this.shadowType = i2;
        this.errorReason = errorReason;
    }
}
