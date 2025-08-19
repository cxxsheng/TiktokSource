package X;

import com.bytedance.android.shopping.store.tabkit.ssr.SSRModel;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Nf6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603570Nf6 {
    public static final boolean LIZIZ(SSRModel sSRModel) {
        Intrinsics.checkNotNullParameter(sSRModel, "<this>");
        if (sSRModel.getErrorCode() != null) {
            return true;
        }
        String errorMsg = sSRModel.getErrorMsg();
        if (errorMsg != null && !StringsKt__StringsKt.isBlank(errorMsg)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(SSRModel sSRModel, boolean z) {
        String hydrateUrl;
        String hydrateHash;
        Intrinsics.checkNotNullParameter(sSRModel, "<this>");
        String hydrateData = sSRModel.getHydrateData();
        if (hydrateData == null || StringsKt__StringsKt.isBlank(hydrateData) || (hydrateUrl = sSRModel.getHydrateUrl()) == null || StringsKt__StringsKt.isBlank(hydrateUrl) || (hydrateHash = sSRModel.getHydrateHash()) == null || StringsKt__StringsKt.isBlank(hydrateHash)) {
            return false;
        }
        if (!z && sSRModel.getHydrateBytes() == null) {
            return false;
        }
        return true;
    }

    public static final Map LIZ(int i, Integer num, String str) {
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ssr_downgrade", ProfileManager.VERSION);
        linkedHashMap.put("ssr_error_code", String.valueOf(i));
        if (str == null) {
            str = "unknown error";
        }
        linkedHashMap.put("ssr_error_message", str);
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("ssr_sub_error_code", string);
        return linkedHashMap;
    }
}
