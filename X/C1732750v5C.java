package X;

import android.content.Context;
import android.os.Message;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.model.BlockResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v5C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732750v5C extends C0MRP implements WeakHandler.IHandler {
    public WeakHandler f;

    public static void LIZIZ(Object obj) {
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (obj instanceof ApiServerException) {
            UIUtils.displayToast(contextLIZJ, ((ApiServerException) obj).getErrorMsg());
            return;
        }
        if (obj instanceof Exception) {
            UIUtils.displayToast(contextLIZJ, R.string.__res_0x7f113eeb);
            return;
        }
        if (!(obj instanceof BlockResponse)) {
            return;
        }
        BlockResponse blockResponse = (BlockResponse) obj;
        if (blockResponse.getBlockStaus() == 1) {
            UIUtils.displayToast(contextLIZJ, R.string.__res_0x7f113bc6);
        } else {
            if (blockResponse.getBlockStaus() != 0) {
                return;
            }
            UIUtils.displayToast(contextLIZJ, R.string.__res_0x7f114c57);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        boolean z;
        if (message != null && message.what == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Object obj = message.obj;
            Intrinsics.checkNotNullExpressionValue(obj, "obj");
            LIZIZ(obj);
        } else {
            if (message == null || message.what != 0) {
                return;
            }
            Object obj2 = message.obj;
            Intrinsics.checkNotNullExpressionValue(obj2, "obj");
            LIZIZ(obj2);
        }
    }

    @Override // X.C0MRP
    public final void LIZ(View widget, SystemContent.Key key) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.f == null) {
            WeakHandler weakHandler = new WeakHandler(C558860LpB.LIZ(), this);
            QmiHandler.setName2(weakHandler, "BlockClickSpan_obtainHandler_mHandler");
            this.f = weakHandler;
        }
        int action = key.getAction();
        if (action != 1) {
            if (action == 2) {
                CommonNetApiUtil.LIZ(this.f, this.a, this.b, 0, 0);
                return;
            }
            return;
        }
        CommonNetApiUtil.LIZ(this.f, this.a, this.b, 1, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1732750v5C(int i, String uid, String secUid) {
        super(i, uid, secUid);
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (this.f == null) {
            WeakHandler weakHandler = new WeakHandler(C558860LpB.LIZ(), this);
            QmiHandler.setName2(weakHandler, "BlockClickSpan_obtainHandler_mHandler");
            this.f = weakHandler;
        }
    }
}
