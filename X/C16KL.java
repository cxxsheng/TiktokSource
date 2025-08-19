package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;

/* renamed from: X.16KL, reason: invalid class name */
/* loaded from: classes38.dex */
public final /* synthetic */ class C16KL {
    public static PoiSetting LIZ() {
        IABParcelWrapperService iABParcelWrapperService = IABParcelWrapperService.CC.get();
        PoiSetting poiSetting = C16IF.LIZ;
        PoiSetting poiSetting2 = (PoiSetting) iABParcelWrapperService.LIZ(C16IF.class, PoiSetting.class, poiSetting, true);
        if (poiSetting2 == null) {
            return (PoiSetting) SettingsManager.getInstance().getValueSafely("poi_setting", PoiSetting.class, poiSetting);
        }
        return poiSetting2;
    }
}
