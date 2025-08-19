package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AKY;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class GroupContainerDataFlexImpl extends FlexModelBase<GroupContainerData> implements GroupContainerData, C07WH {
    public final boolean canAdjustPosition;
    public final String containerPayload;
    public final String foldUrl;
    public final String horizontalUrl;
    public final String positionJson;
    public final String previewUrl;
    public final long priority;
    public final int type;
    public final String url;

    public GroupContainerDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GroupContainerData.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.GroupContainerData
    public boolean getCanAdjustPosition() {
        FlexDataNode dataNode = getDataNode();
        GroupContainerData.Companion.getClass();
        return ((Boolean) dataNode.get(C0AKY.LJIIIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GroupContainerData
    public String getContainerPayload() {
        FlexDataNode dataNode = getDataNode();
        GroupContainerData.Companion.getClass();
        return (String) dataNode.get(C0AKY.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.GroupContainerData
    public String getFoldUrl() {
        FlexDataNode dataNode = getDataNode();
        GroupContainerData.Companion.getClass();
        return (String) dataNode.get(C0AKY.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.GroupContainerData
    public String getHorizontalUrl() {
        FlexDataNode dataNode = getDataNode();
        GroupContainerData.Companion.getClass();
        return (String) dataNode.get(C0AKY.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.GroupContainerData
    public String getPositionJson() {
        FlexDataNode dataNode = getDataNode();
        GroupContainerData.Companion.getClass();
        return (String) dataNode.get(C0AKY.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.GroupContainerData
    public String getPreviewUrl() {
        FlexDataNode dataNode = getDataNode();
        GroupContainerData.Companion.getClass();
        return (String) dataNode.get(C0AKY.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.GroupContainerData
    public long getPriority() {
        FlexDataNode dataNode = getDataNode();
        GroupContainerData.Companion.getClass();
        return ((Long) dataNode.get(C0AKY.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GroupContainerData
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        GroupContainerData.Companion.getClass();
        return ((Integer) dataNode.get(C0AKY.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GroupContainerData
    public String getUrl() {
        FlexDataNode dataNode = getDataNode();
        GroupContainerData.Companion.getClass();
        return (String) dataNode.get(C0AKY.LJFF, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupContainerDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        GroupContainerData.Companion.getClass();
        dataNode.initWith(reader, C0AKY.LJIIJ);
    }
}
