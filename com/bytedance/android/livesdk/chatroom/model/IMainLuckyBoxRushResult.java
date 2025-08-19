package com.bytedance.android.livesdk.chatroom.model;

import X.C17U0;
import X.C17U1;
import X.C21076817Tf;
import X.C21078817Tz;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IMainLuckyBoxRushResult extends InterfaceC21248217yn<ILuckyBoxRushResult>, ILuckyBoxRushResult {
    public static final C21076817Tf Companion = C21076817Tf.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface CaijingVoucher extends FlexModel<CaijingVoucher> {
        public static final C17U0 Companion = C17U0.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getActivityId();

        List<VoucherGroup> getVoucherList();

        String getVoucherName();

        void setActivityId(String str);

        void setVoucherList(List<? extends VoucherGroup> list);

        void setVoucherName(String str);
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface ExpandAward extends FlexModel<ExpandAward> {
        public static final C21078817Tz Companion = C21078817Tz.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        CaijingVoucher getCaijingVoucher();

        void setCaijingVoucher(CaijingVoucher caijingVoucher);
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface VoucherGroup extends FlexModel<VoucherGroup> {
        public static final C17U1 Companion = C17U1.LIZ;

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

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getDressId();

    ExpandAward getExpandAward();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();
}
