package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.MediaPickType;
import com.ss.android.ugc.aweme.music.new_model.From;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LLz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545800LLz {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Context context) {
        if (context == null) {
            return false;
        }
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            if (ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_AUDIO") != 0) {
                return false;
            }
        } else if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            if (ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_AUDIO") != 0) {
                return false;
            }
        } else if (PermissionUtils.LIZ(context) != 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Context context) {
        if (context == null) {
            return false;
        }
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            if (ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VIDEO") != 0 && ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                return false;
            }
        } else if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            if (ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VIDEO") != 0) {
                return false;
            }
        } else if (PermissionUtils.LIZ(context) != 0) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Activity activity, TimonMediaCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity != null) {
            TimonMedia.withReadPermission(activity, new TimonMedia.ExtraInfo("bpea-permission_tools_choose_music_storage", true, false, null, false), MediaPickType.TYPE_AUDIO, (TimonMediaCallback<Unit>) callback, AFLambdaS309S0000000_12.get$arr$(80));
        }
    }

    public static void LJ(Activity activity, C19862712go callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        TimonMedia.withReadPermission(activity, new TimonMedia.ExtraInfo("bpea-permission_tools_choose_music_storage", true, false, null, false), MediaPickType.TYPE_VIDEO, callback, AFLambdaS309S0000000_12.get$arr$(81));
    }

    public static String LIZ(String str, From from) {
        String lowerCase;
        String str2;
        int i;
        boolean z;
        int length;
        char cCharAt;
        int iLastIndexOf$default;
        Intrinsics.checkNotNullParameter(from, "from");
        if (str != null && (length = str.length()) != 0 && (cCharAt = str.charAt(length - 1)) != '/' && cCharAt != '\\' && cCharAt != '.' && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null)) > Math.max(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null), StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '\\', 0, false, 6, (Object) null))) {
            String strSubstring = str.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            lowerCase = strSubstring.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = "";
        }
        int length2 = lowerCase.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length2) {
            if (!z2) {
                i = i2;
            } else {
                i = length2;
            }
            if (Intrinsics.compare((int) lowerCase.charAt(i), 32) <= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z2) {
                if (!z) {
                    z2 = true;
                } else {
                    i2++;
                }
            } else {
                if (!z) {
                    break;
                }
                length2--;
            }
        }
        String string = lowerCase.subSequence(i2, length2 + 1).toString();
        if (TextUtils.isEmpty(string)) {
            string = "mp3";
        }
        if (from == From.EXTRACT) {
            str2 = "extract";
        } else {
            str2 = "scan";
        }
        String strC = O.C("A-", str2, Constants.ACCEPT_TIME_SEPARATOR_SERVER, Long.valueOf(System.currentTimeMillis() / 1000), ".", string);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }
}
