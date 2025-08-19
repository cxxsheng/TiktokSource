package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AE2;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IVoteSettingFlexImpl extends FlexModelBase<IVoteSetting> implements IVoteSetting, C07WH {
    public long durationTime;
    public String voteDes;
    public long voteType;

    public IVoteSettingFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IVoteSetting.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IVoteSetting
    public long getDurationTime() {
        FlexDataNode dataNode = getDataNode();
        IVoteSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AE2.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IVoteSetting
    public String getVoteDes() {
        FlexDataNode dataNode = getDataNode();
        IVoteSetting.Companion.getClass();
        return (String) dataNode.get(C0AE2.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IVoteSetting
    public long getVoteType() {
        FlexDataNode dataNode = getDataNode();
        IVoteSetting.Companion.getClass();
        return ((Long) dataNode.get(C0AE2.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IVoteSettingFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IVoteSetting.Companion.getClass();
        dataNode.initWith(reader, C0AE2.LJ);
    }

    @Override // com.bytedance.android.livesdk.link.model.IVoteSetting
    public void setDurationTime(long j) {
        FlexDataNode dataNode = getDataNode();
        IVoteSetting.Companion.getClass();
        dataNode.set(C0AE2.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IVoteSetting
    public void setVoteDes(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IVoteSetting.Companion.getClass();
        dataNode.set(C0AE2.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IVoteSetting
    public void setVoteType(long j) {
        FlexDataNode dataNode = getDataNode();
        IVoteSetting.Companion.getClass();
        dataNode.set(C0AE2.LIZIZ, Long.valueOf(j));
    }
}
