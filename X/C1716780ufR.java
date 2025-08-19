package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge.UrgeLeaveContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716780ufR {
    @JvmStatic
    public static UrgeLeaveContent LIZ(String titleHint, String str, SearchableEditText editText, boolean z, String str2, List list) {
        String str3;
        Intrinsics.checkNotNullParameter(titleHint, "titleHint");
        Intrinsics.checkNotNullParameter(editText, "editText");
        UrgeLeaveContent urgeLeaveContent = new UrgeLeaveContent();
        urgeLeaveContent.setIndexText(titleHint);
        urgeLeaveContent.setText(String.valueOf(editText.getText()));
        urgeLeaveContent.setFromGroupOwner(z);
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        urgeLeaveContent.setUrgeCycleId(str3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the titleHint ");
        sb.append(titleHint);
        sb.append(" urgeId ");
        sb.append(str);
        sb.append(" content ");
        sb.append(urgeLeaveContent.getText());
        sb.append(' ');
        IMLog.i("UrgeLeaveContent", StringBuilderCache.release(sb));
        urgeLeaveContent.setRichTextInfos(C1717520ugd.LIZ(str2, list));
        return urgeLeaveContent;
    }
}
