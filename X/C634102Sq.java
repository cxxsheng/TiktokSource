package X;

import O.O;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@ABKey("create_share_daily_new_style_effect_id")
/* renamed from: X.02Sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C634102Sq {
    @JvmStatic
    public static final String LIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "create_share_daily_new_style_effect_id", 31744, "1560560");
        if (Intrinsics.areEqual(C189300hM.LIZ(), "")) {
            ToolsLogUtil.d(C1776250wDM.LIZIZ, O.C("shareDailyNewStyleLog use online id ", stringValue));
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        }
        Intrinsics.checkNotNull(stringValue);
        StringsKt__StringNumberConversionsKt.toIntOrNull(stringValue);
        ToolsLogUtil.d(C1776250wDM.LIZIZ, O.C("shareDailyNewStyleLog not online, use id ", stringValue, " debugOrLocalTest=false"));
        Intrinsics.checkNotNull(stringValue);
        return stringValue;
    }
}
