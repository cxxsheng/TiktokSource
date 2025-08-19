package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KzP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539720KzP {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(boolean z, boolean z2) {
        String str;
        String str2;
        if (z2) {
            str = "shoot";
        } else {
            str = "album";
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("pic_from", str);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[1] = TuplesKt.to("is_first_replace", str2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static void LIZIZ(String str, String str2, String switchType) {
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("switch_type", switchType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_avatar_page_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.relation.avatar.logic.AvatarMobHelper", "com.ss.android.ugc.aweme.social.relation.avatar.logic.AvatarMobHelper", "mobEditAvatarPageSwitch", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
