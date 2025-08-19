package com.bytedance.android.live.profit.lottery;

import X.C07WH;
import X.C21238717xG;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILotteryInfoFlexImpl extends FlexModelBase<ILotteryInfo> implements ILotteryInfo, C07WH {
    public final long anchorId;
    public final String anchorOpenId;
    public final long candidateNum;
    public final List<ILotteryCondition> conditions;
    public final long countDown;
    public final long currentTime;
    public final long drawTime;
    public final String extra;
    public final int index;
    public final String launchTaskId;
    public final long lotteryId;
    public final String lotteryIdStr;
    public final long luckyCount;
    public final List<ILotteryLuckyUser> luckyUsers;
    public final int ownerType;
    public final long ownerUserId;
    public final String ownerUserOpenId;
    public final long prizeCount;
    public final ILotteryPrize prizeInfo;
    public NullableCachedModelProperty<ILotteryPrize> prizeInfoDelegate;
    public final long realDrawTime;
    public final long realLuckyCount;
    public final long roomId;
    public final String roomIdStr;
    public final String secAnchorId;
    public final String secOwnerUserId;
    public final String serverBizData;
    public final long startTime;
    public final int status;
    public final long totalGrantCount;
    public final String uiConfig;
    public final boolean useNewDrawInteraction;
    public final long withdrawCount;

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public ILotteryPrize getPrizeInfo() {
        return this.prizeInfoDelegate.getValue();
    }

    public ILotteryInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILotteryInfo.class));
        ILotteryInfo.Companion.getClass();
        this.prizeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21238717xG.LJFF, null);
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getAnchorId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public String getAnchorOpenId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (String) dataNode.get(C21238717xG.LJIJJLI, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getCandidateNum() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJIIZILJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public List<ILotteryCondition> getConditions() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (List) dataNode.get(C21238717xG.LJIL, arrayList);
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getCountDown() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJIIIIZZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getCurrentTime() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJIILLIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getDrawTime() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public String getExtra() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (String) dataNode.get(C21238717xG.LJIIJJI, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public int getIndex() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Integer) dataNode.get(C21238717xG.LJJIIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public String getLaunchTaskId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (String) dataNode.get(C21238717xG.LJJIIJZLJL, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getLotteryId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public String getLotteryIdStr() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (String) dataNode.get(C21238717xG.LJIJ, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getLuckyCount() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public List<ILotteryLuckyUser> getLuckyUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (List) dataNode.get(C21238717xG.LJJIFFI, arrayList);
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public int getOwnerType() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Integer) dataNode.get(C21238717xG.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getOwnerUserId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public String getOwnerUserOpenId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (String) dataNode.get(C21238717xG.LJIJJ, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getPrizeCount() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getRealDrawTime() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJIILL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getRealLuckyCount() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getRoomId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public String getRoomIdStr() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (String) dataNode.get(C21238717xG.LJIJI, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public String getSecAnchorId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (String) dataNode.get(C21238717xG.LJJII, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public String getSecOwnerUserId() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (String) dataNode.get(C21238717xG.LJJIII, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public String getServerBizData() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (String) dataNode.get(C21238717xG.LJJIIZI, null);
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getStartTime() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public int getStatus() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Integer) dataNode.get(C21238717xG.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getTotalGrantCount() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJIILIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public String getUiConfig() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return (String) dataNode.get(C21238717xG.LJJIJ, null);
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public boolean getUseNewDrawInteraction() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C21238717xG.LJJIIJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ILotteryInfo
    public long getWithdrawCount() {
        FlexDataNode dataNode = getDataNode();
        ILotteryInfo.Companion.getClass();
        return ((Long) dataNode.get(C21238717xG.LJIILJJIL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILotteryInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILotteryInfo.Companion.getClass();
        this.prizeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21238717xG.LJFF, null);
        getDataNode().initWith(reader, C21238717xG.LJJIJIIJI);
    }
}
