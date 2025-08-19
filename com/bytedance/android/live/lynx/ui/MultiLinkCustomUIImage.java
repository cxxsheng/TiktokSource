package com.bytedance.android.live.lynx.ui;

import android.content.Context;
import android.view.View;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.UIImage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MultiLinkCustomUIImage extends UIImage<MultiLinkCustomFrescoImageView> {
    public MultiLinkCustomUIImage(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        this.mDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        Intrinsics.checkNotNull(context);
        return new MultiLinkCustomFrescoImageView(context, this.mDraweeControllerBuilder, null, null, this);
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxUI
    public final FrescoImageView createView(Context context) {
        this.mDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        Intrinsics.checkNotNull(context);
        return new MultiLinkCustomFrescoImageView(context, this.mDraweeControllerBuilder, null, null, this);
    }
}
