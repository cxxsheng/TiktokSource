package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ADA;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBreakthroughInfoFlexImpl extends FlexModelBase<IBreakthroughInfo> implements IBreakthroughInfo, C07WH {
    public final String mvpAnchorId;
    public final long stage;
    public final int state;
    public final long totalScore;

    public IBreakthroughInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBreakthroughInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBreakthroughInfo
    public String getMvpAnchorId() {
        FlexDataNode dataNode = getDataNode();
        IBreakthroughInfo.Companion.getClass();
        Long l = (Long) dataNode.get(C0ADA.LJ, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBreakthroughInfo
    public long getStage() {
        FlexDataNode dataNode = getDataNode();
        IBreakthroughInfo.Companion.getClass();
        return ((Long) dataNode.get(C0ADA.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBreakthroughInfo
    public int getState() {
        FlexDataNode dataNode = getDataNode();
        IBreakthroughInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0ADA.LIZJ, -1)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBreakthroughInfo
    public long getTotalScore() {
        FlexDataNode dataNode = getDataNode();
        IBreakthroughInfo.Companion.getClass();
        return ((Long) dataNode.get(C0ADA.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBreakthroughInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBreakthroughInfo.Companion.getClass();
        dataNode.initWith(reader, C0ADA.LJFF);
    }
}
