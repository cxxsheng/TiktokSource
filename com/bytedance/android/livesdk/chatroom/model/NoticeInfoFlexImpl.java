package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C0A52;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class NoticeInfoFlexImpl extends FlexModelBase<NoticeInfo> implements NoticeInfo, C07WH {
    public String _openId;
    public long _userId;
    public long appId;
    public boolean needPush;

    public NoticeInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(NoticeInfo.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.NoticeInfo
    public long getAppId() {
        FlexDataNode dataNode = getDataNode();
        NoticeInfo.Companion.getClass();
        return ((Long) dataNode.get(C0A52.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.NoticeInfo
    public boolean getNeedPush() {
        FlexDataNode dataNode = getDataNode();
        NoticeInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C0A52.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.NoticeInfo
    public String get_openId() {
        FlexDataNode dataNode = getDataNode();
        NoticeInfo.Companion.getClass();
        return (String) dataNode.get(C0A52.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.NoticeInfo
    public long get_userId() {
        FlexDataNode dataNode = getDataNode();
        NoticeInfo.Companion.getClass();
        return ((Long) dataNode.get(C0A52.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoticeInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        NoticeInfo.Companion.getClass();
        dataNode.initWith(reader, C0A52.LJFF);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.NoticeInfo
    public void setAppId(long j) {
        FlexDataNode dataNode = getDataNode();
        NoticeInfo.Companion.getClass();
        dataNode.set(C0A52.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.NoticeInfo
    public void setNeedPush(boolean z) {
        FlexDataNode dataNode = getDataNode();
        NoticeInfo.Companion.getClass();
        dataNode.set(C0A52.LIZIZ, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.NoticeInfo
    public void set_openId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        NoticeInfo.Companion.getClass();
        dataNode.set(C0A52.LJ, value);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.NoticeInfo
    public void set_userId(long j) {
        FlexDataNode dataNode = getDataNode();
        NoticeInfo.Companion.getClass();
        dataNode.set(C0A52.LIZLLL, Long.valueOf(j));
    }
}
