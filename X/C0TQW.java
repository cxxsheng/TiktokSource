package X;

import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.ugc.aweme.creative.ShareModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQW, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQW {
    public static ShareModel LIZ(ShareModel shareModel, AwemeDraft awemeDraft) {
        MainBusinessContext mainBusinessContext;
        ShareContext shareContext;
        String str;
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        String str2 = null;
        if (shareModel == null) {
            return null;
        }
        String strLJJLIIJ = awemeDraft.LJJLIIJ();
        if (strLJJLIIJ != null && strLJJLIIJ.length() != 0 && (mainBusinessContext = (MainBusinessContext) C2325508x8.LIZ(awemeDraft.LJJLIIJ(), MainBusinessContext.class)) != null && (shareContext = mainBusinessContext.getShareContext()) != null && shareContext.mClientKey != null) {
            ShareContext shareContext2 = mainBusinessContext.getShareContext();
            if (shareContext2 != null) {
                str = shareContext2.mClientKey;
            } else {
                str = null;
            }
            shareModel.setOpenPlatformKey(str);
            ShareContext shareContext3 = mainBusinessContext.getShareContext();
            if (shareContext3 != null) {
                str2 = shareContext3.mState;
            }
            shareModel.setOpenPlatformShareId(str2);
            shareModel.setOpenPlatformExtra(mainBusinessContext.getShareContext().mExtras);
            shareModel.setOpenPlatformContent(mainBusinessContext.getShareContext().mOpenPlatformContent);
        }
        return shareModel;
    }
}
