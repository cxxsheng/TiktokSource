package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C1638060scT;
import X.C21248617yr;
import X.InterfaceC1638040scR;
import X.InterfaceC1638070scU;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class TraySpecialComboRangeConfigSerialImpl extends SerializableObjectBase<InterfaceC1638070scU> implements InterfaceC1638070scU, C07WH {
    public final InterfaceC1638040scR bigGiftConfig;
    public CachedModelProperty<InterfaceC1638040scR> bigGiftConfigDelegate;
    public final boolean enable;
    public final long smallGiftComboDuration;
    public final InterfaceC1638040scR smallGiftConfig;
    public CachedModelProperty<InterfaceC1638040scR> smallGiftConfigDelegate;

    @Override // X.InterfaceC1638070scU
    public InterfaceC1638040scR getBigGiftConfig() {
        return this.bigGiftConfigDelegate.getValue();
    }

    @Override // X.InterfaceC1638070scU
    public InterfaceC1638040scR getSmallGiftConfig() {
        return this.smallGiftConfigDelegate.getValue();
    }

    @Override // X.InterfaceC1638070scU
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1638070scU.LLJLLIL.getClass();
        return ((Boolean) dataNode.get(C1638060scT.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1638070scU
    public long getSmallGiftComboDuration() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1638070scU.LLJLLIL.getClass();
        return ((Long) dataNode.get(C1638060scT.LJ, 3L)).longValue();
    }

    public TraySpecialComboRangeConfigSerialImpl() {
        InterfaceC1638070scU.LLJLLIL.getClass();
        this.bigGiftConfigDelegate = new CachedModelProperty<>(getDataNode(), C1638060scT.LIZJ, C21248617yr.LIZLLL(InterfaceC1638040scR.class));
        this.smallGiftConfigDelegate = new CachedModelProperty<>(getDataNode(), C1638060scT.LIZLLL, C21248617yr.LIZLLL(InterfaceC1638040scR.class));
    }
}
