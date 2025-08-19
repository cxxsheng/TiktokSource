package X;

import Y.ACallableS113S0200000_18;
import Y.AContinuationS304S0200000_18;
import android.app.Application;
import bolts.Task;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0TTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C751610TTo extends C0TU4 {
    public final List<VideoImageExtractBean> LJFF;
    public final VideoPublishEditModel LJI;

    @Override // X.C0TU9
    public String LIZ() {
        return "extract_upload";
    }

    @Override // X.C0TU4
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return C751570TTk.LIZLLL(this.LJFF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel] */
    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        if (!C0TU4.LIZJ()) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = this.LJI.extractFramesModel;
        objectRef.element = r0;
        if (r0 == 0) {
            ?? extractFramesModel = new ExtractFramesModel("extract_upload");
            objectRef.element = extractFramesModel;
            String str = this.LIZIZ.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "getCurrentDir(...)");
            extractFramesModel.setExtractFramesDir(str);
            this.LJI.extractFramesModel = (ExtractFramesModel) objectRef.element;
        }
        Task.callInBackground(new ACallableS113S0200000_18(objectRef, this, 9)).continueWith(new AContinuationS304S0200000_18(listener, this, 8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C751610TTo(Application application, List<VideoImageExtractBean> list, VideoPublishEditModel videoPublishEditModel) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        this.LJFF = list;
        this.LJI = videoPublishEditModel;
    }
}
