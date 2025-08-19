package X;

import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupSettingItem;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835160xkN {
    public static final C0FQ7 LIZ(String type, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        String desc = null;
        C0FQ7 c0fq7 = new C0FQ7(null, null, 0, 63);
        GroupSettingItem groupSettingItem = (GroupSettingItem) map.get(type);
        if (groupSettingItem != null) {
            desc = groupSettingItem.getDesc();
        }
        c0fq7.LIZ = desc;
        return c0fq7;
    }
}
