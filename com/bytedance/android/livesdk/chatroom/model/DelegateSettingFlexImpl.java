package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.model.DelegateSetting;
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
public class DelegateSettingFlexImpl extends FlexModelBase<DelegateSetting> implements DelegateSetting, C07WH {
    public boolean enableDelegate;
    public String prompt;
    public boolean showPanel;
    public Integer status;
    public IImageModel tagImageUrl;
    public NullableCachedModelProperty<IImageModel> tagImageUrlDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.DelegateSetting
    public IImageModel getTagImageUrl() {
        return this.tagImageUrlDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.DelegateSetting
    public void setTagImageUrl(IImageModel iImageModel) {
        this.tagImageUrlDelegate.setValue(iImageModel);
    }

    public DelegateSettingFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DelegateSetting.class));
        DelegateSetting.Companion.getClass();
        this.tagImageUrlDelegate = new NullableCachedModelProperty<>(getDataNode(), DelegateSetting.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.DelegateSetting
    public boolean getEnableDelegate() {
        FlexDataNode dataNode = getDataNode();
        DelegateSetting.Companion.getClass();
        return ((Boolean) dataNode.get(DelegateSetting.Companion.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.DelegateSetting
    public String getPrompt() {
        FlexDataNode dataNode = getDataNode();
        DelegateSetting.Companion.getClass();
        return (String) dataNode.get(DelegateSetting.Companion.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.DelegateSetting
    public boolean getShowPanel() {
        FlexDataNode dataNode = getDataNode();
        DelegateSetting.Companion.getClass();
        return ((Boolean) dataNode.get(DelegateSetting.Companion.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.DelegateSetting
    public Integer getStatus() {
        FlexDataNode dataNode = getDataNode();
        DelegateSetting.Companion.getClass();
        return (Integer) dataNode.get(DelegateSetting.Companion.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.DelegateSetting
    public void setPrompt(String str) {
        FlexDataNode dataNode = getDataNode();
        DelegateSetting.Companion.getClass();
        dataNode.set(DelegateSetting.Companion.LJ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.DelegateSetting
    public void setStatus(Integer num) {
        FlexDataNode dataNode = getDataNode();
        DelegateSetting.Companion.getClass();
        dataNode.set(DelegateSetting.Companion.LJFF, num);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.DelegateSetting
    public void setEnableDelegate(boolean z) {
        FlexDataNode dataNode = getDataNode();
        DelegateSetting.Companion.getClass();
        dataNode.set(DelegateSetting.Companion.LIZJ, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.DelegateSetting
    public void setShowPanel(boolean z) {
        FlexDataNode dataNode = getDataNode();
        DelegateSetting.Companion.getClass();
        dataNode.set(DelegateSetting.Companion.LIZIZ, Boolean.valueOf(z));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DelegateSettingFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        DelegateSetting.Companion.getClass();
        this.tagImageUrlDelegate = new NullableCachedModelProperty<>(getDataNode(), DelegateSetting.Companion.LIZLLL, null);
        getDataNode().initWith(reader, DelegateSetting.Companion.LJI);
    }
}
