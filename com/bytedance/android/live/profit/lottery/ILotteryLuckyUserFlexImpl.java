package com.bytedance.android.live.profit.lottery;

import X.C07WH;
import X.C17WI;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILotteryLuckyUserFlexImpl extends FlexModelBase<ILotteryLuckyUser> implements ILotteryLuckyUser, C07WH {
    public final String avatarUrl;
    public final long expireTime;
    public final long grantCount;
    public final long lotteryId;
    public final long luckyId;
    public final String orderInfo;
    public final String prizeName;
    public final long prizeType;
    public final long roomId;
    public final String secUserId;
    public final boolean useNewAward;
    public final String userExtraInfo;
    public final long userId;
    public final String userName;
    public final String userOpenId;

    public ILotteryLuckyUserFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILotteryLuckyUser.class));
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public String getAvatarUrl() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return (String) dataNode.get(C17WI.LJFF, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public long getExpireTime() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return ((Long) dataNode.get(C17WI.LJIILJJIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public long getGrantCount() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return ((Long) dataNode.get(C17WI.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public long getLotteryId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return ((Long) dataNode.get(C17WI.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public long getLuckyId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return ((Long) dataNode.get(C17WI.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public String getOrderInfo() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return (String) dataNode.get(C17WI.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public String getPrizeName() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return (String) dataNode.get(C17WI.LJIILIIL, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public long getPrizeType() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return ((Long) dataNode.get(C17WI.LJIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public long getRoomId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return ((Long) dataNode.get(C17WI.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public String getSecUserId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return (String) dataNode.get(C17WI.LJIIJJI, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public boolean getUseNewAward() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return ((Boolean) dataNode.get(C17WI.LJIILL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public String getUserExtraInfo() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return (String) dataNode.get(C17WI.LJII, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public long getUserId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return ((Long) dataNode.get(C17WI.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public String getUserName() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return (String) dataNode.get(C17WI.LJ, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryLuckyUser
    public String getUserOpenId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        return (String) dataNode.get(C17WI.LJIIJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILotteryLuckyUserFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILotteryLuckyUser.Companion.getClass();
        dataNode.initWith(reader, C17WI.LJIILLIIL);
    }
}
