package X;

import com.bytedance.android.shopping.abtest.SettingKeys;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentHeaderUiVersion;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15SM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SM {
    public static C20566015St LIZ(boolean z, int i, String str, C15SI c15si, CommentHeaderUiVersion uiVersion) {
        List<CommentNodeVO> list;
        Intrinsics.checkNotNullParameter(uiVersion, "uiVersion");
        if (!z) {
            if (str == null || !AnchorV3ParamKt.isNotNullOrEmpty(str)) {
                return null;
            }
            if (i == 3) {
                return new C20566015St(str, 5, 11, 22, null, null, 80);
            }
            return new C20566015St(str, 0, 0, 0, SettingKeys.getEC_COMMERCE_COMMENT_QUALITY_ICON_URL(), null, 92);
        }
        if (i == 1) {
            return new C20566015St(null, 1, 11, 17, null, null, 113);
        }
        if (c15si != null && (list = c15si.LIZ) != null && (!list.isEmpty())) {
            return new C20566015St(null, 3, 3, 9, null, uiVersion, 49);
        }
        return new C20566015St(null, 2, 11, 17, null, uiVersion, 49);
    }
}
