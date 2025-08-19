package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0L, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C0L {
    @JvmStatic
    public static void LIZ(TalkRoomOperate operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
            ToastUtil.centerToast(R.string.__res_0x7f118dff);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f1199f6);
        }
        C0CB7.LJLLLL(operation);
    }
}
