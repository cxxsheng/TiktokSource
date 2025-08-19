package com.bytedance.android.live.lynx.element.pullrefresh;

import android.content.Context;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.view.AndroidView;

/* loaded from: classes32.dex */
public final class LynxRefreshFooter extends UIGroup<AndroidView> {
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        return new AndroidView(context);
    }
}
