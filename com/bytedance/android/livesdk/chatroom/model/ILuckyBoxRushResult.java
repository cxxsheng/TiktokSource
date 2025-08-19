package com.bytedance.android.livesdk.chatroom.model;

import X.C17V5;
import X.C17V6;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILuckyBoxRushResult extends FlexModel<ILuckyBoxRushResult> {
    public static final C17V5 Companion = C17V5.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface GiftGuide extends FlexModel<GiftGuide> {
        public static final C17V6 Companion = C17V6.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        IImageModel getCoinAnimation();

        long getGiftCount();

        long getGiftId();

        IImageModel getGiftImage();

        String getGiftName();

        long getPropId();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getBoxType();

    long getCashCount();

    long getDiamondCount();

    boolean getExpired();

    GiftGuide getGiftGuide();

    long getGiftId();

    String getGiftName();

    IImageModel getImage();

    boolean getSucceed();

    String getText();

    void setBoxType(int i);

    void setCashCount(long j);

    void setDiamondCount(long j);

    void setGiftGuide(GiftGuide giftGuide);

    void setGiftId(long j);

    void setGiftName(String str);

    void setImage(IImageModel iImageModel);

    void setText(String str);
}
