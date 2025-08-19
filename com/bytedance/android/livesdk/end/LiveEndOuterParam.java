package com.bytedance.android.livesdk.end;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class LiveEndOuterParam {
    public Function1<? super String, Unit> updateTitle;

    public final Function1<String, Unit> getUpdateTitle() {
        return this.updateTitle;
    }

    public final void setUpdateTitle(Function1<? super String, Unit> function1) {
        this.updateTitle = function1;
    }
}
