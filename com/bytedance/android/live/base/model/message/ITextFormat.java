package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public interface ITextFormat extends FlexModel<ITextFormat> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean enableColorMapping();

    String getColor();

    int getFontSize();

    /* synthetic */ boolean getIgnoreColorMapping();

    /* synthetic */ boolean getItalic();

    /* synthetic */ boolean getUseHeighLight();

    /* synthetic */ boolean getUseRemoteColor();

    int getWeight();

    boolean isItalic();

    boolean isUseHeighLight();

    boolean isUseRemoteColor();

    void setColor(String str);

    void setFontSize(int i);

    void setUseRemoteColor(boolean z);

    void setWeight(int i);
}
