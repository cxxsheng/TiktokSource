package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C267470ATm;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorPermitDataBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorPermitDataExtensionImpl extends ModelExtensionBase<IAnchorPermitDataBridge, IAnchorPermitData> implements IAnchorPermitData, C07WH {
    public final IUserVersionInfo applyVersionInfo;
    public CachedModelProperty<IUserVersionInfo> applyVersionInfoDelegate;
    public final long channelId;
    public final String eventTrackingInfo;
    public final String fromUid;
    public final IAnchorLayoutInfo layoutInfo;
    public CachedModelProperty<IAnchorLayoutInfo> layoutInfoDelegate;
    public final long linkMicId;
    public final String linkMicIdStr;
    public final String lynxData;
    public final IMultiChannelInfo multiChannelInfo;
    public NullableCachedModelProperty<IMultiChannelInfo> multiChannelInfoDelegate;
    public final String rtcExtInfo;
    public final String toUid;

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPermitData
    public IUserVersionInfo getApplyVersionInfo() {
        return this.applyVersionInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPermitData
    public IAnchorLayoutInfo getLayoutInfo() {
        return this.layoutInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPermitData
    public IMultiChannelInfo getMultiChannelInfo() {
        return this.multiChannelInfoDelegate.getValue();
    }

    public IAnchorPermitDataExtensionImpl() {
        this((IAnchorPermitDataBridge) ((FlexModel) C21248617yr.LIZLLL(IAnchorPermitDataBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPermitData
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        IAnchorPermitData.Companion.getClass();
        return ((Long) dataNode.get(C267470ATm.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPermitData
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        IAnchorPermitData.Companion.getClass();
        return (String) dataNode.get(C267470ATm.LJIIIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPermitData
    public String getFromUid() {
        FlexDataNode dataNode = getDataNode();
        IAnchorPermitData.Companion.getClass();
        Long l = (Long) dataNode.get(C267470ATm.LJIIJ, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPermitData
    public long getLinkMicId() {
        FlexDataNode dataNode = getDataNode();
        IAnchorPermitData.Companion.getClass();
        return ((Long) dataNode.get(C267470ATm.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPermitData
    public String getLinkMicIdStr() {
        FlexDataNode dataNode = getDataNode();
        IAnchorPermitData.Companion.getClass();
        return (String) dataNode.get(C267470ATm.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPermitData
    public String getLynxData() {
        FlexDataNode dataNode = getDataNode();
        IAnchorPermitData.Companion.getClass();
        return (String) dataNode.get(C267470ATm.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPermitData
    public String getRtcExtInfo() {
        FlexDataNode dataNode = getDataNode();
        IAnchorPermitData.Companion.getClass();
        return (String) dataNode.get(C267470ATm.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPermitData
    public String getToUid() {
        FlexDataNode dataNode = getDataNode();
        IAnchorPermitData.Companion.getClass();
        Long l = (Long) dataNode.get(C267470ATm.LJIIJJI, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorPermitDataExtensionImpl(IAnchorPermitDataBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IAnchorPermitData.Companion.getClass();
        this.multiChannelInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267470ATm.LJ, null);
        this.layoutInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C267470ATm.LJI, null);
        this.applyVersionInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C267470ATm.LJII, null);
    }
}
