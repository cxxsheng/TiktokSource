package com.bytedance.android.live.profit.privilege.model.danmu;

import X.C1635970sZ6;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface ITabItem extends FlexModel<ITabItem> {
    public static final C1635970sZ6 Companion = C1635970sZ6.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getCommentToast();

    long getDiamondCount();

    IImageModel getEntranceImg();

    IImageModel getImg();

    IImageModel getImgV2();

    IImageModel getLandscapeImg();

    IImageModel getLandscapeImgV2();

    int getStatus();

    int getStyle();

    String getToast();

    void setCommentToast(String str);

    void setStatus(int i);

    void setStyle(int i);
}
