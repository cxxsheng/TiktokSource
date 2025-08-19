package X;

import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0TMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749730TMi {
    @JvmStatic
    public static final Workspace LIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.isFastImport()) {
            return C1FEZ.LIZIZ(null, null, model.getMusicPath(), model.reverseVideoPath());
        }
        String shootWay = model.getEditReportModel().getShootWay();
        if (shootWay != null && StringsKt__StringsJVMKt.startsWith$default(shootWay, "miracle_game", false, 2, null)) {
            return C1FEZ.LIZIZ(null, null, model.getMusicPath(), model.reverseVideoPath());
        }
        if (model.isStaticImageVideo()) {
            return C1FEZ.LIZIZ(null, model.getContactAudioPathAsKey(), model.getMusicPath(), model.reverseVideoPath());
        }
        String svSelectedTemplate = model.getSmartVideoModel().getSvSelectedTemplate();
        if (svSelectedTemplate != null && svSelectedTemplate.length() != 0) {
            return C1FEZ.LIZIZ(null, null, model.getMusicPath(), model.reverseVideoPath());
        }
        return C1FEZ.LIZIZ(model.getContactVideoPathAsKey(), model.getContactAudioPathAsKey(), model.getMusicPath(), model.reverseVideoPath());
    }
}
