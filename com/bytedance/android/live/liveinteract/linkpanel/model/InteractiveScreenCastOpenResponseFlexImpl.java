package com.bytedance.android.live.liveinteract.linkpanel.model;

import X.C07WH;
import com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo;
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
public class InteractiveScreenCastOpenResponseFlexImpl extends FlexModelBase<InteractiveScreenCastOpenResponse> implements InteractiveScreenCastOpenResponse, C07WH {
    public ILinkScreenCastInfo castInfo;
    public NullableCachedModelProperty<ILinkScreenCastInfo> castInfoDelegate;
    public String liveCoreExtInfo;
    public String rtcExtInfo;
    public long targetUiLayout;

    @Override // com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse
    public ILinkScreenCastInfo getCastInfo() {
        return this.castInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse
    public void setCastInfo(ILinkScreenCastInfo iLinkScreenCastInfo) {
        this.castInfoDelegate.setValue(iLinkScreenCastInfo);
    }

    public InteractiveScreenCastOpenResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(InteractiveScreenCastOpenResponse.class));
        InteractiveScreenCastOpenResponse.Companion.getClass();
        this.castInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), InteractiveScreenCastOpenResponse.Companion.LJ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse
    public String getLiveCoreExtInfo() {
        FlexDataNode dataNode = getDataNode();
        InteractiveScreenCastOpenResponse.Companion.getClass();
        return (String) dataNode.get(InteractiveScreenCastOpenResponse.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse
    public String getRtcExtInfo() {
        FlexDataNode dataNode = getDataNode();
        InteractiveScreenCastOpenResponse.Companion.getClass();
        return (String) dataNode.get(InteractiveScreenCastOpenResponse.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse
    public long getTargetUiLayout() {
        FlexDataNode dataNode = getDataNode();
        InteractiveScreenCastOpenResponse.Companion.getClass();
        return ((Long) dataNode.get(InteractiveScreenCastOpenResponse.Companion.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse
    public void setLiveCoreExtInfo(String str) {
        FlexDataNode dataNode = getDataNode();
        InteractiveScreenCastOpenResponse.Companion.getClass();
        dataNode.set(InteractiveScreenCastOpenResponse.Companion.LIZJ, str);
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse
    public void setRtcExtInfo(String str) {
        FlexDataNode dataNode = getDataNode();
        InteractiveScreenCastOpenResponse.Companion.getClass();
        dataNode.set(InteractiveScreenCastOpenResponse.Companion.LIZIZ, str);
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse
    public void setTargetUiLayout(long j) {
        FlexDataNode dataNode = getDataNode();
        InteractiveScreenCastOpenResponse.Companion.getClass();
        dataNode.set(InteractiveScreenCastOpenResponse.Companion.LIZLLL, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractiveScreenCastOpenResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        InteractiveScreenCastOpenResponse.Companion.getClass();
        this.castInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), InteractiveScreenCastOpenResponse.Companion.LJ, null);
        getDataNode().initWith(reader, InteractiveScreenCastOpenResponse.Companion.LJFF);
    }
}
