package com.bytedance.android.livesdk.link.model;

import X.C2584809xr;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizInviteMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicBizInviteMessage extends InterfaceC21248217yn<ILinkMicBizInviteMessageBridge>, ILinkMicBizInviteMessageBridge {
    public static final C2584809xr Companion = C2584809xr.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizInviteMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizInviteMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Integer getBizType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizInviteMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getInviteName();

    String getInviteSubTitle();

    String getInviteTitle();

    int getInviteType();

    long getInviteUid();

    IAnchorLinkUser getInviteUser();

    ILinkMicBizExtra getLinkMicBizExtra();

    List<IBattleRivalTag> getTags();

    long getWaitSec();

    void setBizType(Integer num);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizInviteMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setInviteName(String str);

    void setInviteSubTitle(String str);

    void setInviteTitle(String str);

    void setInviteType(int i);

    void setInviteUid(long j);

    void setLinkMicBizExtra(ILinkMicBizExtra iLinkMicBizExtra);

    void setWaitSec(long j);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BizInviteType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BizInviteType[] $VALUES;
        public static final BizInviteType BizInviteDefault;
        public static final BizInviteType BizInviteReStart;
        public static final BizInviteType BizInviteStart;
        public final int type;

        public static EnumEntries<BizInviteType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static BizInviteType[] values() {
            return (BizInviteType[]) $VALUES.clone();
        }

        static {
            BizInviteType bizInviteType = new BizInviteType("BizInviteDefault", 0, 0);
            BizInviteDefault = bizInviteType;
            BizInviteType bizInviteType2 = new BizInviteType("BizInviteStart", 1, 1);
            BizInviteStart = bizInviteType2;
            BizInviteType bizInviteType3 = new BizInviteType("BizInviteReStart", 2, 2);
            BizInviteReStart = bizInviteType3;
            BizInviteType[] bizInviteTypeArr = {bizInviteType, bizInviteType2, bizInviteType3};
            $VALUES = bizInviteTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bizInviteTypeArr);
        }

        public static BizInviteType valueOf(String str) {
            return (BizInviteType) Enum.valueOf(BizInviteType.class, str);
        }

        public BizInviteType(String str, int i, int i2) {
            this.type = i2;
        }
    }
}
