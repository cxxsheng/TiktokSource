package com.bytedance.android.live.profit.privilege.model.touch;

import X.C21208017sJ;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface TouchButton extends FlexModel<TouchButton> {
    public static final C21208017sJ Companion = C21208017sJ.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBgImg();

    Long getButtonType();

    String getJumpUrl();

    List<RichText> getText();

    void setBgImg(IImageModel iImageModel);

    void setButtonType(Long l);

    void setJumpUrl(String str);

    void setText(List<? extends RichText> list);
}
