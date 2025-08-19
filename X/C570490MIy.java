package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570490MIy {
    public static final boolean LIZ(Message message) {
        String poiType;
        String price;
        String price2;
        Intrinsics.checkNotNullParameter(message, "<this>");
        SharePoiContent sharePoiContent = (SharePoiContent) CommonExtKt.LJJJZ(message, SharePoiContent.class, false);
        String location = null;
        if (sharePoiContent != null) {
            poiType = sharePoiContent.getPoiType();
        } else {
            poiType = null;
        }
        if (!TextUtils.isEmpty(poiType)) {
            return false;
        }
        if (sharePoiContent != null) {
            price = sharePoiContent.getPrice();
        } else {
            price = null;
        }
        if (!TextUtils.isEmpty(price)) {
            if (sharePoiContent != null) {
                price2 = sharePoiContent.getPrice();
            } else {
                price2 = null;
            }
            if (!Intrinsics.areEqual(price2, "0")) {
                return false;
            }
        }
        if (sharePoiContent != null) {
            location = sharePoiContent.getLocation();
        }
        if (!TextUtils.isEmpty(location)) {
            return false;
        }
        return true;
    }
}
