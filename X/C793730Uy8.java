package X;

import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793730Uy8 {
    public static final Map<String, String> LIZ(SendCodeBySecUidOrTokenTransformer.Params params) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(params, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sec_user_id", params.d);
        String strEncryptWithXor = StringUtils.encryptWithXor(String.valueOf(params.c));
        Intrinsics.checkNotNullExpressionValue(strEncryptWithXor, "encryptWithXor(...)");
        linkedHashMap.put("type", strEncryptWithXor);
        String str = params.e;
        if (str != null) {
            linkedHashMap.put("share_login_token", str);
        }
        String str2 = params.f;
        if (str2 != null) {
            linkedHashMap.put("client_package", str2);
        }
        String str3 = params.g;
        if (str3 != null) {
            linkedHashMap.put("client_signature", str3);
        }
        String str4 = params.h;
        if (str4 != null) {
            linkedHashMap.put("token_verifier", str4);
        }
        return linkedHashMap;
    }
}
