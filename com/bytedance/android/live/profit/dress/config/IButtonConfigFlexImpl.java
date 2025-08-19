package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C1635990sZ8;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class IButtonConfigFlexImpl extends FlexModelBase<IButtonConfig> implements IButtonConfig, C07WH {
    public final String bgColor;
    public final String color;
    public final boolean enable;
    public final String schema;
    public final String text;

    public IButtonConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IButtonConfig.class));
    }

    @Override // com.bytedance.android.live.profit.dress.config.IButtonConfig
    public String getBgColor() {
        FlexDataNode dataNode = getDataNode();
        IButtonConfig.Companion.getClass();
        return (String) dataNode.get(C1635990sZ8.LJ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IButtonConfig
    public String getColor() {
        FlexDataNode dataNode = getDataNode();
        IButtonConfig.Companion.getClass();
        return (String) dataNode.get(C1635990sZ8.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IButtonConfig
    public boolean getEnable() {
        FlexDataNode dataNode = getDataNode();
        IButtonConfig.Companion.getClass();
        return ((Boolean) dataNode.get(C1635990sZ8.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IButtonConfig
    public String getSchema() {
        FlexDataNode dataNode = getDataNode();
        IButtonConfig.Companion.getClass();
        return (String) dataNode.get(C1635990sZ8.LJFF, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IButtonConfig
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IButtonConfig.Companion.getClass();
        return (String) dataNode.get(C1635990sZ8.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IButtonConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IButtonConfig.Companion.getClass();
        dataNode.initWith(reader, C1635990sZ8.LJI);
    }
}
