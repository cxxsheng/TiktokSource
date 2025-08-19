package com.bytedance.android.live.lynx.ui;

import android.content.Context;
import android.view.View;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.UIImage;

/* loaded from: classes32.dex */
public class CustomUiImage extends UIImage<FrescoImageView> {
    public CustomUiImage(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxUI
    public final /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxUI
    public final FrescoImageView createView(Context context) {
        FrescoImageView frescoImageViewCreateView = super.createView(context);
        frescoImageViewCreateView.setFadeDuration(300);
        return frescoImageViewCreateView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "fade-duration")
    public void setFadeDuration(int i) {
        if (getView() != 0) {
            ((FrescoImageView) getView()).setFadeDuration(i);
        }
    }
}
