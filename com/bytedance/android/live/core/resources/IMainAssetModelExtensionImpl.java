package com.bytedance.android.live.core.resources;

import X.C07WH;
import X.C0AKR;
import X.C0AL3;
import X.C21248617yr;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMainAssetModelExtensionImpl extends ModelExtensionBase<IAssetsModel, IMainAssetModel> implements IMainAssetModel, C07WH {
    public final AnchorGuide anchorGuide;
    public NullableCachedModelProperty<AnchorGuide> anchorGuideDelegate;
    public int assetSource;
    public long expireTime;
    public final boolean faceResourceRepelHighSticker;
    public final boolean isTest;

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel
    public AnchorGuide getAnchorGuide() {
        return this.anchorGuideDelegate.getValue();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final AssetCleanStrategy getCleanStrategy() {
        return getFlexInstance().getCleanStrategy();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final String getDescribe() {
        return getFlexInstance().getDescribe();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final int getDownloadType() {
        return getFlexInstance().getDownloadType();
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel, com.bytedance.android.live.core.resources.IAssetsModel
    public final ResourceH265Model getH265ResourceModel() {
        return getFlexInstance().getH265ResourceModel();
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel, com.bytedance.android.live.core.resources.IAssetsModel
    public final ResourceH265SuperModel getH265SuperResourceModel() {
        return getFlexInstance().getH265SuperResourceModel();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final long getId() {
        return getFlexInstance().getId();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final String getLokiExtra() {
        return getFlexInstance().getLokiExtra();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final C0AKR getLokiExtraModel() {
        return getFlexInstance().getLokiExtraModel();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final String getLynxSchema() {
        return getFlexInstance().getLynxSchema();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final String getMD5() {
        return getFlexInstance().getMD5();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final List<String> getModelRequirements() {
        return getFlexInstance().getModelRequirements();
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel, com.bytedance.android.live.core.resources.IAssetsModel
    public final long getModifyVersion() {
        return getFlexInstance().getModifyVersion();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final String getName() {
        return getFlexInstance().getName();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final ResourceModel getResourceModel() {
        return getFlexInstance().getResourceModel();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final int getResourceType() {
        return getFlexInstance().getResourceType();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final String getResourceUri() {
        return getFlexInstance().getResourceUri();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final long getSize() {
        return getFlexInstance().getSize();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final boolean isHighCostAsset() {
        return getFlexInstance().isHighCostAsset();
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setCdnDomainOpt(boolean z) {
        getFlexInstance().setCdnDomainOpt(z);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setDescribe(String str) {
        getFlexInstance().setDescribe(str);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setDownloadType(int i) {
        getFlexInstance().setDownloadType(i);
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel, com.bytedance.android.live.core.resources.IAssetsModel
    public final void setH265ResourceModel(ResourceH265Model resourceH265Model) {
        getFlexInstance().setH265ResourceModel(resourceH265Model);
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel, com.bytedance.android.live.core.resources.IAssetsModel
    public final void setH265SuperResourceModel(ResourceH265SuperModel resourceH265SuperModel) {
        getFlexInstance().setH265SuperResourceModel(resourceH265SuperModel);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setId(long j) {
        getFlexInstance().setId(j);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setLokiExtra(String str) {
        getFlexInstance().setLokiExtra(str);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setLokiExtraModel(C0AKR c0akr) {
        getFlexInstance().setLokiExtraModel(c0akr);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setLynxSchema(String str) {
        getFlexInstance().setLynxSchema(str);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setMD5(String str) {
        getFlexInstance().setMD5(str);
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel, com.bytedance.android.live.core.resources.IAssetsModel
    public final void setModifyVersion(long j) {
        getFlexInstance().setModifyVersion(j);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setName(String str) {
        getFlexInstance().setName(str);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setResourceModel(ResourceModel resourceModel) {
        getFlexInstance().setResourceModel(resourceModel);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setResourceType(int i) {
        getFlexInstance().setResourceType(i);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setResourceUri(String str) {
        getFlexInstance().setResourceUri(str);
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public final void setSize(long j) {
        getFlexInstance().setSize(j);
    }

    public IMainAssetModelExtensionImpl() {
        this((IAssetsModel) ((FlexModel) C21248617yr.LIZLLL(IAssetsModel.class)));
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel
    public int getAssetSource() {
        FlexDataNode dataNode = getDataNode();
        IMainAssetModel.Companion.getClass();
        return ((Integer) dataNode.get(C0AL3.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel
    public long getExpireTime() {
        FlexDataNode dataNode = getDataNode();
        IMainAssetModel.Companion.getClass();
        return ((Long) dataNode.get(C0AL3.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel
    public boolean getFaceResourceRepelHighSticker() {
        FlexDataNode dataNode = getDataNode();
        IMainAssetModel.Companion.getClass();
        return ((Boolean) dataNode.get(C0AL3.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel
    public boolean isTest() {
        FlexDataNode dataNode = getDataNode();
        IMainAssetModel.Companion.getClass();
        return ((Boolean) dataNode.get(C0AL3.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainAssetModelExtensionImpl(IAssetsModel flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainAssetModel.Companion.getClass();
        this.anchorGuideDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AL3.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel
    public void setAssetSource(int i) {
        FlexDataNode dataNode = getDataNode();
        IMainAssetModel.Companion.getClass();
        dataNode.set(C0AL3.LJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.core.resources.IMainAssetModel
    public void setExpireTime(long j) {
        FlexDataNode dataNode = getDataNode();
        IMainAssetModel.Companion.getClass();
        dataNode.set(C0AL3.LJFF, Long.valueOf(j));
    }
}
