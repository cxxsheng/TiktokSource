package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C264960AJv;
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
public class IGiftExposureAnimInfoFlexImpl extends FlexModelBase<IGiftExposureAnimInfo> implements IGiftExposureAnimInfo, C07WH {
    public IImageModel assetUrl;
    public NullableCachedModelProperty<IImageModel> assetUrlDelegate;
    public String frequencyKey;
    public int interval;
    public Long showTime;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo
    public IImageModel getAssetUrl() {
        return this.assetUrlDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo
    public void setAssetUrl(IImageModel iImageModel) {
        this.assetUrlDelegate.setValue(iImageModel);
    }

    public IGiftExposureAnimInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftExposureAnimInfo.class));
        IGiftExposureAnimInfo.Companion.getClass();
        this.assetUrlDelegate = new NullableCachedModelProperty<>(getDataNode(), C264960AJv.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo
    public String getFrequencyKey() {
        FlexDataNode dataNode = getDataNode();
        IGiftExposureAnimInfo.Companion.getClass();
        return (String) dataNode.get(C264960AJv.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo
    public int getInterval() {
        FlexDataNode dataNode = getDataNode();
        IGiftExposureAnimInfo.Companion.getClass();
        return ((Integer) dataNode.get(C264960AJv.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo
    public Long getShowTime() {
        FlexDataNode dataNode = getDataNode();
        IGiftExposureAnimInfo.Companion.getClass();
        return (Long) dataNode.get(C264960AJv.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo
    public void setFrequencyKey(String str) {
        FlexDataNode dataNode = getDataNode();
        IGiftExposureAnimInfo.Companion.getClass();
        dataNode.set(C264960AJv.LIZIZ, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo
    public void setShowTime(Long l) {
        FlexDataNode dataNode = getDataNode();
        IGiftExposureAnimInfo.Companion.getClass();
        dataNode.set(C264960AJv.LJ, l);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo
    public void setInterval(int i) {
        FlexDataNode dataNode = getDataNode();
        IGiftExposureAnimInfo.Companion.getClass();
        dataNode.set(C264960AJv.LIZLLL, Integer.valueOf(i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftExposureAnimInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftExposureAnimInfo.Companion.getClass();
        this.assetUrlDelegate = new NullableCachedModelProperty<>(getDataNode(), C264960AJv.LIZJ, null);
        getDataNode().initWith(reader, C264960AJv.LJFF);
    }
}
