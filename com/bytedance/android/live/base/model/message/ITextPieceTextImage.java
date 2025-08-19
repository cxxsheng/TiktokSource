package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;

/* loaded from: classes27.dex */
public interface ITextPieceTextImage extends ITextPieceImage {
    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.base.model.message.ITextPieceImage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getTextColor();

    String getTextContent();

    float getTextSizeRate();

    int getTextType();

    void setTextColor(int i);

    void setTextContent(String str);

    void setTextSizeRate(float f);

    void setTextType(int i);
}
