package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C21206917s8;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftPanelEntranceDetailFlexImpl extends FlexModelBase<GiftPanelEntranceDetail> implements GiftPanelEntranceDetail, C07WH {
    public List<? extends RichText> awardTips;
    public IImageModel bubbleBackgroundImg;
    public NullableCachedModelProperty<IImageModel> bubbleBackgroundImgDelegate;
    public List<? extends RichText> bubbleText;
    public String bubbleUrl;
    public DynamicInfo dynamicInfo;
    public NullableCachedModelProperty<DynamicInfo> dynamicInfoDelegate;
    public Map<String, String> extra;
    public LightInfo lightInfo;
    public NullableCachedModelProperty<LightInfo> lightInfoDelegate;
    public List<? extends RichText> panelDetail;
    public String panelUrl;

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public IImageModel getBubbleBackgroundImg() {
        return this.bubbleBackgroundImgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public DynamicInfo getDynamicInfo() {
        return this.dynamicInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public LightInfo getLightInfo() {
        return this.lightInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public void setBubbleBackgroundImg(IImageModel iImageModel) {
        this.bubbleBackgroundImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public void setDynamicInfo(DynamicInfo dynamicInfo) {
        this.dynamicInfoDelegate.setValue(dynamicInfo);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public void setLightInfo(LightInfo lightInfo) {
        this.lightInfoDelegate.setValue(lightInfo);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public List<RichText> getAwardTips() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        return (List) dataNode.get(C21206917s8.LJI, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public List<RichText> getBubbleText() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        return (List) dataNode.get(C21206917s8.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public String getBubbleUrl() {
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        return (String) dataNode.get(C21206917s8.LJFF, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public Map<String, String> getExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        return (Map) dataNode.get(C21206917s8.LJIIIZ, linkedHashMap);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public List<RichText> getPanelDetail() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        return (List) dataNode.get(C21206917s8.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public String getPanelUrl() {
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        return (String) dataNode.get(C21206917s8.LIZJ, null);
    }

    public GiftPanelEntranceDetailFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GiftPanelEntranceDetail.class));
        GiftPanelEntranceDetail.Companion.getClass();
        this.bubbleBackgroundImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206917s8.LJ, null);
        this.lightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206917s8.LJII, null);
        this.dynamicInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206917s8.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public void setAwardTips(List<? extends RichText> list) {
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        dataNode.set(C21206917s8.LJI, list);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public void setBubbleText(List<? extends RichText> list) {
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        dataNode.set(C21206917s8.LIZLLL, list);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public void setBubbleUrl(String str) {
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        dataNode.set(C21206917s8.LJFF, str);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public void setExtra(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        dataNode.set(C21206917s8.LJIIIZ, map);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public void setPanelDetail(List<? extends RichText> list) {
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        dataNode.set(C21206917s8.LIZIZ, list);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail
    public void setPanelUrl(String str) {
        FlexDataNode dataNode = getDataNode();
        GiftPanelEntranceDetail.Companion.getClass();
        dataNode.set(C21206917s8.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftPanelEntranceDetailFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        GiftPanelEntranceDetail.Companion.getClass();
        this.bubbleBackgroundImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206917s8.LJ, null);
        this.lightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206917s8.LJII, null);
        this.dynamicInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21206917s8.LJIIIIZZ, null);
        getDataNode().initWith(reader, C21206917s8.LJIIJ);
    }
}
