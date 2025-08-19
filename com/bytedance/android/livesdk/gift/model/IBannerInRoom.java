package com.bytedance.android.livesdk.gift.model;

import X.C1615480s23;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IBannerInRoom extends FlexModel<IBannerInRoom> {
    public static final C1615480s23 Companion = new Object() { // from class: X.0s23
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getActionType();

    String getExtra();

    int getFrameType();

    int getHeight();

    long getId();

    IImageModel getImage();

    int getPriority();

    String getSchemaUrl();

    String getText();

    String getTitle();

    List<String> getTrackingTypes();

    int getWidth();

    void setActionType(int i);

    void setHeight(int i);

    void setImage(IImageModel iImageModel);

    void setSchemaUrl(String str);

    void setText(String str);

    void setTrackingTypes(List<String> list);

    void setWidth(int i);
}
