package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C21207917sI;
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
public class DiamondListBannerDetailFlexImpl extends FlexModelBase<DiamondListBannerDetail> implements DiamondListBannerDetail, C07WH {
    public IImageModel bgImg;
    public NullableCachedModelProperty<IImageModel> bgImgDelegate;
    public List<? extends RichText> deputyText;
    public List<? extends RichText> mainText;
    public TouchButton mainTextButton;
    public NullableCachedModelProperty<TouchButton> mainTextButtonDelegate;
    public ProgressBar progressBar;
    public NullableCachedModelProperty<ProgressBar> progressBarDelegate;
    public List<? extends RichText> upperRightText;

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public IImageModel getBgImg() {
        return this.bgImgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public TouchButton getMainTextButton() {
        return this.mainTextButtonDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public ProgressBar getProgressBar() {
        return this.progressBarDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public void setBgImg(IImageModel iImageModel) {
        this.bgImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public void setMainTextButton(TouchButton touchButton) {
        this.mainTextButtonDelegate.setValue(touchButton);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public void setProgressBar(ProgressBar progressBar) {
        this.progressBarDelegate.setValue(progressBar);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public List<RichText> getDeputyText() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        DiamondListBannerDetail.Companion.getClass();
        return (List) dataNode.get(C21207917sI.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public List<RichText> getMainText() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        DiamondListBannerDetail.Companion.getClass();
        return (List) dataNode.get(C21207917sI.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public List<RichText> getUpperRightText() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        DiamondListBannerDetail.Companion.getClass();
        return (List) dataNode.get(C21207917sI.LJI, arrayList);
    }

    public DiamondListBannerDetailFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DiamondListBannerDetail.class));
        DiamondListBannerDetail.Companion.getClass();
        this.mainTextButtonDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207917sI.LIZJ, null);
        this.bgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207917sI.LJ, null);
        this.progressBarDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207917sI.LJFF, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public void setDeputyText(List<? extends RichText> list) {
        FlexDataNode dataNode = getDataNode();
        DiamondListBannerDetail.Companion.getClass();
        dataNode.set(C21207917sI.LIZLLL, list);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public void setMainText(List<? extends RichText> list) {
        FlexDataNode dataNode = getDataNode();
        DiamondListBannerDetail.Companion.getClass();
        dataNode.set(C21207917sI.LIZIZ, list);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetail
    public void setUpperRightText(List<? extends RichText> list) {
        FlexDataNode dataNode = getDataNode();
        DiamondListBannerDetail.Companion.getClass();
        dataNode.set(C21207917sI.LJI, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiamondListBannerDetailFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        DiamondListBannerDetail.Companion.getClass();
        this.mainTextButtonDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207917sI.LIZJ, null);
        this.bgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207917sI.LJ, null);
        this.progressBarDelegate = new NullableCachedModelProperty<>(getDataNode(), C21207917sI.LJFF, null);
        getDataNode().initWith(reader, C21207917sI.LJII);
    }
}
