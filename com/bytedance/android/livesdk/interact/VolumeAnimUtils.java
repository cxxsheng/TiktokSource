package com.bytedance.android.livesdk.interact;

import X.C0QE3;
import X.C0QE4;
import X.C0QE5;
import X.C0QE6;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;

/* loaded from: classes8.dex */
public class VolumeAnimUtils {
    public static C0QE5 LJI = C0QE4.LIZ.getValue();
    public final HSImageView LIZ;
    public IImageModel LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public Bitmap LJFF;

    public void stopWhenAnimEnd() {
        this.LIZLLL = true;
    }

    public VolumeAnimUtils(HSImageView hSImageView) {
        this.LIZ = hSImageView;
        LJI = C0QE4.LIZ.getValue();
    }

    public void invalidateState(String str) {
        this.LIZLLL = false;
        if (!TextUtils.equals(str, this.LIZJ)) {
            this.LIZJ = str;
        }
        HSImageView hSImageView = this.LIZ;
        if (hSImageView == null || hSImageView.getController() != null) {
            return;
        }
        LIZIZ(str);
    }

    public void invalidateState(IImageModel iImageModel) {
        this.LIZLLL = false;
        this.LJ = false;
        if (iImageModel != null && !iImageModel.equals(this.LIZIZ)) {
            this.LIZIZ = iImageModel;
        }
        HSImageView hSImageView = this.LIZ;
        if (hSImageView == null || hSImageView.getController() != null) {
            return;
        }
        LIZ(this.LIZIZ);
    }

    public void invalidateStateWithEffect(IImageModel iImageModel) {
        this.LIZLLL = false;
        this.LJ = true;
        if (iImageModel != null && !iImageModel.equals(this.LIZIZ)) {
            this.LIZIZ = iImageModel;
        }
        HSImageView hSImageView = this.LIZ;
        if (hSImageView != null && hSImageView.getController() != null && this.LIZ.LJI()) {
            return;
        }
        LIZ(this.LIZIZ);
    }

    public final void LIZ(IImageModel iImageModel) {
        if (this.LIZ == null) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.LIZ.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, iImageModel));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C0QE3(this, iImageModel));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        if (this.LJFF != null) {
            this.LIZ.getHierarchy().setPlaceholderImage(new BitmapDrawable(this.LJFF));
        }
        this.LIZ.setController(abstractDraweeControllerBuild);
    }

    public final void LIZIZ(String str) {
        if (this.LIZ == null) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.LIZ.getController());
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(str);
        pipelineDraweeControllerBuilder.setControllerListener(new C0QE6(this, str));
        pipelineDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
        if (this.LJFF != null) {
            this.LIZ.getHierarchy().setPlaceholderImage(new BitmapDrawable(this.LJFF));
        }
        this.LIZ.setController(abstractDraweeControllerBuild);
    }

    public static int getVolumeState(int i, boolean z) {
        C0QE5 value;
        if (z) {
            value = LJI;
        } else {
            value = C0QE4.LIZ.getValue();
        }
        if (i <= 30) {
            return 0;
        }
        if (i <= value.LIZ) {
            return 1;
        }
        if (i > value.LIZ && i <= value.LIZIZ) {
            return 2;
        }
        return 3;
    }
}
