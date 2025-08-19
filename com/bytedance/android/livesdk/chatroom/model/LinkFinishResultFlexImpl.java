package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C0A5J;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LinkFinishResultFlexImpl extends FlexModelBase<LinkFinishResult> implements LinkFinishResult, C07WH {
    public long totalApplyNum;
    public long totalLinkedNum;

    public LinkFinishResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkFinishResult.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkFinishResult
    public long getTotalApplyNum() {
        FlexDataNode dataNode = getDataNode();
        LinkFinishResult.Companion.getClass();
        return ((Long) dataNode.get(C0A5J.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkFinishResult
    public long getTotalLinkedNum() {
        FlexDataNode dataNode = getDataNode();
        LinkFinishResult.Companion.getClass();
        return ((Long) dataNode.get(C0A5J.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkFinishResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        LinkFinishResult.Companion.getClass();
        dataNode.initWith(reader, C0A5J.LIZLLL);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkFinishResult
    public void setTotalApplyNum(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkFinishResult.Companion.getClass();
        dataNode.set(C0A5J.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkFinishResult
    public void setTotalLinkedNum(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkFinishResult.Companion.getClass();
        dataNode.set(C0A5J.LIZJ, Long.valueOf(j));
    }
}
