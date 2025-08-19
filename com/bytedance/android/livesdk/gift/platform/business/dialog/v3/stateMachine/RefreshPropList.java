package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import com.bytedance.android.livesdk.gift.model.IProp;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RefreshPropList extends GiftRepoAction {

    @TraceExclude
    public final List<IProp> propList;
    public final boolean update;

    public final List<IProp> getPropList() {
        return this.propList;
    }

    public final boolean getUpdate() {
        return this.update;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RefreshPropList(List<? extends IProp> propList, boolean z) {
        super("RefreshPropList");
        Intrinsics.checkNotNullParameter(propList, "propList");
        this.propList = propList;
        this.update = z;
    }
}
