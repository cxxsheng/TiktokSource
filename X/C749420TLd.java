package X;

import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749420TLd {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(PublishModel publishModel) {
        UploadSaveModel saveModel;
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        if (C746640TAl.LIZ() || (saveModel = publishModel.getSaveModel()) == null) {
            return false;
        }
        return C749430TLe.LIZ(saveModel);
    }

    public static boolean LIZJ(PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        if (C746640TAl.LIZ()) {
            return true;
        }
        UploadSaveModel saveModel = publishModel.getSaveModel();
        if (saveModel == null) {
            return false;
        }
        if ((saveModel.isSaveLocal() || saveModel.getSaveToAlbum()) && !saveModel.isWaterMark()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.vesdk.VEWatermarkParam LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r14, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r15, X.C749440TLf r16) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C749420TLd.LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, X.0TLf):com.ss.android.vesdk.VEWatermarkParam");
    }
}
