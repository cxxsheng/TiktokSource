package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AKC;
import com.bytedance.android.live.core.resources.AssetPoolConfig;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class AssetsListResultFlexImpl extends FlexModelBase<AssetsListResult> implements AssetsListResult, C07WH {
    public final Map<String, AssetPoolConfig> assetPools;
    public List<? extends IAssetsModel> assets;
    public List<Long> deleteAssets;
    public boolean enableEffectListV2;
    public IImageTemplate imageTemplate;
    public CachedModelProperty<IImageTemplate> imageTemplateDelegate;
    public List<Long> zipSweepMarkAssets;

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public IImageTemplate getImageTemplate() {
        return this.imageTemplateDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public void setImageTemplate(IImageTemplate value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.imageTemplateDelegate.setValue(value);
    }

    public AssetsListResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(AssetsListResult.class));
        AssetsListResult.Companion.getClass();
        this.imageTemplateDelegate = new CachedModelProperty<>(getDataNode(), C0AKC.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public Map<String, AssetPoolConfig> getAssetPools() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        AssetsListResult.Companion.getClass();
        return (Map) dataNode.get(C0AKC.LJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public List<IAssetsModel> getAssets() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        AssetsListResult.Companion.getClass();
        return (List) dataNode.get(C0AKC.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public List<Long> getDeleteAssets() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        AssetsListResult.Companion.getClass();
        List<Long> list = (List) dataNode.get(C0AKC.LIZJ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public boolean getEnableEffectListV2() {
        FlexDataNode dataNode = getDataNode();
        AssetsListResult.Companion.getClass();
        return ((Boolean) dataNode.get(C0AKC.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public List<Long> getZipSweepMarkAssets() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        AssetsListResult.Companion.getClass();
        List<Long> list = (List) dataNode.get(C0AKC.LJFF, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public void setAssets(List<? extends IAssetsModel> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        AssetsListResult.Companion.getClass();
        dataNode.set(C0AKC.LIZIZ, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public void setDeleteAssets(List<Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        AssetsListResult.Companion.getClass();
        dataNode.set(C0AKC.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public void setEnableEffectListV2(boolean z) {
        FlexDataNode dataNode = getDataNode();
        AssetsListResult.Companion.getClass();
        dataNode.set(C0AKC.LIZLLL, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetsListResult
    public void setZipSweepMarkAssets(List<Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        AssetsListResult.Companion.getClass();
        dataNode.set(C0AKC.LJFF, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AssetsListResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        AssetsListResult.Companion.getClass();
        this.imageTemplateDelegate = new CachedModelProperty<>(getDataNode(), C0AKC.LJI, null);
        getDataNode().initWith(reader, C0AKC.LJII);
    }
}
