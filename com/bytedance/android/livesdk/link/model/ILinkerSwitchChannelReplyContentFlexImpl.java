package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267580ATx;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerSwitchChannelReplyContentFlexImpl extends FlexModelBase<ILinkerSwitchChannelReplyContent> implements ILinkerSwitchChannelReplyContent, C07WH {
    public ILinkerReplyContent replyContent;
    public CachedModelProperty<ILinkerReplyContent> replyContentDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSwitchChannelReplyContent
    public ILinkerReplyContent getReplyContent() {
        return this.replyContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSwitchChannelReplyContent
    public void setReplyContent(ILinkerReplyContent value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.replyContentDelegate.setValue(value);
    }

    public ILinkerSwitchChannelReplyContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerSwitchChannelReplyContent.class));
        ILinkerSwitchChannelReplyContent.Companion.getClass();
        this.replyContentDelegate = new CachedModelProperty<>(getDataNode(), C267580ATx.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerSwitchChannelReplyContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkerSwitchChannelReplyContent.Companion.getClass();
        this.replyContentDelegate = new CachedModelProperty<>(getDataNode(), C267580ATx.LIZIZ, null);
        getDataNode().initWith(reader, C267580ATx.LIZJ);
    }
}
