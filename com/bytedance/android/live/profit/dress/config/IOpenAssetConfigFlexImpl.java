package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21200517r6;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IOpenAssetConfigFlexImpl extends FlexModelBase<IOpenAssetConfig> implements IOpenAssetConfig, C07WH {
    public final int alignType;
    public final long assetId;
    public final String avatarBorderDressId;
    public final String extra;
    public final long price;
    public final String schema;
    public final IText templateText;
    public NullableCachedModelProperty<IText> templateTextDelegate;
    public final long textHeight;
    public final long textWidth;

    @Override // com.bytedance.android.live.profit.dress.config.IOpenAssetConfig
    public IText getTemplateText() {
        return this.templateTextDelegate.getValue();
    }

    public IOpenAssetConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IOpenAssetConfig.class));
        IOpenAssetConfig.Companion.getClass();
        this.templateTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C21200517r6.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IOpenAssetConfig
    public int getAlignType() {
        FlexDataNode dataNode = getDataNode();
        IOpenAssetConfig.Companion.getClass();
        return ((Integer) dataNode.get(C21200517r6.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IOpenAssetConfig
    public long getAssetId() {
        FlexDataNode dataNode = getDataNode();
        IOpenAssetConfig.Companion.getClass();
        return ((Long) dataNode.get(C21200517r6.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IOpenAssetConfig
    public String getAvatarBorderDressId() {
        FlexDataNode dataNode = getDataNode();
        IOpenAssetConfig.Companion.getClass();
        return (String) dataNode.get(C21200517r6.LJII, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IOpenAssetConfig
    public String getExtra() {
        FlexDataNode dataNode = getDataNode();
        IOpenAssetConfig.Companion.getClass();
        return (String) dataNode.get(C21200517r6.LJI, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IOpenAssetConfig
    public long getPrice() {
        FlexDataNode dataNode = getDataNode();
        IOpenAssetConfig.Companion.getClass();
        return ((Long) dataNode.get(C21200517r6.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IOpenAssetConfig
    public String getSchema() {
        FlexDataNode dataNode = getDataNode();
        IOpenAssetConfig.Companion.getClass();
        return (String) dataNode.get(C21200517r6.LJIIIZ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IOpenAssetConfig
    public long getTextHeight() {
        FlexDataNode dataNode = getDataNode();
        IOpenAssetConfig.Companion.getClass();
        return ((Long) dataNode.get(C21200517r6.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IOpenAssetConfig
    public long getTextWidth() {
        FlexDataNode dataNode = getDataNode();
        IOpenAssetConfig.Companion.getClass();
        return ((Long) dataNode.get(C21200517r6.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IOpenAssetConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IOpenAssetConfig.Companion.getClass();
        this.templateTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C21200517r6.LJIIIIZZ, null);
        getDataNode().initWith(reader, C21200517r6.LJIIJ);
    }
}
