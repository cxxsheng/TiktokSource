package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.chsi_auth.ChsiAuthCenterDialogFragment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05dL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1438405dL {
    public static ChsiAuthCenterDialogFragment LIZ(Boolean bool, String title, String content, String str, String str2, String positiveText, String str3) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Bundle bundle = new Bundle();
        bundle.putString("main_title", title);
        bundle.putString(MiPushMessage.KEY_CONTENT, content);
        bundle.putString("content_link_text", str);
        bundle.putString("content_link", str2);
        bundle.putString("positive_text", positiveText);
        bundle.putString("negative_text", str3);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        bundle.putBoolean("count_down", zBooleanValue);
        ChsiAuthCenterDialogFragment chsiAuthCenterDialogFragment = new ChsiAuthCenterDialogFragment();
        chsiAuthCenterDialogFragment.setArguments(bundle);
        return chsiAuthCenterDialogFragment;
    }
}
