package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713360uZv {
    @JvmStatic
    public static void LIZJ(String panelType, String str, Long l, boolean z, SuggestMsg suggestMsg, Long l2) {
        String string;
        String str2;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("from_user_id", C0FQE.LIZ());
        pairArr[1] = TuplesKt.to("to_user_id", str);
        String string2 = null;
        if (l2 != null) {
            string = l2.toString();
        } else {
            string = null;
        }
        pairArr[2] = TuplesKt.to("content_id", string);
        pairArr[3] = TuplesKt.to("suggest_source", "smart_assistant");
        pairArr[4] = TuplesKt.to("suggest_type", suggestMsg.type);
        pairArr[5] = TuplesKt.to("panel_type", panelType);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[6] = TuplesKt.to("is_real_time", str2);
        if (l != null) {
            string2 = l.toString();
        }
        pairArr[7] = TuplesKt.to("conv_short_id", string2);
        C1866710yZG.LJFF("chat_smart_assistant_item_show", MapsKt__MapsKt.mapOf(pairArr));
    }

    @JvmStatic
    public static void LIZ(String panelType, String str, Long l, boolean z, SuggestMsg suggestMsg, Long l2, RecommendQuickReply recommendQuickReply) {
        String str2;
        String string;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        C1713370uZw.LIZ.getClass();
        Triple tripleLIZIZ = C1713370uZw.LIZIZ(suggestMsg, l2, recommendQuickReply);
        if (tripleLIZIZ == null) {
            return;
        }
        Object first = tripleLIZIZ.getFirst();
        Object second = tripleLIZIZ.getSecond();
        Object third = tripleLIZIZ.getThird();
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("from_user_id", C0FQE.LIZ());
        pairArr[1] = TuplesKt.to("to_user_id", str);
        pairArr[2] = TuplesKt.to("content_id", first);
        pairArr[3] = TuplesKt.to("suggest_source", second);
        pairArr[4] = TuplesKt.to("suggest_type", third);
        pairArr[5] = TuplesKt.to("panel_type", panelType);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[6] = TuplesKt.to("is_real_time", str2);
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        pairArr[7] = TuplesKt.to("conv_short_id", string);
        C1866710yZG.LJFF("chat_smart_assistant_item_click", MapsKt__MapsKt.mapOf(pairArr));
    }
}
