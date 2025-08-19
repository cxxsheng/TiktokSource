package com.bytedance.android.anniex.assemble.initialize.impl;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.anniex.lite.base.IAnnieXHostActivityService;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class DefaultAnnieXHostActivityService implements IAnnieXHostActivityService {
    @Override // com.bytedance.android.anniex.lite.base.IAnnieXHostActivityService
    public final boolean LJJJZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity topResumeActivity = AppMonitor.INSTANCE.getTopResumeActivity();
        if (topResumeActivity != null && Intrinsics.areEqual(topResumeActivity, context)) {
            return true;
        }
        return false;
    }
}
