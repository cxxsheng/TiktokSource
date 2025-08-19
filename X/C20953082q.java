package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.trade.goods.settings.SettingData;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

@SettingsKey("goods_detail_collect_guide_url")
/* renamed from: X.082q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20953082q {
    public static final SettingData LIZ;

    static {
        SettingData settingData = new SettingData(CollectionsKt__CollectionsJVMKt.listOf("detail_pay_footer/template.js"));
        SettingData settingData2 = (SettingData) SettingsManager.getInstance().getValueSafely("goods_detail_collect_guide_url", SettingData.class, settingData);
        if (settingData2 != null) {
            settingData = settingData2;
        }
        LIZ = settingData;
    }
}
