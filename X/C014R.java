package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_ai_double_spring_25_chat_forbid_add_list")
/* renamed from: X.014R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014R {

    @Group(isDefault = true, value = "默认关闭")
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    public static boolean LIZ(String botId) {
        Intrinsics.checkNotNullParameter(botId, "botId");
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<String> arrayList = LIZ;
        ?? r0 = (List) settingsManager.getValueSafely("im_ai_double_spring_25_chat_forbid_add_list", ArrayList.class, arrayList);
        if (r0 == 0) {
            if (arrayList == null) {
                return false;
            }
        } else {
            arrayList = r0;
        }
        if (arrayList.contains(botId)) {
            return true;
        }
        return false;
    }
}
