package com.bytedance.android.livesdk.gift.model;

import X.C0AK2;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IRichText extends FlexModel<IRichText> {
    public static final C0AK2 Companion = C0AK2.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getFontColor();

    long getFontSize();

    IImageModel getImg();

    String getText();

    int getType();

    long getWeight();

    void setFontColor(String str);

    void setFontSize(long j);

    void setImg(IImageModel iImageModel);

    void setText(String str);

    void setType(int i);

    void setWeight(long j);
}
