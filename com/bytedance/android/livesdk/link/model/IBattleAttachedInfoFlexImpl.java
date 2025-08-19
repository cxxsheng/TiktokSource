package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268230AWk;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleAttachedInfoFlexImpl extends FlexModelBase<IBattleAttachedInfo> implements IBattleAttachedInfo, C07WH {
    public String strategyLogId;
    public String traceID;

    public IBattleAttachedInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleAttachedInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAttachedInfo
    public String getStrategyLogId() {
        FlexDataNode dataNode = getDataNode();
        IBattleAttachedInfo.Companion.getClass();
        return (String) dataNode.get(C268230AWk.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAttachedInfo
    public String getTraceID() {
        FlexDataNode dataNode = getDataNode();
        IBattleAttachedInfo.Companion.getClass();
        return (String) dataNode.get(C268230AWk.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAttachedInfo
    public void setStrategyLogId(String str) {
        FlexDataNode dataNode = getDataNode();
        IBattleAttachedInfo.Companion.getClass();
        dataNode.set(C268230AWk.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAttachedInfo
    public void setTraceID(String str) {
        FlexDataNode dataNode = getDataNode();
        IBattleAttachedInfo.Companion.getClass();
        dataNode.set(C268230AWk.LIZIZ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleAttachedInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleAttachedInfo.Companion.getClass();
        dataNode.initWith(reader, C268230AWk.LIZLLL);
    }
}
