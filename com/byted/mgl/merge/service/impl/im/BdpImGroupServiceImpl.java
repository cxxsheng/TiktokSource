package com.byted.mgl.merge.service.impl.im;

import android.app.Activity;
import com.byted.mgl.merge.service.api.im.BdpImGroupService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpImGroupServiceImpl implements BdpImGroupService {
    @Override // com.byted.mgl.merge.service.api.im.BdpImGroupService
    public void joinUnionGroup(Activity activity, String cid, String str, int i, String enterMethod, String enterFrom, int i2, BdpImGroupService.JoinUnionGroupListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }
}
