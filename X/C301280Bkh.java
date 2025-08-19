package X;

import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.facebook.common.util.UriUtil;

/* renamed from: X.0Bkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301280Bkh {
    public static final void LIZ(ECDraweeView eCDraweeView, String str, Integer num) {
        if (str != null) {
            ECFrescoHelper.bindImage(eCDraweeView, str);
        } else {
            if (num == null) {
                return;
            }
            ECFrescoHelper.bindImage(eCDraweeView, UriUtil.getUriForResourceId(num.intValue()).toString());
        }
    }
}
