package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S2J, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S2J {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(VideoPublishEditModel model) {
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        int videoEditorType = model.getVideoEditorType();
        boolean z2 = false;
        if (!model.isDuetUploadVideo() && !model.isDuetUploadPicture()) {
            z = false;
        } else {
            z = true;
        }
        if (videoEditorType == 13 || z || model.getAdvanceEditorModel().isAdvancedEditDraft()) {
            z2 = true;
        }
        C0SR4 c0sr4 = C0SR4.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLE EditPageNLECheck -> enableNLE: ");
        sb.append(z2);
        C1G59.LIZJ(c0sr4, StringBuilderCache.release(sb));
        return z2;
    }
}
