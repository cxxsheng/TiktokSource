package X;

import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import com.ss.ugc.aweme.commerce.Anchor;
import java.util.LinkedHashMap;

/* renamed from: X.0l2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346900l2r {
    public static final Anchor LIZ(TaskAnchorInfo taskAnchorInfo) {
        if (taskAnchorInfo == null) {
            return null;
        }
        Anchor anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
        anchor.setSource(5);
        anchor.setType(taskAnchorInfo.type);
        anchor.setTitle(taskAnchorInfo.title);
        anchor.setId(taskAnchorInfo.id);
        anchor.setOpenUrl(taskAnchorInfo.openUrl);
        anchor.setContent(taskAnchorInfo.content);
        anchor.setMpUrl(taskAnchorInfo.mpUrl);
        anchor.setWebUrl(taskAnchorInfo.webUrl);
        anchor.setIcon(taskAnchorInfo.icon);
        anchor.setCanModifyAnchor(Boolean.valueOf(taskAnchorInfo.canModifyAnchor));
        return anchor;
    }
}
