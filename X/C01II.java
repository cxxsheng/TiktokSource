package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;

@SettingsKey("ec_mall_delivery_guide_popup")
/* renamed from: X.01II, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01II {
    public static final C01IH LIZ = (C01IH) SettingsManager.getInstance().getValueSafely("ec_mall_delivery_guide_popup", C01IH.class, new C01IH("", new LinkedHashMap(), new LinkedHashMap()));
}
