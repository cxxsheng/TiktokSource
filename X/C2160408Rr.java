package X;

import com.bytedance.locallife.biz.collect.guide.SettingData;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.08Rr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2160408Rr {
    public static final SettingData LIZ;

    static {
        SettingData settingData = new SettingData(CollectionsKt__CollectionsJVMKt.listOf("detail_pay_footer/template.js"));
        SettingData settingData2 = (SettingData) HostServiceUtilsKt.LJJJJLI().LIZ(SettingData.class, null, "goods_detail_collect_guide_url");
        if (settingData2 != null) {
            settingData = settingData2;
        }
        LIZ = settingData;
    }
}
