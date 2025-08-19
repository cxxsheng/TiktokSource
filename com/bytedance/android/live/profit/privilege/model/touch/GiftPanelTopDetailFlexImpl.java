package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C21207817sH;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftPanelTopDetailFlexImpl extends FlexModelBase<GiftPanelTopDetail> implements GiftPanelTopDetail, C07WH {
    public IImageModel bgImg;
    public NullableCachedModelProperty<IImageModel> bgImgDelegate;
    public TouchButton button;
    public NullableCachedModelProperty<TouchButton> buttonDelegate;
    public List<? extends RichText> deputyText;
    public IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;
    public List<? extends RichText> mainText;
    public String mainTextBgAttr;
    public ProgressBar progressBar;
    public NullableCachedModelProperty<ProgressBar> progressBarDelegate;

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public IImageModel getBgImg() {
        return this.bgImgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public TouchButton getButton() {
        return this.buttonDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public ProgressBar getProgressBar() {
        return this.progressBarDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public void setBgImg(IImageModel iImageModel) {
        this.bgImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public void setButton(TouchButton touchButton) {
        this.buttonDelegate.setValue(touchButton);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public void setIcon(IImageModel iImageModel) {
        this.iconDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public void setProgressBar(ProgressBar progressBar) {
        this.progressBarDelegate.setValue(progressBar);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public List<RichText> getDeputyText() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        GiftPanelTopDetail.Companion.getClass();
        return (List) dataNode.get(C21207817sH.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public List<RichText> getMainText() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        GiftPanelTopDetail.Companion.getClass();
        return (List) dataNode.get(C21207817sH.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public String getMainTextBgAttr() {
        FlexDataNode dataNode = getDataNode();
        GiftPanelTopDetail.Companion.getClass();
        return (String) dataNode.get(C21207817sH.LJII, null);
    }

    public GiftPanelTopDetailFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GiftPanelTopDetail.class));
        GiftPanelTopDetail.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207817sH.LIZIZ, null);
        this.progressBarDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207817sH.LJ, null);
        this.buttonDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207817sH.LJFF, null);
        this.bgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207817sH.LJI, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public void setDeputyText(List<? extends RichText> list) {
        FlexDataNode dataNode = getDataNode();
        GiftPanelTopDetail.Companion.getClass();
        dataNode.set(C21207817sH.LIZLLL, list);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public void setMainText(List<? extends RichText> list) {
        FlexDataNode dataNode = getDataNode();
        GiftPanelTopDetail.Companion.getClass();
        dataNode.set(C21207817sH.LIZJ, list);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail
    public void setMainTextBgAttr(String str) {
        FlexDataNode dataNode = getDataNode();
        GiftPanelTopDetail.Companion.getClass();
        dataNode.set(C21207817sH.LJII, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftPanelTopDetailFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        GiftPanelTopDetail.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207817sH.LIZIZ, null);
        this.progressBarDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207817sH.LJ, null);
        this.buttonDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207817sH.LJFF, null);
        this.bgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207817sH.LJI, null);
        getDataNode().initWith(reader, C21207817sH.LJIIIIZZ);
    }
}
