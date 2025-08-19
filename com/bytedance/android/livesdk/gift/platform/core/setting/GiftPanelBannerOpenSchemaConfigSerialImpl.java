package com.bytedance.android.livesdk.gift.platform.core.setting;

import X.C07WH;
import X.C21218917u4;
import X.InterfaceC21218817u3;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftPanelBannerOpenSchemaConfigSerialImpl extends SerializableObjectBase<InterfaceC21218817u3> implements InterfaceC21218817u3, C07WH {
    public final boolean enableAll;
    public final List<Integer> enableGiftIds;

    public boolean getEnableAll() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218817u3.LLLFZ.getClass();
        return ((Boolean) dataNode.get(C21218917u4.LIZIZ, bool)).booleanValue();
    }

    public List<Integer> getEnableGiftIds() {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218817u3.LLLFZ.getClass();
        return (List) dataNode.get(C21218917u4.LIZJ, listEmptyList);
    }
}
