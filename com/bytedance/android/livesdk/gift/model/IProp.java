package com.bytedance.android.livesdk.gift.model;

import X.C1648250ssu;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IProp extends FlexModel<IProp> {
    public static final C1648250ssu Companion = new Object() { // from class: X.0ssu
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IBannerInRoom getBanner();

    int getCount();

    String getDescription();

    long getDiamond();

    IImageModel getDiamondLabel();

    String getExpiredException();

    IGift getGift();

    IImageModel getIcon();

    long getId();

    IImageModel getLabelIcon();

    String getManual();

    String getName();

    long getNextExpire();

    long getNowTimeDiff();

    long getPrimaryEffectId();

    long getPropDefSubType();

    String getPropDescription();

    long getPropType();

    boolean getReddotTip();

    String getRefId();

    String getSchemeUrl();

    boolean getSetGray();

    long isAwemeFreeGift();

    boolean isDisplayedOnPanel();

    void setCount(int i);

    void setExpiredException(String str);

    void setNowTimeDiff(long j);

    void setPropDescription(String str);

    void setRefId(String str);

    void setSetGray(boolean z);
}
