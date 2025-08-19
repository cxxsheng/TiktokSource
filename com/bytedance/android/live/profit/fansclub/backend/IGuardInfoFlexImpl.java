package com.bytedance.android.live.profit.fansclub.backend;

import X.C07WH;
import X.C17XU;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IGuardInfoFlexImpl extends FlexModelBase<IGuardInfo> implements IGuardInfo, C07WH {
    public final long activeGuardDay;
    public final long expireTime;
    public final int guardStatus;
    public final long totalGuardDay;

    public IGuardInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGuardInfo.class));
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGuardInfo
    public long getActiveGuardDay() {
        FlexDataNode dataNode = getDataNode();
        IGuardInfo.Companion.getClass();
        return ((Long) dataNode.get(C17XU.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGuardInfo
    public long getExpireTime() {
        FlexDataNode dataNode = getDataNode();
        IGuardInfo.Companion.getClass();
        return ((Long) dataNode.get(C17XU.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGuardInfo
    public int getGuardStatus() {
        FlexDataNode dataNode = getDataNode();
        IGuardInfo.Companion.getClass();
        return ((Integer) dataNode.get(C17XU.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGuardInfo
    public long getTotalGuardDay() {
        FlexDataNode dataNode = getDataNode();
        IGuardInfo.Companion.getClass();
        return ((Long) dataNode.get(C17XU.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGuardInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGuardInfo.Companion.getClass();
        dataNode.initWith(reader, C17XU.LJFF);
    }
}
