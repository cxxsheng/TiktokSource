package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C262150A9a;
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
public class IStartTeamFightInfoResponseFlexImpl extends FlexModelBase<IStartTeamFightInfoResponse> implements IStartTeamFightInfoResponse, C07WH {
    public ILinkMicTeamFightInfo teamFightInfo;
    public NullableCachedModelProperty<ILinkMicTeamFightInfo> teamFightInfoDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IStartTeamFightInfoResponse
    public ILinkMicTeamFightInfo getTeamFightInfo() {
        return this.teamFightInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IStartTeamFightInfoResponse
    public void setTeamFightInfo(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        this.teamFightInfoDelegate.setValue(iLinkMicTeamFightInfo);
    }

    public IStartTeamFightInfoResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IStartTeamFightInfoResponse.class));
        IStartTeamFightInfoResponse.Companion.getClass();
        this.teamFightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C262150A9a.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IStartTeamFightInfoResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IStartTeamFightInfoResponse.Companion.getClass();
        this.teamFightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C262150A9a.LIZIZ, null);
        getDataNode().initWith(reader, C262150A9a.LIZJ);
    }
}
