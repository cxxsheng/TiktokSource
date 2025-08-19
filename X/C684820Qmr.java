package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerCommerceBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684820Qmr {
    public static final boolean LIZ(FaceStickerBean faceStickerBean) {
        FaceStickerCommerceBean faceStickerCommerceBean;
        String strLIZ;
        Intrinsics.checkNotNullParameter(faceStickerBean, "<this>");
        if (!faceStickerBean.isBusi() || faceStickerBean.getFaceStickerCommerceBean() == null || (faceStickerCommerceBean = faceStickerBean.getFaceStickerCommerceBean()) == null || faceStickerCommerceBean.LIZJ() != 1) {
            return false;
        }
        FaceStickerCommerceBean faceStickerCommerceBean2 = faceStickerBean.getFaceStickerCommerceBean();
        if (faceStickerCommerceBean2 != null) {
            strLIZ = faceStickerCommerceBean2.LIZ();
        } else {
            strLIZ = null;
        }
        if (TextUtils.isEmpty(strLIZ)) {
            return false;
        }
        return true;
    }
}
