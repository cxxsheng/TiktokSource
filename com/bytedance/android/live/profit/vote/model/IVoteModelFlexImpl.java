package com.bytedance.android.live.profit.vote.model;

import X.C07WH;
import com.bytedance.android.live.profit.vote.IGiftVoteResult;
import com.bytedance.android.live.profit.vote.model.IVoteModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IVoteModelFlexImpl extends FlexModelBase<IVoteModel> implements IVoteModel, C07WH {
    public long currentTime;
    public long finishTime;
    public long status;
    public long userCount;
    public String voteId;
    public List<? extends IGiftVoteResult> voteItems;
    public long voteType;

    public IVoteModelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IVoteModel.class));
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public long getCurrentTime() {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        return ((Long) dataNode.get(IVoteModel.Companion.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public long getFinishTime() {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        return ((Long) dataNode.get(IVoteModel.Companion.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public long getStatus() {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        return ((Long) dataNode.get(IVoteModel.Companion.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public long getUserCount() {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        return ((Long) dataNode.get(IVoteModel.Companion.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public String getVoteId() {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        return (String) dataNode.get(IVoteModel.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public List<IGiftVoteResult> getVoteItems() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        return (List) dataNode.get(IVoteModel.Companion.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public long getVoteType() {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        return ((Long) dataNode.get(IVoteModel.Companion.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public void setVoteId(String str) {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        dataNode.set(IVoteModel.Companion.LIZIZ, str);
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public void setVoteItems(List<? extends IGiftVoteResult> list) {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        dataNode.set(IVoteModel.Companion.LIZJ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IVoteModelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        dataNode.initWith(reader, IVoteModel.Companion.LJIIIIZZ);
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public void setCurrentTime(long j) {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        dataNode.set(IVoteModel.Companion.LJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public void setFinishTime(long j) {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        dataNode.set(IVoteModel.Companion.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public void setStatus(long j) {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        dataNode.set(IVoteModel.Companion.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public void setUserCount(long j) {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        dataNode.set(IVoteModel.Companion.LJII, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.profit.vote.model.IVoteModel
    public void setVoteType(long j) {
        FlexDataNode dataNode = getDataNode();
        IVoteModel.Companion.getClass();
        dataNode.set(IVoteModel.Companion.LJI, Long.valueOf(j));
    }
}
