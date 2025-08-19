package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightInviteResultExtra;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkRoomFightInviteResultExtra extends Extra implements ILinkRoomFightInviteResultExtra, FlexModel.Delegated<ILinkRoomFightInviteResultExtra> {

    @SerializedName("fail_reason")
    public String failReason = "";
    public final transient FlexModelDelegate<ILinkRoomFightInviteResultExtra> delegate = new FlexModelDelegate<>(ILinkRoomFightInviteResultExtra.class, this);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkRoomFightInviteResultExtra> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightInviteResultExtra
    public String getFailReason() {
        return this.failReason;
    }

    public void setFailReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.failReason = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightInviteResultExtra, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkRoomFightInviteResultExtra>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightInviteResultExtra, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkRoomFightInviteResultExtra>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }
}
