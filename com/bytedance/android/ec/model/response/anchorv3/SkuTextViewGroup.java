package com.bytedance.android.ec.model.response.anchorv3;

import android.widget.TextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SkuTextViewGroup {
    public final String LIZ;
    public final List<TextView> LIZIZ;

    public final String getSpecKey() {
        return this.LIZ;
    }

    public final List<TextView> getTextViewList() {
        return this.LIZIZ;
    }

    public SkuTextViewGroup(String str, List<TextView> textViewList) {
        Intrinsics.checkNotNullParameter(textViewList, "textViewList");
        this.LIZ = str;
        this.LIZIZ = textViewList;
    }
}
