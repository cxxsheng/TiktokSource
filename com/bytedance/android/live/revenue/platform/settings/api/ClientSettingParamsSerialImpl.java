package com.bytedance.android.live.revenue.platform.settings.api;

import X.C07WH;
import X.C21125417ez;
import X.InterfaceC21126317f8;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ClientSettingParamsSerialImpl extends SerializableObjectBase<InterfaceC21126317f8> implements InterfaceC21126317f8, C07WH {
    public final String key;
    public final int type;

    @Override // X.InterfaceC21126317f8
    public String getKey() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21126317f8.LJLJJLL.getClass();
        return (String) dataNode.get(C21125417ez.LIZJ, "");
    }

    @Override // X.InterfaceC21126317f8
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21126317f8.LJLJJLL.getClass();
        return ((Integer) dataNode.get(C21125417ez.LIZIZ, 0)).intValue();
    }
}
