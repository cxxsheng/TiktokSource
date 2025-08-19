package X;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondCellIconStruct;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondCell;
import java.util.ArrayList;

@SettingsKey("nearby_diamond_tab_defaults")
/* renamed from: X.0cB3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006020cB3 {
    public static final /* synthetic */ int LIZ = 0;

    public static NearbyDiamondCell[] LIZ() {
        NearbyDiamondCell nearbyDiamondCell = new NearbyDiamondCell();
        nearbyDiamondCell.eventName = "city";
        nearbyDiamondCell.desc = "探索其他地区";
        nearbyDiamondCell.title = "切换城市";
        nearbyDiamondCell.schema = "aweme://nearby/select/nearby";
        nearbyDiamondCell.type = 2;
        nearbyDiamondCell.background = "135,#4267EA,#6C8AF4";
        ArrayList arrayList = new ArrayList();
        NearbyDiamondCellIconStruct nearbyDiamondCellIconStruct = new NearbyDiamondCellIconStruct();
        nearbyDiamondCellIconStruct.mode = "light";
        nearbyDiamondCellIconStruct.url = "https://p3.douyinpic.com/aweme-client-static-resource/nearby_diamond_weather_light.image~tplv-obj.image";
        nearbyDiamondCellIconStruct.image = "https://p3.douyinpic.com/aweme-client-static-resource/nearby_diamond_weather_light_image.image~tplv-obj.image";
        NearbyDiamondCellIconStruct nearbyDiamondCellIconStruct2 = new NearbyDiamondCellIconStruct();
        nearbyDiamondCellIconStruct2.mode = "dark";
        nearbyDiamondCellIconStruct2.url = "https://p3.douyinpic.com/aweme-client-static-resource/nearby_diamond_weather_dark.image~tplv-obj.image";
        nearbyDiamondCellIconStruct2.image = "https://p3.douyinpic.com/aweme-client-static-resource/nearby_diamond_weather_dark_image.image~tplv-obj.image";
        arrayList.add(nearbyDiamondCellIconStruct);
        arrayList.add(nearbyDiamondCellIconStruct2);
        nearbyDiamondCell.icons = arrayList;
        return new NearbyDiamondCell[]{nearbyDiamondCell};
    }
}
