package com.bytedance.android.livesdk.gift.platform.core.setting;

import X.C07WH;
import X.C21218717u2;
import X.C21248617yr;
import X.InterfaceC21218617u1;
import X.InterfaceC21218817u3;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class HarmonyGiftPanelSettingSerialImpl extends SerializableObjectBase<InterfaceC21218617u1> implements InterfaceC21218617u1, C07WH {
    public final InterfaceC21218817u3 bannerOpenSchemaConfig;
    public CachedModelProperty<InterfaceC21218817u3> bannerOpenSchemaConfigDelegate;
    public final List<Integer> disableBuffCardList;
    public final List<String> disableDiyCardList;
    public final boolean enable;
    public final String scheme;

    public InterfaceC21218817u3 getBannerOpenSchemaConfig() {
        return this.bannerOpenSchemaConfigDelegate.getValue();
    }

    public HarmonyGiftPanelSettingSerialImpl() {
        InterfaceC21218617u1.LLLI.getClass();
        this.bannerOpenSchemaConfigDelegate = new CachedModelProperty<>(getDataNode(), C21218717u2.LJFF, C21248617yr.LIZLLL(InterfaceC21218817u3.class));
    }

    public List<Integer> getDisableBuffCardList() {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218617u1.LLLI.getClass();
        return (List) dataNode.get(C21218717u2.LJ, listEmptyList);
    }

    public List<String> getDisableDiyCardList() {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218617u1.LLLI.getClass();
        return (List) dataNode.get(C21218717u2.LIZLLL, listEmptyList);
    }

    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218617u1.LLLI.getClass();
        return ((Boolean) dataNode.get(C21218717u2.LIZIZ, bool)).booleanValue();
    }

    public String getScheme() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218617u1.LLLI.getClass();
        return (String) dataNode.get(C21218717u2.LIZJ, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_gift_panel_harmony%2Fpages%2Fgift_dynamic_panel%2Ftemplate.js&container_bg_color=%2300000000&type=popup&gravity=bottom&horizontal_width=375&height_percent=100&settings_keys=live_gift_harmony_gift_panel_config&aio_params=%7B%0A%20%20%20%20%22rpcs%22%3A%20%7B%0A%20%20%20%20%20%20%20%20%22panel_init_data%22%20%3A%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%22id%22%20%3A%20%22webcast.revenue.biz.gift.kmp.dialog.ShowGiftDialogDataUseCase.GetInitialPanelInfo%22%2C%0A%20%20%20%20%20%20%20%20%20%20%20%20%22param_names%22%20%3A%20%5B%5D%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%7D");
    }
}
