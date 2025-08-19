package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0AK1;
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
/* loaded from: classes51.dex */
public class DelegateSettingDataFlexImpl extends FlexModelBase<DelegateSettingData> implements DelegateSettingData, C07WH {
    public boolean enableDelegate;
    public String prompt;
    public boolean showPanel;
    public Integer status;
    public IImageModel tagImageUrl;
    public NullableCachedModelProperty<IImageModel> tagImageUrlDelegate;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.DelegateSettingData
    public IImageModel getTagImageUrl() {
        return this.tagImageUrlDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.DelegateSettingData
    public void setTagImageUrl(IImageModel iImageModel) {
        this.tagImageUrlDelegate.setValue(iImageModel);
    }

    public DelegateSettingDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DelegateSettingData.class));
        DelegateSettingData.Companion.getClass();
        this.tagImageUrlDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AK1.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.DelegateSettingData
    public boolean getEnableDelegate() {
        FlexDataNode dataNode = getDataNode();
        DelegateSettingData.Companion.getClass();
        return ((Boolean) dataNode.get(C0AK1.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.DelegateSettingData
    public String getPrompt() {
        FlexDataNode dataNode = getDataNode();
        DelegateSettingData.Companion.getClass();
        return (String) dataNode.get(C0AK1.LJ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.DelegateSettingData
    public boolean getShowPanel() {
        FlexDataNode dataNode = getDataNode();
        DelegateSettingData.Companion.getClass();
        return ((Boolean) dataNode.get(C0AK1.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.DelegateSettingData
    public Integer getStatus() {
        FlexDataNode dataNode = getDataNode();
        DelegateSettingData.Companion.getClass();
        return (Integer) dataNode.get(C0AK1.LJFF, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.DelegateSettingData
    public void setPrompt(String str) {
        FlexDataNode dataNode = getDataNode();
        DelegateSettingData.Companion.getClass();
        dataNode.set(C0AK1.LJ, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.DelegateSettingData
    public void setStatus(Integer num) {
        FlexDataNode dataNode = getDataNode();
        DelegateSettingData.Companion.getClass();
        dataNode.set(C0AK1.LJFF, num);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.DelegateSettingData
    public void setEnableDelegate(boolean z) {
        FlexDataNode dataNode = getDataNode();
        DelegateSettingData.Companion.getClass();
        dataNode.set(C0AK1.LIZJ, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.DelegateSettingData
    public void setShowPanel(boolean z) {
        FlexDataNode dataNode = getDataNode();
        DelegateSettingData.Companion.getClass();
        dataNode.set(C0AK1.LIZIZ, Boolean.valueOf(z));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DelegateSettingDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        DelegateSettingData.Companion.getClass();
        this.tagImageUrlDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AK1.LIZLLL, null);
        getDataNode().initWith(reader, C0AK1.LJI);
    }
}
