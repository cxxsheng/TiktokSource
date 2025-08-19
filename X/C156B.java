package X;

import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.156B, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C156B implements WeakHandler.IHandler {
    public final HashMap<Integer, C156D> a;

    public C156B() {
        QmiHandler.setName2(new WeakHandler(this), "NoticeDataFetchHelper_<init>_mHandler");
        this.a = new HashMap<>();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C156D c156d;
        Object obj = message.obj;
        int i = message.what;
        if (obj instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) obj;
            if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                C1745020vOz.LIZJ(C1740710vI2.LIZJ(), apiServerException.getErrorMsg(), 12);
            }
            C156D c156d2 = this.a.get(Integer.valueOf(i));
            if (c156d2 != null) {
                c156d2.LIZ();
                return;
            }
            return;
        }
        if (obj instanceof Exception) {
            C1745020vOz.LIZJ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f11622c), 12);
            C156D c156d3 = this.a.get(Integer.valueOf(i));
            if (c156d3 != null) {
                c156d3.LIZ();
                return;
            }
            return;
        }
        if ((obj instanceof NoticeResponse) && (c156d = this.a.get(Integer.valueOf(i))) != null) {
            List<BaseNotice> items = ((NoticeResponse) obj).getItems();
            if (items != null && !items.isEmpty()) {
                items.get(0);
                c156d.LIZ();
                return;
            } else {
                c156d.LIZ();
                return;
            }
        }
        if ((9984 == i || 9985 == i) && (obj instanceof BaseResponse)) {
        }
    }
}
