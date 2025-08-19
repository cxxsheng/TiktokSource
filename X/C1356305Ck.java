package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1356305Ck {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String clickMethod) {
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("protected_name_confirm_click", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_method", clickMethod)), "com.ss.android.ugc.aweme.profile.util.ProtectedNameMobUtil", "com.ss.android.ugc.aweme.profile.util.ProtectedNameMobUtil", "mobConfirmDialogActionClick", "(Ljava/lang/String;)V", "0");
    }
}
