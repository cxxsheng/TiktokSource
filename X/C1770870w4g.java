package X;

import com.bytedance.alligator.tools.now.camera.utils.CameraPictureQualityParameters;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.closefriends.api.model.FakeDualCameraConfigKt;
import com.ss.android.ugc.aweme.closefriends.api.model.SizeParams;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770870w4g {
    public static final Keva LIZ;
    public static NowCameraRatio LIZIZ;

    static {
        Keva repo = Keva.getRepo("now_camera_keva_repo");
        LIZ = repo;
        LIZIZ = NowCameraRatio.Companion.of(repo.getInt("now_camera_last_ratio", NowCameraRatio.One2One.getCode()));
    }

    public static C1769790w2w LIZ(NowCameraRatio nowCameraRatio) {
        CameraPictureQualityParameters cameraPictureQualityParameters = CameraPictureQualityParameters.LIZ;
        Intrinsics.checkNotNullParameter(nowCameraRatio, "nowCameraRatio");
        Intrinsics.checkNotNullParameter(cameraPictureQualityParameters, "cameraPictureQualityParameters");
        int i = C1770110w3S.LIZ[nowCameraRatio.ordinal()];
        if (i != 1) {
            if (i == 2) {
                SizeParams sizeParamsLIZIZ = CameraPictureQualityParameters.LIZ().LIZIZ();
                if (sizeParamsLIZIZ == null) {
                    sizeParamsLIZIZ = FakeDualCameraConfigKt.LIZ();
                }
                int width = sizeParamsLIZIZ.getWidth();
                SizeParams sizeParamsLIZIZ2 = CameraPictureQualityParameters.LIZ().LIZIZ();
                if (sizeParamsLIZIZ2 == null) {
                    sizeParamsLIZIZ2 = FakeDualCameraConfigKt.LIZ();
                }
                return new C1769790w2w(new C1769690w2m(width, sizeParamsLIZIZ2.getWidth(), CameraPictureQualityParameters.LIZ().LIZ(), (int) (CameraPictureQualityParameters.LIZ().LIZ() * 1.0f)));
            }
            throw new NoWhenBranchMatchedException();
        }
        SizeParams sizeParamsLIZIZ3 = CameraPictureQualityParameters.LIZ().LIZIZ();
        if (sizeParamsLIZIZ3 == null) {
            sizeParamsLIZIZ3 = FakeDualCameraConfigKt.LIZ();
        }
        int width2 = sizeParamsLIZIZ3.getWidth();
        SizeParams sizeParamsLIZIZ4 = CameraPictureQualityParameters.LIZ().LIZIZ();
        if (sizeParamsLIZIZ4 == null) {
            sizeParamsLIZIZ4 = FakeDualCameraConfigKt.LIZ();
        }
        return new C1769790w2w(new C1769690w2m(width2, sizeParamsLIZIZ4.getHeight(), CameraPictureQualityParameters.LIZ().LIZ(), (int) (CameraPictureQualityParameters.LIZ().LIZ() * 1.3333334f)));
    }
}
