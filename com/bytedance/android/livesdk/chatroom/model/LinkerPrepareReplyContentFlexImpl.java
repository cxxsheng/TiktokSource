package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C0A0D;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LinkerPrepareReplyContentFlexImpl extends FlexModelBase<LinkerPrepareReplyContent> implements LinkerPrepareReplyContent, C07WH {
    public String _fromOpenId;
    public long _fromUserId;
    public String _toOpenId;
    public long _toUserId;
    public long fromRoomId;
    public int replyType;
    public String toast;

    public LinkerPrepareReplyContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkerPrepareReplyContent.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public long getFromRoomId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        return ((Long) dataNode.get(C0A0D.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public int getReplyType() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        return ((Integer) dataNode.get(C0A0D.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        return (String) dataNode.get(C0A0D.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public String get_fromOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        return (String) dataNode.get(C0A0D.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public long get_fromUserId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        return ((Long) dataNode.get(C0A0D.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public String get_toOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        return (String) dataNode.get(C0A0D.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public long get_toUserId() {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        return ((Long) dataNode.get(C0A0D.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public void setToast(String str) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        dataNode.set(C0A0D.LIZLLL, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerPrepareReplyContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        dataNode.initWith(reader, C0A0D.LJIIIIZZ);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public void setFromRoomId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        dataNode.set(C0A0D.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public void setReplyType(int i) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        dataNode.set(C0A0D.LIZJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public void set_fromOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        dataNode.set(C0A0D.LJI, value);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public void set_fromUserId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        dataNode.set(C0A0D.LJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public void set_toOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        dataNode.set(C0A0D.LJII, value);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent
    public void set_toUserId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkerPrepareReplyContent.Companion.getClass();
        dataNode.set(C0A0D.LJFF, Long.valueOf(j));
    }
}
