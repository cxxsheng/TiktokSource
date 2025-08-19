package com.android.ttcjpaysdk.base.ktextension;

import android.graphics.Paint;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CJPayCanvasExtensionKt {
    public static final Paint setMyFakeBoldText(Paint paint, boolean z) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        paint.setFakeBoldText(z);
        return paint;
    }
}
