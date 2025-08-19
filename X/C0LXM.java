package X;

import com.ss.android.ugc.aweme.qrcode.data.GetQRStyleListResponse;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXM {
    public final List<QRStyleItemBean> LIZ;
    public final GetQRStyleListResponse LIZIZ;

    public final QRStyleModel LIZ() {
        Object next;
        Iterator<T> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!((QRStyleItemBean) next).isCreateCell()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        QRStyleItemBean qRStyleItemBean = (QRStyleItemBean) next;
        if (qRStyleItemBean == null) {
            return null;
        }
        return qRStyleItemBean.getStyleModel();
    }

    public C0LXM(List<QRStyleItemBean> styleItems, GetQRStyleListResponse apiResp) {
        Intrinsics.checkNotNullParameter(styleItems, "styleItems");
        Intrinsics.checkNotNullParameter(apiResp, "apiResp");
        this.LIZ = styleItems;
        this.LIZIZ = apiResp;
    }
}
