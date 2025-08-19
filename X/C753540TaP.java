package X;

import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753540TaP {
    public final String LIZ;
    public volatile BDVideoUploader LIZIZ;
    public volatile C21448618q1 LIZJ;

    public C753540TaP(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = filePath;
    }

    public static final BDVideoInfo LIZIZ(InterfaceC753490TaK interfaceC753490TaK, int i) {
        long j;
        if (interfaceC753490TaK.LIZ() == -1) {
            j = -6666601;
        } else {
            j = i;
        }
        return new BDVideoInfo("", "", j, "", "", "", "");
    }

    public final void LIZ(IAVProcessService.ICommentCompileListener iCommentCompileListener, BDVideoInfo bDVideoInfo) {
        if (this.LIZIZ != null) {
            BDVideoUploader bDVideoUploader = this.LIZIZ;
            if (bDVideoUploader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                bDVideoUploader = null;
            }
            bDVideoUploader.close();
        }
        IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default(iCommentCompileListener, false, (int) bDVideoInfo.mErrorCode, "", null, 0, 0.0f, 56, null);
    }
}
