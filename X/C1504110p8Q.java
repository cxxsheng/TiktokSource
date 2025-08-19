package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0p8Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1504110p8Q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str) {
        if (context != null && str != null && !StringsKt__StringsKt.isBlank(str)) {
            C166M c166mLJFF = HostServiceUtilsKt.LJJJJI().LJFF(context, "//webview");
            c166mLJFF.LJFF("url", str);
            Bundle bundle = new Bundle();
            bundle.putBoolean("use_webview_title", true);
            c166mLJFF.LIZLLL(bundle);
            c166mLJFF.LIZ();
        }
    }
}
