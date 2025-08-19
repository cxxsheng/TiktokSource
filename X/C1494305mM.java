package X;

import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.05mM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1494305mM {
    public static PoiCommentData LIZ(Intent intent) {
        int iIntValue;
        Integer intOrNull;
        int iIntValue2;
        Integer intOrNull2;
        Integer intOrNull3;
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("grade_type");
        if (stringExtra != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra)) != null) {
            iIntValue = intOrNull3.intValue();
        } else {
            iIntValue = -1;
        }
        String stringExtra2 = intent.getStringExtra("source_type");
        if (stringExtra2 != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra2);
        } else {
            intOrNull = null;
        }
        String stringExtra3 = intent.getStringExtra("source_id");
        String stringExtra4 = intent.getStringExtra("poi_id");
        String stringExtra5 = intent.getStringExtra("has_reward");
        if (stringExtra5 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra5)) != null) {
            iIntValue2 = intOrNull2.intValue();
        } else {
            iIntValue2 = 0;
        }
        boolean zAreEqual = Intrinsics.areEqual(intent.getStringExtra("is_modal"), ProfileManager.VERSION);
        String stringExtra6 = intent.getStringExtra("enter_from");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        String stringExtra7 = intent.getStringExtra("poi_backend_type");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        String stringExtra8 = intent.getStringExtra("group_id");
        if (stringExtra8 == null) {
            stringExtra8 = "";
        }
        return new PoiCommentData(iIntValue, intOrNull, stringExtra3, stringExtra4, iIntValue2, zAreEqual, stringExtra6, stringExtra7, stringExtra8);
    }
}
