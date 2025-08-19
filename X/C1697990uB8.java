package X;

import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.ss.android.ugc.aweme.playlet.setting.PlayletProfileTabLargeFontExp;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0uB8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697990uB8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        String path = uri.getPath();
        if (!StringsKt__StringsJVMKt.equals("playlet", host, true) || (path != null && StringsKt__StringsJVMKt.startsWith(path, "/detail", true))) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(AppCompatTextView appCompatTextView, float f) {
        if (((Number) PlayletProfileTabLargeFontExp.LIZ.getValue()).intValue() == 1) {
            if (appCompatTextView != null) {
                appCompatTextView.setTextSize(2, f);
            }
        } else {
            if (appCompatTextView == null) {
                return;
            }
            ResUtil.INSTANCE.getClass();
            appCompatTextView.setTextSize(0, ResUtil.LIZ(f));
        }
    }
}
