package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;

@SettingsKey("life_service_scan_redirect")
/* renamed from: X.00zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C303800zp {
    public static final C303800zp LIZ = new C303800zp();

    @Group(isDefault = true, value = "默认配置")
    public static final ArrayList<String> LIZIZ;
    public static final ArrayList<String> LIZJ;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        LIZIZ = arrayList;
        ArrayList<String> arrayList2 = (ArrayList) SettingsManager.getInstance().getValueSafely("life_service_scan_redirect", ArrayList.class, arrayList);
        if (arrayList2 != null) {
            arrayList = arrayList2;
        }
        LIZJ = arrayList;
    }
}
