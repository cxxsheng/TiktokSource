package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* renamed from: X.0eIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087400eIJ {
    public static final String LIZ(SharePackage sharePackage) {
        Bundle extras;
        String string;
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        if (TextUtils.equals(str, "chat")) {
            return "chat_video";
        }
        return str;
    }
}
