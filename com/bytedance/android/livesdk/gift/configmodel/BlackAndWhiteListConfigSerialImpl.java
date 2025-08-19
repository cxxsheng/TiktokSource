package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C21127617fL;
import X.InterfaceC21127517fK;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class BlackAndWhiteListConfigSerialImpl extends SerializableObjectBase<InterfaceC21127517fK> implements InterfaceC21127517fK, C07WH {
    public final boolean enable;
    public final long expireTime;
    public final int length;

    @Override // X.InterfaceC21127517fK
    public boolean getEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127517fK.LLJJJIL.getClass();
        return ((Boolean) dataNode.get(C21127617fL.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21127517fK
    public long getExpireTime() {
        Long lValueOf = Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127517fK.LLJJJIL.getClass();
        return ((Long) dataNode.get(C21127617fL.LIZJ, lValueOf)).longValue();
    }

    @Override // X.InterfaceC21127517fK
    public int getLength() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127517fK.LLJJJIL.getClass();
        return ((Integer) dataNode.get(C21127617fL.LIZLLL, 10)).intValue();
    }
}
