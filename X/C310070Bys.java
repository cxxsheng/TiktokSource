package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.enlarge.dialog.MultiLinkEnlargeOperateDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310070Bys {
    public static MultiLinkEnlargeOperateDialog LIZ(long j, Context context, String targetUserId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        MultiLinkEnlargeOperateDialog multiLinkEnlargeOperateDialog = new MultiLinkEnlargeOperateDialog(context);
        multiLinkEnlargeOperateDialog.currRoomId = j;
        multiLinkEnlargeOperateDialog.targetUserId = targetUserId;
        return multiLinkEnlargeOperateDialog;
    }
}
