package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0RBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696010RBs {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(IMediaController mediaController, Effect effect, int i, int i2) {
        String strOptString;
        List listEmptyList;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(mediaController, "mediaController");
        if (effect == null) {
            return true;
        }
        String sdkExtra = effect.getSdkExtra();
        String str = "";
        if (sdkExtra == null) {
            strOptString = "";
        } else {
            try {
                strOptString = new JSONObject(sdkExtra).optString("multi_view", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.eff28", "gsupsdex", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (StringsKt__StringsJVMKt.equals(strOptString, "enable", true)) {
            return true;
        }
        if (StringsKt__StringsJVMKt.equals(strOptString, "disable", true)) {
            if (i == 0 && i2 == 0) {
                return true;
            }
            return false;
        }
        List<String> types = effect.getTypes();
        if (types != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(types, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
            str = strJoinToString$default;
        }
        String strLIZLLL = mediaController.LIZLLL(str);
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            listEmptyList = StringsKt__StringsKt.split$default((CharSequence) strLIZLLL, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            if (i == 0 && i2 == 0) {
                return true;
            }
            return false;
        }
        StringBuilder sb = new StringBuilder();
        if (i == 0) {
            sb.append("V");
        } else {
            sb.append("H");
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    sb.append("16_9");
                }
            } else {
                sb.append("1_1");
            }
        } else {
            sb.append("9_16");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return listEmptyList.contains(string);
    }
}
