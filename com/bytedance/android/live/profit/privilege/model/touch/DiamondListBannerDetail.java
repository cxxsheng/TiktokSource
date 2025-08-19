package com.bytedance.android.live.profit.privilege.model.touch;

import X.C21207917sI;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface DiamondListBannerDetail extends FlexModel<DiamondListBannerDetail> {
    public static final C21207917sI Companion = C21207917sI.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBgImg();

    List<RichText> getDeputyText();

    List<RichText> getMainText();

    TouchButton getMainTextButton();

    ProgressBar getProgressBar();

    List<RichText> getUpperRightText();

    void setBgImg(IImageModel iImageModel);

    void setDeputyText(List<? extends RichText> list);

    void setMainText(List<? extends RichText> list);

    void setMainTextButton(TouchButton touchButton);

    void setProgressBar(ProgressBar progressBar);

    void setUpperRightText(List<? extends RichText> list);
}
