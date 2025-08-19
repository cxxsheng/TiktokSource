package X;

import com.ss.android.ugc.asve.constant.AS_CAMERA_LENS_FACING;
import com.ss.android.ugc.asve.constant.AS_CAMERA_OPTION_FLAG;
import com.ss.android.ugc.asve.context.IASCameraContext;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VESize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rf0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C705430Rf0 implements IASCameraContext {
    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public int[] LIZJ() {
        return new int[0];
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public boolean LIZLLL() {
        return false;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public VEDisplaySettings LJ() {
        return null;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public int LJFF() {
        return 0;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public boolean LJI() {
        return false;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public int LJII() {
        return 10;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public final Boolean LJIIIIZZ() {
        return null;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public final int[] LJIIIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public Boolean LJIIJ() {
        return null;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public Boolean LJIIL() {
        return null;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public final boolean LJIILIIL() {
        return false;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public Boolean LJIILJJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public Boolean LJIILLIIL() {
        return null;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public int[] getCameraRenderSize() {
        return new int[0];
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public final boolean getDontUseVendorCameraType() {
        return false;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public final VECameraSettings.CAMERA_MODE_TYPE getCameraModeType() {
        return VECameraSettings.CAMERA_MODE_TYPE.VIDEO_MODE;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public AS_CAMERA_LENS_FACING getDefaultCameraFacing() {
        return AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_FRONT;
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public byte LIZIZ() {
        return AS_CAMERA_OPTION_FLAG.AS_OPTION_FLAG_PICTURE_SIZE.getOption();
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public final VECameraSettings.PREVIEW_SIZE_STRATEGY LJIIJJI() {
        return IASCameraContext.DefaultImpls.getPreviewSizeStrategy(this);
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public final int[] LJIIZILJ() {
        return IASCameraContext.DefaultImpls.getTranslate(this);
    }

    @Override // com.ss.android.ugc.asve.context.IASCameraContext
    public final VEDisplaySettings LJIILL(VESize renderSize) {
        Intrinsics.checkNotNullParameter(renderSize, "renderSize");
        return null;
    }
}
