package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.search.icon.DynamicImageSetting;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203060hIr {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        String str;
        LinkedTreeMap<String, String> linkedTreeMap;
        Map<String, LinkedTreeMap<String, String>> mapLIZ = DynamicImageSetting.LIZ();
        if (mapLIZ != null && (linkedTreeMap = mapLIZ.get("ai_chat_page_title")) != null) {
            str = linkedTreeMap.get("enable_app_guide_entrance_show_event");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }
}
