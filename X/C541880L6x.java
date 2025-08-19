package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541880L6x {
    @JvmStatic
    public static boolean LIZ(Aweme aweme) {
        String id;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAnchorInfo() != null) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            Intrinsics.checkNotNull(anchorInfo);
            Integer type = anchorInfo.getType();
            if (type != null && type.intValue() == 1003) {
                AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                if (anchorInfo2 != null) {
                    id = anchorInfo2.getId();
                } else {
                    id = null;
                }
                if (!TextUtils.isEmpty(id) && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig().showMvThemeRecordMode()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
