package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent;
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
public class LinkerPrepareInviteContentFlexImpl extends FlexModelBase<LinkerPrepareInviteContent> implements LinkerPrepareInviteContent, C07WH {
    public String _fromOpenId;
    public long _fromUserId;
    public String _toOpenId;
    public long _toUserId;
    public IText content;
    public NullableCachedModelProperty<IText> contentDelegate;
    public long fromRoomId;
    public IBaseUser invitorUser;
    public NullableCachedModelProperty<IBaseUser> invitorUserDelegate;
    public String source;
    public String subtitle;

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public IText getContent() {
        return this.contentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public IBaseUser getInvitorUser() {
        return this.invitorUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public void setContent(IText iText) {
        this.contentDelegate.setValue(iText);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public void setInvitorUser(IBaseUser iBaseUser) {
        this.invitorUserDelegate.setValue(iBaseUser);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public long getFromRoomId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return ((Long) dataNode.get(LinkerPrepareInviteContent.Companion.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public String getSource() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return (String) dataNode.get(LinkerPrepareInviteContent.Companion.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public String getSubtitle() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return (String) dataNode.get(LinkerPrepareInviteContent.Companion.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public String get_fromOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return (String) dataNode.get(LinkerPrepareInviteContent.Companion.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public long get_fromUserId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return ((Long) dataNode.get(LinkerPrepareInviteContent.Companion.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public String get_toOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return (String) dataNode.get(LinkerPrepareInviteContent.Companion.LJIIIZ, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public long get_toUserId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        return ((Long) dataNode.get(LinkerPrepareInviteContent.Companion.LJII, 0L)).longValue();
    }

    public LinkerPrepareInviteContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkerPrepareInviteContent.class));
        LinkerPrepareInviteContent.Companion.getClass();
        this.invitorUserDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerPrepareInviteContent.Companion.LIZJ, null);
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerPrepareInviteContent.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public void setSource(String str) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LJ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public void setSubtitle(String str) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LJFF, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public void setFromRoomId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public void set_fromOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LJIIIIZZ, value);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public void set_fromUserId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LJI, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public void set_toOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LJIIIZ, value);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent
    public void set_toUserId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareInviteContent.Companion.getClass();
        dataNode.set(LinkerPrepareInviteContent.Companion.LJII, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerPrepareInviteContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        LinkerPrepareInviteContent.Companion.getClass();
        this.invitorUserDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerPrepareInviteContent.Companion.LIZJ, null);
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkerPrepareInviteContent.Companion.LIZLLL, null);
        getDataNode().initWith(reader, LinkerPrepareInviteContent.Companion.LJIIJ);
    }
}
