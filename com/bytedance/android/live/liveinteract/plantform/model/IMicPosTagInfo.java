package com.bytedance.android.live.liveinteract.plantform.model;

import X.C300360BjD;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.io.Serializable;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IMicPosTagInfo extends Serializable, FlexModel<IMicPosTagInfo> {
    public static final C300360BjD Companion = new Object() { // from class: X.0BjD
    };
    public static final long serialVersionUID = 0;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBgColor();

    IImageModel getBgColorImg();

    boolean getOpenTagDescPage();

    String getPositionTagName();

    String getSchema();

    long getTagType();

    long getTagTypeId();

    String getTextColor();

    void setBgColor(String str);

    void setBgColorImg(IImageModel iImageModel);

    void setOpenTagDescPage(boolean z);

    void setPositionTagName(String str);

    void setSchema(String str);

    void setTagType(long j);

    void setTagTypeId(long j);

    void setTextColor(String str);
}
