package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427660Gj3 {
    public static final void LIZ(VideoPublishEditModel videoPublishEditModel, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (videoPublishEditModel != null && videoPublishEditModel.fromDraft() && interfaceC765020TsvLIZ != null) {
            interfaceC765020TsvLIZ.LJJJZ();
            DraftMobUtils.LJIIL(null, errorMsg);
        }
    }
}
