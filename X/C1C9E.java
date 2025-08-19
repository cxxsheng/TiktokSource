package X;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C9E, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C9E {
    public static String LIZ(String str) throws NoSuchAlgorithmException {
        BdpUserInfo userInfo = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(str);
        if (!TextUtils.isEmpty(userInfo.secUID)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(userInfo.secUID);
            sb.append("_collection");
            return StringBuilderCache.release(sb);
        }
        if (!TextUtils.isEmpty(userInfo.userId)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(userInfo.userId);
            sb2.append("_collection");
            String strMd5Hex = CharacterUtils.md5Hex(StringBuilderCache.release(sb2));
            Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
            return strMd5Hex;
        }
        return "collection";
    }
}
