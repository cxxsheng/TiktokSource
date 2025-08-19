package X;

import com.ss.ugc.aweme.creative.UploadSaveModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749430TLe {
    public static final boolean LIZ(UploadSaveModel uploadSaveModel) {
        Intrinsics.checkNotNullParameter(uploadSaveModel, "<this>");
        if ((uploadSaveModel.isSaveLocal() || uploadSaveModel.getSaveToAlbum()) && uploadSaveModel.isWaterMark()) {
            return true;
        }
        return false;
    }
}
