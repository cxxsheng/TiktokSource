package X;

import android.net.Uri;
import android.text.TextUtils;
import bytedance.io.BdFileSystem;
import com.bytedance.common.utility.io.FileUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580350Mik {
    public static boolean LIZ(BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(baseContent, "baseContent");
        String strLJLLLLLL = C1754270vdu.LIZIZ().LJLLLLLL(baseContent);
        if (!TextUtils.isEmpty(strLJLLLLLL)) {
            if (FileUtils.exists(strLJLLLLLL) || BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(strLJLLLLLL))) {
                return true;
            }
            return false;
        }
        return false;
    }
}
