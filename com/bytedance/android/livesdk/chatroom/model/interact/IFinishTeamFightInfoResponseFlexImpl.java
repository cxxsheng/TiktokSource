package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A9Z;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IFinishTeamFightInfoResponseFlexImpl extends FlexModelBase<IFinishTeamFightInfoResponse> implements IFinishTeamFightInfoResponse, C07WH {
    public ILinkMicTeamFightInfo teamFightInfo;
    public NullableCachedModelProperty<ILinkMicTeamFightInfo> teamFightInfoDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IFinishTeamFightInfoResponse
    public ILinkMicTeamFightInfo getTeamFightInfo() {
        return this.teamFightInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IFinishTeamFightInfoResponse
    public void setTeamFightInfo(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        this.teamFightInfoDelegate.setValue(iLinkMicTeamFightInfo);
    }

    public IFinishTeamFightInfoResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IFinishTeamFightInfoResponse.class));
        IFinishTeamFightInfoResponse.Companion.getClass();
        this.teamFightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A9Z.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFinishTeamFightInfoResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IFinishTeamFightInfoResponse.Companion.getClass();
        this.teamFightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A9Z.LIZIZ, null);
        getDataNode().initWith(reader, C0A9Z.LIZJ);
    }
}
