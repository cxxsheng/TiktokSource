package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ux5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727720ux5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1727840uxH error) {
        Integer numValueOf;
        String conversationId;
        String singleUid;
        Boolean boolValueOf;
        Integer numValueOf2;
        String enterFromForMob;
        String enterMethodForMob;
        String enterFromForEnterMob;
        EnterChatParamsV2.BusinessExtra businessExtra;
        EnterChatParamsV2.BusinessExtra businessExtra2;
        EnterChatParamsV2.BusinessExtra businessExtra3;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error:");
        sb.append(error.LJ);
        sb.append("\n enterParamsV2: ");
        sb.append(error.LJII);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        Pair[] pairArr = new Pair[10];
        EnterChatParamsV2 enterChatParamsV2 = error.LJII;
        EnterChatParamsV2.BusinessExtra businessExtra4 = null;
        if (enterChatParamsV2 != null) {
            numValueOf = Integer.valueOf(enterChatParamsV2.getType());
        } else {
            numValueOf = null;
        }
        pairArr[0] = TuplesKt.to("type", String.valueOf(numValueOf));
        EnterChatParamsV2 enterChatParamsV22 = error.LJII;
        if (enterChatParamsV22 != null) {
            conversationId = enterChatParamsV22.getConversationId();
        } else {
            conversationId = null;
        }
        pairArr[1] = TuplesKt.to("cid", String.valueOf(conversationId));
        EnterChatParamsV2 enterChatParamsV23 = error.LJII;
        if (enterChatParamsV23 != null) {
            singleUid = enterChatParamsV23.getSingleUid();
        } else {
            singleUid = null;
        }
        pairArr[2] = TuplesKt.to("uid", String.valueOf(singleUid));
        EnterChatParamsV2 enterChatParamsV24 = error.LJII;
        if (enterChatParamsV24 != null && (businessExtra3 = enterChatParamsV24.getBusinessExtra()) != null) {
            boolValueOf = Boolean.valueOf(businessExtra3.getNeedHalfScreen());
        } else {
            boolValueOf = null;
        }
        pairArr[3] = TuplesKt.to("need_float_mode", String.valueOf(boolValueOf));
        EnterChatParamsV2 enterChatParamsV25 = error.LJII;
        if (enterChatParamsV25 != null && (businessExtra2 = enterChatParamsV25.getBusinessExtra()) != null) {
            numValueOf2 = Integer.valueOf(businessExtra2.getEnterFromEnum());
        } else {
            numValueOf2 = null;
        }
        pairArr[4] = TuplesKt.to("enter_from", String.valueOf(numValueOf2));
        EnterChatParamsV2 enterChatParamsV26 = error.LJII;
        if (enterChatParamsV26 != null) {
            enterFromForMob = enterChatParamsV26.getEnterFromForMob();
        } else {
            enterFromForMob = null;
        }
        pairArr[5] = TuplesKt.to("enter_from_for_mob", String.valueOf(enterFromForMob));
        EnterChatParamsV2 enterChatParamsV27 = error.LJII;
        if (enterChatParamsV27 != null) {
            enterMethodForMob = enterChatParamsV27.getEnterMethodForMob();
        } else {
            enterMethodForMob = null;
        }
        pairArr[6] = TuplesKt.to("enter_method_for_mob", String.valueOf(enterMethodForMob));
        EnterChatParamsV2 enterChatParamsV28 = error.LJII;
        if (enterChatParamsV28 != null && (businessExtra = enterChatParamsV28.getBusinessExtra()) != null) {
            enterFromForEnterMob = businessExtra.getEnterFromForEnterMob();
        } else {
            enterFromForEnterMob = null;
        }
        pairArr[7] = TuplesKt.to("enter_from_for_enter_mob", String.valueOf(enterFromForEnterMob));
        EnterChatParamsV2 enterChatParamsV29 = error.LJII;
        if (enterChatParamsV29 != null) {
            businessExtra4 = enterChatParamsV29.getBusinessExtra();
        }
        pairArr[8] = TuplesKt.to("business_params", String.valueOf(businessExtra4));
        pairArr[9] = TuplesKt.to("error_msg", String.valueOf(error.LJ));
        C1866710yZG.LJFF("chat_room_strict_safe_mode", MapsKt__MapsKt.mutableMapOf(pairArr));
    }
}
