package X;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ugc.asve.constant.AS_CAMERA_LENS_FACING;
import com.ss.android.ugc.asve.context.IASCameraContext;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.aweme.property.RecordOutputCategory;
import com.ss.android.ugc.aweme.property.RecordVideoSizeManager;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VECameraSettings;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705420Rez {
    public static final VECameraSettings LIZ(IASCameraContext iASCameraContext, Function1<? super VECameraSettings.Builder, Unit> function1) {
        VECameraSettings.CAMERA_FACING_ID camera_facing_id;
        VECameraSettings.CAMERA_OUTPUT_MODE camera_output_mode;
        Intrinsics.checkNotNullParameter(iASCameraContext, "<this>");
        VECameraSettings.Builder builder = new VECameraSettings.Builder();
        builder.setIsUseNewCameraTypeStrategy(true);
        builder.setDontUseVendorCameraType(iASCameraContext.getDontUseVendorCameraType());
        AS_CAMERA_LENS_FACING defaultCameraFacing = iASCameraContext.getDefaultCameraFacing();
        Intrinsics.checkNotNullParameter(defaultCameraFacing, "<this>");
        int i = C705460Rf3.LIZ[defaultCameraFacing.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_WIDE_ANGLE;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_FRONT;
            }
        } else {
            camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_BACK;
        }
        builder.setCameraFacing(camera_facing_id);
        builder.setOptionFlag(iASCameraContext.LIZIZ());
        if (iASCameraContext.LJI()) {
            camera_output_mode = VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE;
        } else {
            C704300RdB.LIZJ().getClass();
            int iIntValue = ((Number) RecordOutputCategory.LIZ.getValue()).intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        camera_output_mode = VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE;
                    } else {
                        camera_output_mode = VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE_FRAME;
                    }
                } else {
                    camera_output_mode = VECameraSettings.CAMERA_OUTPUT_MODE.FRAME;
                }
            } else {
                camera_output_mode = VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE;
            }
        }
        builder.setOutPutMode(camera_output_mode);
        builder.setRetryCnt(iASCameraContext.LJII());
        builder.setRetryStartPreviewCnt(iASCameraContext.LJFF());
        int[] iArrLIZJ = iASCameraContext.LIZJ();
        if (iArrLIZJ.length >= 2) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ResolutionUni step toCameraSettings setPreviewSize ");
            sb.append(iArrLIZJ[0]);
            sb.append(':');
            sb.append(iArrLIZJ[1]);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            builder.setPreviewSize(iArrLIZJ[0], iArrLIZJ[1]);
            C705720RfT.LIZIZ("preview_size", ArraysKt___ArraysKt.joinToString$default(iArrLIZJ, (CharSequence) "x", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        } else {
            C1766030vws c1766030vws = (C1766030vws) C704300RdB.LIZJ();
            c1766030vws.getClass();
            String str = RecordVideoSizeManager.LIZ;
            PreviewSize previewSizeLIZLLL = RecordVideoSizeManager.LIZLLL(c1766030vws.LIZ);
            if (previewSizeLIZLLL != null) {
                builder.setPreviewSize(previewSizeLIZLLL.getWidth(), previewSizeLIZLLL.getHeight());
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ResolutionUni step toCameraSettings setPreviewSize 2 ");
                sb2.append(previewSizeLIZLLL.getWidth());
                sb2.append(':');
                sb2.append(previewSizeLIZLLL.getHeight());
                interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(previewSizeLIZLLL.getWidth());
                sb3.append('x');
                sb3.append(previewSizeLIZLLL.getHeight());
                C705720RfT.LIZIZ("preview_size", StringBuilderCache.release(sb3));
            }
        }
        builder.setPreviewSizeStrategy(iASCameraContext.LJIIJJI());
        int[] iArrLJIIIZ = iASCameraContext.LJIIIZ();
        if (iArrLJIIIZ != null && iArrLJIIIZ.length >= 2) {
            builder.setFpsRange(iArrLJIIIZ);
        }
        Boolean boolLJIIIIZZ = iASCameraContext.LJIIIIZZ();
        if (boolLJIIIIZZ != null) {
            builder.setCameraAntiShake(boolLJIIIIZZ.booleanValue());
        }
        builder.setCameraModeType(iASCameraContext.getCameraModeType());
        Boolean boolLJIILJJIL = iASCameraContext.LJIILJJIL();
        if (boolLJIILJJIL != null) {
            builder.setEnableTakePicture4VideoMode(boolLJIILJJIL.booleanValue());
        }
        Boolean boolLJIIJ = iASCameraContext.LJIIJ();
        if (boolLJIIJ != null) {
            builder.setEnableCamera2Zsl(boolLJIIJ.booleanValue());
            Boolean boolLJIIL = iASCameraContext.LJIIL();
            if (boolLJIIL != null) {
                builder.setEnablePreviewMetadataCallback(boolLJIIL.booleanValue());
            }
        }
        Boolean boolLJIILLIIL = iASCameraContext.LJIILLIIL();
        if (boolLJIILLIIL != null) {
            builder.setEnableZslStrategy(boolLJIILLIIL.booleanValue());
        }
        builder.enableShutterSound(iASCameraContext.LJIILIIL());
        HashMap<TECameraSettings.TECameraPrivacyCertType, Cert> map = new HashMap<>();
        C696210RCm c696210RCm = C696210RCm.LIZ;
        builder.setCameraPrivacyCertMap(map);
        if (function1 != null) {
            function1.invoke(builder);
        }
        VECameraSettings vECameraSettingsBuild = builder.build();
        vECameraSettingsBuild.enableManualReleaseCaptureResult(iASCameraContext.LIZ());
        return vECameraSettingsBuild;
    }
}
