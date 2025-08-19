package X;

import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.resources.ResourceH265Model;
import com.bytedance.android.live.core.resources.ResourceH265SuperModel;

/* renamed from: X.17t3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21212617t3 {
    public static final int LIZ(IAssetsModel iAssetsModel, String str) {
        String md5;
        if (iAssetsModel != null && str != null && str.length() != 0) {
            if (str.equals(iAssetsModel.getMD5())) {
                return 0;
            }
            ResourceH265Model h265ResourceModel = iAssetsModel.getH265ResourceModel();
            String md52 = null;
            if (h265ResourceModel != null) {
                md5 = h265ResourceModel.getMd5();
            } else {
                md5 = null;
            }
            if (str.equals(md5)) {
                return 1;
            }
            ResourceH265SuperModel h265SuperResourceModel = iAssetsModel.getH265SuperResourceModel();
            if (h265SuperResourceModel != null) {
                md52 = h265SuperResourceModel.getMd5();
            }
            if (str.equals(md52)) {
                return 2;
            }
            return -1;
        }
        return -1;
    }
}
