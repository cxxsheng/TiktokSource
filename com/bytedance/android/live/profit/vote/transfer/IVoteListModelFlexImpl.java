package com.bytedance.android.live.profit.vote.transfer;

import X.C07WH;
import com.bytedance.android.live.profit.vote.model.IVoteModel;
import com.bytedance.android.live.profit.vote.transfer.IVoteListModel;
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
/* loaded from: classes27.dex */
public class IVoteListModelFlexImpl extends FlexModelBase<IVoteListModel> implements IVoteListModel, C07WH {
    public long mVoteType;
    public List<? extends IVoteModel> mVotes;

    public IVoteListModelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IVoteListModel.class));
    }

    @Override // com.bytedance.android.live.profit.vote.transfer.IVoteListModel
    public long getMVoteType() {
        FlexDataNode dataNode = getDataNode();
        IVoteListModel.Companion.getClass();
        return ((Long) dataNode.get(IVoteListModel.Companion.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vote.transfer.IVoteListModel
    public List<IVoteModel> getMVotes() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IVoteListModel.Companion.getClass();
        return (List) dataNode.get(IVoteListModel.Companion.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IVoteListModelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IVoteListModel.Companion.getClass();
        dataNode.initWith(reader, IVoteListModel.Companion.LIZLLL);
    }

    @Override // com.bytedance.android.live.profit.vote.transfer.IVoteListModel
    public void setMVoteType(long j) {
        FlexDataNode dataNode = getDataNode();
        IVoteListModel.Companion.getClass();
        dataNode.set(IVoteListModel.Companion.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.profit.vote.transfer.IVoteListModel
    public void setMVotes(List<? extends IVoteModel> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IVoteListModel.Companion.getClass();
        dataNode.set(IVoteListModel.Companion.LIZIZ, value);
    }
}
