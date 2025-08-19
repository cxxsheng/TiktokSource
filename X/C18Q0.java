package X;

import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XUploadImageMethodParamModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Q0, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18Q0 {
    @JvmStatic
    public static XUploadImageMethodParamModel LIZ(XReadableMap source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String strOptString = XCollectionsKt.optString(source, "url", "");
        if (strOptString.length() == 0) {
            return null;
        }
        String strOptString2 = XCollectionsKt.optString(source, "filePath", "");
        if (strOptString2.length() == 0) {
            return null;
        }
        XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(source, "params", null);
        XReadableMap xReadableMapOptMap2 = XCollectionsKt.optMap(source, "header", null);
        XUploadImageMethodParamModel xUploadImageMethodParamModel = new XUploadImageMethodParamModel(strOptString, strOptString2);
        if (xReadableMapOptMap != null) {
            xUploadImageMethodParamModel.setParams(xReadableMapOptMap);
        }
        if (xReadableMapOptMap2 != null) {
            xUploadImageMethodParamModel.setHeader(xReadableMapOptMap2);
        }
        return xUploadImageMethodParamModel;
    }
}
