package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T58, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T58 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (shortVideoContext instanceof CreationData) {
            int i = C0T7M.LIZ[CreationReviewerExtKt.LJJIJL((CreationData) shortVideoContext).ordinal()];
            if (i == 1) {
                return false;
            }
            if (i != 2) {
                if (i == 3) {
                    XiguaVideoSyncHelper.LIZ.getClass();
                    return XiguaVideoSyncHelper.LJIILIIL(shortVideoContext);
                }
                throw new NoWhenBranchMatchedException();
            }
            XiguaVideoSyncHelper.LIZ.getClass();
            return XiguaVideoSyncHelper.LJIIL(shortVideoContext);
        }
        if (!(shortVideoContext instanceof VideoPublishEditModel)) {
            return false;
        }
        if (((VideoPublishEditModel) shortVideoContext).isImageEditMode()) {
            XiguaVideoSyncHelper.LIZ.getClass();
            return XiguaVideoSyncHelper.LJIIL(shortVideoContext);
        }
        XiguaVideoSyncHelper.LIZ.getClass();
        return XiguaVideoSyncHelper.LJIILIIL(shortVideoContext);
    }
}
