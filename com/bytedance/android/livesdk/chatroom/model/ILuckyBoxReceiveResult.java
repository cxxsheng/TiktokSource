package com.bytedance.android.livesdk.chatroom.model;

import X.C17U9;
import X.C17UA;
import X.C17UB;
import X.C17UC;
import X.C17V0;
import X.C17V3;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILuckyBoxReceiveResult extends FlexModel<ILuckyBoxReceiveResult> {
    public static final C17U9 Companion = C17U9.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface GiftGuide extends FlexModel<GiftGuide> {
        public static final C17V3 Companion = C17V3.LIZ;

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

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface LuckyBoxCaijingVoucher extends FlexModel<LuckyBoxCaijingVoucher> {
        public static final C17UB Companion = C17UB.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getActivityId();

        List<LuckyBoxVoucherGroup> getVoucherList();

        String getVoucherName();

        void setActivityId(String str);

        void setVoucherList(List<? extends LuckyBoxVoucherGroup> list);

        void setVoucherName(String str);
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface LuckyBoxExpandAward extends FlexModel<LuckyBoxExpandAward> {
        public static final C17UA Companion = C17UA.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        LuckyBoxCaijingVoucher getCaijingVoucher();

        String getExtraAward();

        void setCaijingVoucher(LuckyBoxCaijingVoucher luckyBoxCaijingVoucher);

        void setExtraAward(String str);
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface LuckyBoxResult extends FlexModel<LuckyBoxResult> {
        public static final C17V0 Companion = C17V0.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getBizExtra();

        ILuckyBoxBonus getBonus();

        long getBoxId();

        String getBoxIdStr();

        int getBoxType();

        long getCashCount();

        long getDiamondCount();

        LuckyBoxExpandAward getExpandAward();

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

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface LuckyBoxVoucherGroup extends FlexModel<LuckyBoxVoucherGroup> {
        public static final C17UC Companion = C17UC.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        long getExpireTime();

        String getFaceValue();

        String getSubTitle();

        String getTitle();

        String getUnit();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<LuckyBoxResult> getReceiveInfo();
}
