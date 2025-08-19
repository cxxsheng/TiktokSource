package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;

@SettingsKey("offline_life_service_uri_white_list")
/* renamed from: X.00zo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C303700zo {
    public static final C303700zo LIZ = new C303700zo();

    @Group(isDefault = true, value = "默认配置")
    public static final ArrayList<String> LIZIZ;
    public static final ArrayList<String> LIZJ;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        LIZIZ = arrayList;
        ArrayList<String> arrayList2 = (ArrayList) SettingsManager.getInstance().getValueSafely("offline_life_service_uri_white_list", ArrayList.class, arrayList);
        if (arrayList2 != null) {
            arrayList = arrayList2;
        }
        LIZJ = arrayList;
    }
}
