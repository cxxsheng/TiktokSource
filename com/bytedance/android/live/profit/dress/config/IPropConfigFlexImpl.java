package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21197217qZ;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IPropConfigFlexImpl extends FlexModelBase<IPropConfig> implements IPropConfig, C07WH {
    public final String beautyEffectId;
    public final IImageModel linkmicEffect;
    public NullableCachedModelProperty<IImageModel> linkmicEffectDelegate;
    public final Map<Long, IImageModel> playValueIcon;
    public final IImageModel staticLinkmicImg;
    public NullableCachedModelProperty<IImageModel> staticLinkmicImgDelegate;

    @Override // com.bytedance.android.live.profit.dress.config.IPropConfig
    public IImageModel getLinkmicEffect() {
        return this.linkmicEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IPropConfig
    public IImageModel getStaticLinkmicImg() {
        return this.staticLinkmicImgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IPropConfig
    public String getBeautyEffectId() {
        FlexDataNode dataNode = getDataNode();
        IPropConfig.Companion.getClass();
        return (String) dataNode.get(C21197217qZ.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.IPropConfig
    public Map<Long, IImageModel> getPlayValueIcon() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IPropConfig.Companion.getClass();
        Map<Long, IImageModel> map = (Map) dataNode.get(C21197217qZ.LIZIZ, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    public IPropConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPropConfig.class));
        IPropConfig.Companion.getClass();
        this.linkmicEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197217qZ.LIZJ, null);
        this.staticLinkmicImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197217qZ.LJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPropConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPropConfig.Companion.getClass();
        this.linkmicEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197217qZ.LIZJ, null);
        this.staticLinkmicImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197217qZ.LJ, null);
        getDataNode().initWith(reader, C21197217qZ.LJFF);
    }
}
