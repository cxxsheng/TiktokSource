package X;

import com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706840RhH {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (CreationReviewerExtKt.LLZLLIL(creationData) && CreationReviewerExtKt.LLZZLLIL(creationData)) {
            EditReportModel editReportModel = creationData.getEditReportModel();
            Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
            if (!Intrinsics.areEqual(editReportModel.getEnterFrom(), "album_page") && creationData.getShootModel().getRatio() != Ratio.RATIO_3_TO_4 && !Intrinsics.areEqual(creationData.getEditorData().getEnterFrom(), "native_text")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(InterfaceC704170Rcy interfaceC704170Rcy, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (interfaceC704170Rcy == null || !interfaceC704170Rcy.aZ0() || !LIZIZ(creationData)) {
            return false;
        }
        return true;
    }
}
