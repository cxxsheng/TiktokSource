package com.bytedance.android.btm.api.bst;

import android.app.Activity;
import com.bytedance.android.btm.api.model.EventModelV1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class EmptyBstInnerService implements IBstInnerService {
    @Override // com.bytedance.android.btm.api.bst.IBstInnerService
    public void forceUploadAlog() {
    }

    @Override // com.bytedance.android.btm.api.bst.IBstInnerService
    public void hookApplog(EventModelV1 eventModelV1) {
    }

    @Override // com.bytedance.android.btm.api.bst.IBstInnerService
    public void init() {
    }

    @Override // com.bytedance.android.btm.api.bst.IBstInnerService
    public void monitor(int i, String str, String str2, Throwable th, boolean z, boolean z2, Function1<? super JSONObject, Unit> function1) {
    }

    @Override // com.bytedance.android.btm.api.bst.IBstInnerService
    public Activity pickTopActivity() {
        return null;
    }
}
