package com.bytedance.android.live.profit.privilege.model.touch;

import X.C1636000sZ9;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface RichText extends FlexModel<RichText> {
    public static final C1636000sZ9 Companion = C1636000sZ9.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getFontColor();

    Long getFontSize();

    IImageModel getImg();

    int getRichTextType();

    String getText();

    Long getWeight();

    void setFontColor(String str);

    void setFontSize(Long l);

    void setImg(IImageModel iImageModel);

    void setRichTextType(int i);

    void setText(String str);

    void setWeight(Long l);
}
