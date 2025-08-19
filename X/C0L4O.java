package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L4O, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L4O {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_aweme_avatar_popup", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_type", action)), "com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAppearanceUtils", "com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAppearanceUtils", "mobChangeAwemeAvatarPopup", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("save_profile_photo", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("params_for_activity", "ug_activity")), "com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAppearanceUtils", "com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAppearanceUtils", "mobSaveProfilePhoto", "(Ljava/lang/String;)V", "0");
    }
}
