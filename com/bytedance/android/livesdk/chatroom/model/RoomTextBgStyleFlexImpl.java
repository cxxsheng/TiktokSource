package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C259980A0r;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class RoomTextBgStyleFlexImpl extends FlexModelBase<RoomTextBgStyle> implements RoomTextBgStyle, C07WH {
    public long algin;
    public String fontColor;
    public String fontFamily;
    public long fontSize;
    public long scroll;
    public long scrollSpeed;

    public RoomTextBgStyleFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(RoomTextBgStyle.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public long getAlgin() {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        return ((Long) dataNode.get(C259980A0r.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public String getFontColor() {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        return (String) dataNode.get(C259980A0r.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public String getFontFamily() {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        return (String) dataNode.get(C259980A0r.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public long getFontSize() {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        return ((Long) dataNode.get(C259980A0r.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public long getScroll() {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        return ((Long) dataNode.get(C259980A0r.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public long getScrollSpeed() {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        return ((Long) dataNode.get(C259980A0r.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public void setFontColor(String str) {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        dataNode.set(C259980A0r.LJ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public void setFontFamily(String str) {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        dataNode.set(C259980A0r.LIZLLL, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomTextBgStyleFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        dataNode.initWith(reader, C259980A0r.LJII);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public void setAlgin(long j) {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        dataNode.set(C259980A0r.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public void setFontSize(long j) {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        dataNode.set(C259980A0r.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public void setScroll(long j) {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        dataNode.set(C259980A0r.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle
    public void setScrollSpeed(long j) {
        FlexDataNode dataNode = getDataNode();
        RoomTextBgStyle.Companion.getClass();
        dataNode.set(C259980A0r.LJI, Long.valueOf(j));
    }
}
