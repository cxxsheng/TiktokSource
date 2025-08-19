package com.alibaba.gaiax.render.view.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GXBlurBitmapDrawable extends BitmapDrawable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXBlurBitmapDrawable(Resources res, Bitmap bitmap) {
        super(res, bitmap);
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
    }
}
