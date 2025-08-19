package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.activation.utils.PopupType;

/* renamed from: X.150H, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C150H {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str, PopupType popupType) {
        String strRelease;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (popupType == PopupType.ACTIVATION) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_shown_activation_popup");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("_shown_award_popup");
            strRelease = StringBuilderCache.release(sb2);
        }
        return SharePrefHelper.getInstance("popup_shown_state_sp").getPref(strRelease, Boolean.FALSE);
    }

    public static void LIZIZ(String str, PopupType popupType) {
        String strRelease;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (popupType == PopupType.ACTIVATION) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_shown_activation_popup");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("_shown_award_popup");
            strRelease = StringBuilderCache.release(sb2);
        }
        SharePrefHelper.getInstance("popup_shown_state_sp").setPref(strRelease, true);
    }
}
