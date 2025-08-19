package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C2525709oK;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LinkmicSubtitleSettingStatusFlexImpl extends FlexModelBase<LinkmicSubtitleSettingStatus> implements LinkmicSubtitleSettingStatus, C07WH {
    public int activateStatus;
    public int subtitleStyle;
    public int subtitleType;
    public double x;
    public double y;

    public LinkmicSubtitleSettingStatusFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkmicSubtitleSettingStatus.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus
    public int getActivateStatus() {
        FlexDataNode dataNode = getDataNode();
        LinkmicSubtitleSettingStatus.Companion.getClass();
        return ((Integer) dataNode.get(C2525709oK.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus
    public int getSubtitleStyle() {
        FlexDataNode dataNode = getDataNode();
        LinkmicSubtitleSettingStatus.Companion.getClass();
        return ((Integer) dataNode.get(C2525709oK.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus
    public int getSubtitleType() {
        FlexDataNode dataNode = getDataNode();
        LinkmicSubtitleSettingStatus.Companion.getClass();
        return ((Integer) dataNode.get(C2525709oK.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus
    public double getX() {
        FlexDataNode dataNode = getDataNode();
        LinkmicSubtitleSettingStatus.Companion.getClass();
        return ((Double) dataNode.get(C2525709oK.LIZJ, Double.valueOf(0.0d))).doubleValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus
    public double getY() {
        FlexDataNode dataNode = getDataNode();
        LinkmicSubtitleSettingStatus.Companion.getClass();
        return ((Double) dataNode.get(C2525709oK.LIZLLL, Double.valueOf(0.0d))).doubleValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicSubtitleSettingStatusFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        LinkmicSubtitleSettingStatus.Companion.getClass();
        dataNode.initWith(reader, C2525709oK.LJI);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus
    public void setActivateStatus(int i) {
        FlexDataNode dataNode = getDataNode();
        LinkmicSubtitleSettingStatus.Companion.getClass();
        dataNode.set(C2525709oK.LJFF, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus
    public void setSubtitleStyle(int i) {
        FlexDataNode dataNode = getDataNode();
        LinkmicSubtitleSettingStatus.Companion.getClass();
        dataNode.set(C2525709oK.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus
    public void setSubtitleType(int i) {
        FlexDataNode dataNode = getDataNode();
        LinkmicSubtitleSettingStatus.Companion.getClass();
        dataNode.set(C2525709oK.LJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus
    public void setX(double d) {
        FlexDataNode dataNode = getDataNode();
        LinkmicSubtitleSettingStatus.Companion.getClass();
        dataNode.set(C2525709oK.LIZJ, Double.valueOf(d));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus
    public void setY(double d) {
        FlexDataNode dataNode = getDataNode();
        LinkmicSubtitleSettingStatus.Companion.getClass();
        dataNode.set(C2525709oK.LIZLLL, Double.valueOf(d));
    }
}
