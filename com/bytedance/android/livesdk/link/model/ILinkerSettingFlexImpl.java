package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267540ATt;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerSettingFlexImpl extends FlexModelBase<ILinkerSetting> implements ILinkerSetting, C07WH {
    public final long linkType;
    public final long maxLimit;
    public final long ownerRoomId;
    public final String ownerUserId;
    public final long scene;
    public final long vendor;

    public ILinkerSettingFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerSetting.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSetting
    public long getLinkType() {
        FlexDataNode dataNode = getDataNode();
        ILinkerSetting.Companion.getClass();
        return ((Long) dataNode.get(C267540ATt.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSetting
    public long getMaxLimit() {
        FlexDataNode dataNode = getDataNode();
        ILinkerSetting.Companion.getClass();
        return ((Long) dataNode.get(C267540ATt.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSetting
    public long getOwnerRoomId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerSetting.Companion.getClass();
        return ((Long) dataNode.get(C267540ATt.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSetting
    public String getOwnerUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerSetting.Companion.getClass();
        Long l = (Long) dataNode.get(C267540ATt.LJI, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSetting
    public long getScene() {
        FlexDataNode dataNode = getDataNode();
        ILinkerSetting.Companion.getClass();
        return ((Long) dataNode.get(C267540ATt.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSetting
    public long getVendor() {
        FlexDataNode dataNode = getDataNode();
        ILinkerSetting.Companion.getClass();
        return ((Long) dataNode.get(C267540ATt.LJFF, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerSettingFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkerSetting.Companion.getClass();
        dataNode.initWith(reader, C267540ATt.LJII);
    }
}
