package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267570ATw;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerSwitchChannelInviteContentFlexImpl extends FlexModelBase<ILinkerSwitchChannelInviteContent> implements ILinkerSwitchChannelInviteContent, C07WH {
    public ILinkerInviteContent inviteContent;
    public CachedModelProperty<ILinkerInviteContent> inviteContentDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSwitchChannelInviteContent
    public ILinkerInviteContent getInviteContent() {
        return this.inviteContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSwitchChannelInviteContent
    public void setInviteContent(ILinkerInviteContent value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.inviteContentDelegate.setValue(value);
    }

    public ILinkerSwitchChannelInviteContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerSwitchChannelInviteContent.class));
        ILinkerSwitchChannelInviteContent.Companion.getClass();
        this.inviteContentDelegate = new CachedModelProperty<>(getDataNode(), C267570ATw.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerSwitchChannelInviteContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkerSwitchChannelInviteContent.Companion.getClass();
        this.inviteContentDelegate = new CachedModelProperty<>(getDataNode(), C267570ATw.LIZIZ, null);
        getDataNode().initWith(reader, C267570ATw.LIZJ);
    }
}
