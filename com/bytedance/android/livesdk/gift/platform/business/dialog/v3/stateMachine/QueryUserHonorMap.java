package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class QueryUserHonorMap extends GiftRepoAction {

    @TraceExclude
    public final Map<String, Object> userHonorMap;

    public final Map<String, Object> getUserHonorMap() {
        return this.userHonorMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueryUserHonorMap(Map<String, Object> userHonorMap) {
        super("QueryUserHonorMap");
        Intrinsics.checkNotNullParameter(userHonorMap, "userHonorMap");
        this.userHonorMap = userHonorMap;
    }
}
