package com.bytedance.android.gamecp.common.track;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class TrackViewUtils$getPageParamNodeRootView$1 extends FunctionReferenceImpl implements Function1<View, Boolean> {
    public TrackViewUtils$getPageParamNodeRootView$1(Object obj) {
        super(1, obj, TrackViewUtils.class, "hasPageParamNode", "hasPageParamNode(Landroid/view/View;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(View view) {
        boolean z;
        this.receiver.getClass();
        if (view != null && view.getTag(R.id.jwq) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
