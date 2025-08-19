package X;

import android.content.Context;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20557615Pn {
    public static void LIZ(StatTagItem item, int i, Context context, boolean z, String tagType, String skuName, Map logMap) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(skuName, "skuName");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        int i2 = i + 1;
        C15UM.LIZ.getClass();
        C15UM.LJIJJ(item, context, i2, "comment_card", z, tagType, skuName, logMap);
        if (item.isStat()) {
            C15UM.LJ("click_comment_tab", item.getTagName(), Long.valueOf(item.getCount()), Integer.valueOf(i2), context, logMap);
        }
        if (!C20561115Qw.LIZ("comment_keyword_tab_click")) {
            C15UM.LJIJI(context, "comment_keyword_tab_click", logMap);
        }
    }
}
