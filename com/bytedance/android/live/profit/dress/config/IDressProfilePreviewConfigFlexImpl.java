package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C1635980sZ7;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class IDressProfilePreviewConfigFlexImpl extends FlexModelBase<IDressProfilePreviewConfig> implements IDressProfilePreviewConfig, C07WH {
    public final IButtonConfig buttonConfig;
    public NullableCachedModelProperty<IButtonConfig> buttonConfigDelegate;
    public final boolean enablePreview;
    public final String logExtra;
    public final long profilePreviewAssetId;
    public final int profileTextAlignTypeInt;

    @Override // com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig
    public IButtonConfig getButtonConfig() {
        return this.buttonConfigDelegate.getValue();
    }

    public IDressProfilePreviewConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IDressProfilePreviewConfig.class));
        IDressProfilePreviewConfig.Companion.getClass();
        this.buttonConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635980sZ7.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig
    public boolean getEnablePreview() {
        FlexDataNode dataNode = getDataNode();
        IDressProfilePreviewConfig.Companion.getClass();
        return ((Boolean) dataNode.get(C1635980sZ7.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig
    public String getLogExtra() {
        FlexDataNode dataNode = getDataNode();
        IDressProfilePreviewConfig.Companion.getClass();
        return (String) dataNode.get(C1635980sZ7.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig
    public long getProfilePreviewAssetId() {
        FlexDataNode dataNode = getDataNode();
        IDressProfilePreviewConfig.Companion.getClass();
        return ((Long) dataNode.get(C1635980sZ7.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig
    public int getProfileTextAlignTypeInt() {
        FlexDataNode dataNode = getDataNode();
        IDressProfilePreviewConfig.Companion.getClass();
        return ((Integer) dataNode.get(C1635980sZ7.LJFF, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IDressProfilePreviewConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IDressProfilePreviewConfig.Companion.getClass();
        this.buttonConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635980sZ7.LIZJ, null);
        getDataNode().initWith(reader, C1635980sZ7.LJI);
    }
}
