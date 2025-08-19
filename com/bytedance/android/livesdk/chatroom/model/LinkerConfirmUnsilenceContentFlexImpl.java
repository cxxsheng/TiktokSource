package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C0A0C;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LinkerConfirmUnsilenceContentFlexImpl extends FlexModelBase<LinkerConfirmUnsilenceContent> implements LinkerConfirmUnsilenceContent, C07WH {
    public String _fromOpenId;
    public long _fromUserId;
    public long fromRoomId;
    public String toast;

    public LinkerConfirmUnsilenceContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkerConfirmUnsilenceContent.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent
    public long getFromRoomId() {
        FlexDataNode dataNode = getDataNode();
        LinkerConfirmUnsilenceContent.Companion.getClass();
        return ((Long) dataNode.get(C0A0C.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        LinkerConfirmUnsilenceContent.Companion.getClass();
        return (String) dataNode.get(C0A0C.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent
    public String get_fromOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkerConfirmUnsilenceContent.Companion.getClass();
        return (String) dataNode.get(C0A0C.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent
    public long get_fromUserId() {
        FlexDataNode dataNode = getDataNode();
        LinkerConfirmUnsilenceContent.Companion.getClass();
        return ((Long) dataNode.get(C0A0C.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent
    public void setToast(String str) {
        FlexDataNode dataNode = getDataNode();
        LinkerConfirmUnsilenceContent.Companion.getClass();
        dataNode.set(C0A0C.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerConfirmUnsilenceContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        LinkerConfirmUnsilenceContent.Companion.getClass();
        dataNode.initWith(reader, C0A0C.LJFF);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent
    public void setFromRoomId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkerConfirmUnsilenceContent.Companion.getClass();
        dataNode.set(C0A0C.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent
    public void set_fromOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        LinkerConfirmUnsilenceContent.Companion.getClass();
        dataNode.set(C0A0C.LJ, value);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent
    public void set_fromUserId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkerConfirmUnsilenceContent.Companion.getClass();
        dataNode.set(C0A0C.LIZLLL, Long.valueOf(j));
    }
}
