package X;

import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import com.ss.ugc.aweme.commerce.Anchor;
import java.util.LinkedHashMap;

/* renamed from: X.0l2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346890l2q {
    public static final Anchor LIZ(TaskAnchorInfo taskAnchorInfo) {
        if (taskAnchorInfo == null) {
            return null;
        }
        Anchor anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
        anchor.setSource(5);
        anchor.setType(taskAnchorInfo.getType());
        anchor.setTitle(taskAnchorInfo.getTitle());
        anchor.setId(taskAnchorInfo.getId());
        anchor.setOpenUrl(taskAnchorInfo.getOpenUrl());
        anchor.setContent(taskAnchorInfo.getContent());
        anchor.setMpUrl(taskAnchorInfo.getMpUrl());
        anchor.setWebUrl(taskAnchorInfo.getWebUrl());
        anchor.setIcon(taskAnchorInfo.getIcon());
        anchor.setFrom("inner_task_add");
        return anchor;
    }
}
