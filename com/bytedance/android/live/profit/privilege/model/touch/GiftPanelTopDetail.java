package com.bytedance.android.live.profit.privilege.model.touch;

import X.C21207817sH;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface GiftPanelTopDetail extends FlexModel<GiftPanelTopDetail> {
    public static final C21207817sH Companion = C21207817sH.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBgImg();

    TouchButton getButton();

    List<RichText> getDeputyText();

    IImageModel getIcon();

    List<RichText> getMainText();

    String getMainTextBgAttr();

    ProgressBar getProgressBar();

    void setBgImg(IImageModel iImageModel);

    void setButton(TouchButton touchButton);

    void setDeputyText(List<? extends RichText> list);

    void setIcon(IImageModel iImageModel);

    void setMainText(List<? extends RichText> list);

    void setMainTextBgAttr(String str);

    void setProgressBar(ProgressBar progressBar);
}
