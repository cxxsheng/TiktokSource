package com.bytedance.android.live.profit.vote;

import X.C07WH;
import X.C0APO;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IGiftVoteResultFlexImpl extends FlexModelBase<IGiftVoteResult> implements IGiftVoteResult, C07WH {
    public final long count;
    public final String countStr;
    public final long diamondCount;
    public final long giftId;
    public final String giftName;
    public final long giftType;
    public final IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;
    public final String text;

    @Override // com.bytedance.android.live.profit.vote.IGiftVoteResult
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    public IGiftVoteResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftVoteResult.class));
        IGiftVoteResult.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0APO.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.vote.IGiftVoteResult
    public long getCount() {
        FlexDataNode dataNode = getDataNode();
        IGiftVoteResult.Companion.getClass();
        return ((Long) dataNode.get(C0APO.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vote.IGiftVoteResult
    public String getCountStr() {
        FlexDataNode dataNode = getDataNode();
        IGiftVoteResult.Companion.getClass();
        return (String) dataNode.get(C0APO.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.live.profit.vote.IGiftVoteResult
    public long getDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        IGiftVoteResult.Companion.getClass();
        return ((Long) dataNode.get(C0APO.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vote.IGiftVoteResult
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        IGiftVoteResult.Companion.getClass();
        return ((Long) dataNode.get(C0APO.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vote.IGiftVoteResult
    public String getGiftName() {
        FlexDataNode dataNode = getDataNode();
        IGiftVoteResult.Companion.getClass();
        return (String) dataNode.get(C0APO.LJFF, "");
    }

    @Override // com.bytedance.android.live.profit.vote.IGiftVoteResult
    public long getGiftType() {
        FlexDataNode dataNode = getDataNode();
        IGiftVoteResult.Companion.getClass();
        return ((Long) dataNode.get(C0APO.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vote.IGiftVoteResult
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IGiftVoteResult.Companion.getClass();
        return (String) dataNode.get(C0APO.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftVoteResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftVoteResult.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0APO.LIZLLL, null);
        getDataNode().initWith(reader, C0APO.LJIIIZ);
    }
}
