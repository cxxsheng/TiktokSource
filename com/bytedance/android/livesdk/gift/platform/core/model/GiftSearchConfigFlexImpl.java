package com.bytedance.android.livesdk.gift.platform.core.model;

import X.C07WH;
import X.C1644550smw;
import com.bytedance.android.live.api.IImageModel;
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
public class GiftSearchConfigFlexImpl extends FlexModelBase<GiftSearchConfig> implements GiftSearchConfig, C07WH {
    public final Boolean closeGiftPanel;
    public final IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;
    public final Boolean isNormalSearch;
    public final String schema;

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.GiftSearchConfig
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    public GiftSearchConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GiftSearchConfig.class));
        GiftSearchConfig.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C1644550smw.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.GiftSearchConfig
    public Boolean getCloseGiftPanel() {
        FlexDataNode dataNode = getDataNode();
        GiftSearchConfig.Companion.getClass();
        return (Boolean) dataNode.get(C1644550smw.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.GiftSearchConfig
    public String getSchema() {
        FlexDataNode dataNode = getDataNode();
        GiftSearchConfig.Companion.getClass();
        return (String) dataNode.get(C1644550smw.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.GiftSearchConfig
    public Boolean isNormalSearch() {
        FlexDataNode dataNode = getDataNode();
        GiftSearchConfig.Companion.getClass();
        return (Boolean) dataNode.get(C1644550smw.LJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftSearchConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        GiftSearchConfig.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C1644550smw.LIZIZ, null);
        getDataNode().initWith(reader, C1644550smw.LJFF);
    }
}
