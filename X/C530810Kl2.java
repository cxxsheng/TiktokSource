package X;

import android.net.Uri;
import bytedance.util.BdFileUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0Kl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530810Kl2 {
    public static final long LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long length = 0;
        if (z) {
            return 0L;
        }
        File fileLIZJ = FileHelper.LIZJ(str, true);
        if (fileLIZJ.isFile() && fileLIZJ.exists()) {
            length = fileLIZJ.length();
        }
        return length / 1024;
    }

    public static final String LIZIZ(String imgUri) {
        boolean z;
        Intrinsics.checkNotNullParameter(imgUri, "imgUri");
        if (imgUri.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(imgUri, MiPushMessage.KEY_CONTENT, false, 2, null) && (imgUri = BdFileUtils.convertUriToPath(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(imgUri))) == null) {
            return "";
        }
        return imgUri;
    }

    public static final String LIZJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String strSubstring = "";
        if (z) {
            return "";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, MiPushMessage.KEY_CONTENT, false, 2, null) && (str = BdFileUtils.convertUriToPath(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str))) == null) {
            str = "";
        }
        if (str.length() == 0) {
            return "";
        }
        String string = StringsKt___StringsKt.reversed((CharSequence) str).toString();
        int length = string.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (string.charAt(i) == '.') {
                if (i >= 0 && i < string.length()) {
                    strSubstring = string.substring(0, i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
            } else {
                i++;
            }
        }
        return StringsKt___StringsKt.reversed((CharSequence) strSubstring).toString();
    }
}
