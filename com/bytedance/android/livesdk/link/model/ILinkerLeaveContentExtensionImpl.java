package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C263070ACo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerLeaveContentExtensionImpl extends ModelExtensionBase<ILinkerLeaveContentBridge, ILinkerLeaveContent> implements ILinkerLeaveContent, C07WH {
    public final int leaveSource;
    public final List<IAnchorLinkUser> linkUsers;
    public final Map<Long, IRoomLinkerContent> linkerContentMap;
    public final IMultiChannelInfo multiChannelInfo;
    public NullableCachedModelProperty<IMultiChannelInfo> multiChannelInfoDelegate;
    public final IPreRtcInfo preRtcInfo;
    public NullableCachedModelProperty<IPreRtcInfo> preRtcInfoDelegate;
    public final long version;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerLeaveContent
    public IMultiChannelInfo getMultiChannelInfo() {
        return this.multiChannelInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerLeaveContent, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public final List<IAnchorLinkUserBridge> getPreOnlineUsers() {
        return getFlexInstance().getPreOnlineUsers();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerLeaveContent
    public IPreRtcInfo getPreRtcInfo() {
        return this.preRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public final String getUserId() {
        return getFlexInstance().getUserId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public final String getUserIdStr() {
        return getFlexInstance().getUserIdStr();
    }

    public ILinkerLeaveContentExtensionImpl() {
        this((ILinkerLeaveContentBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkerLeaveContentBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerLeaveContent, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public int getLeaveSource() {
        FlexDataNode dataNode = getDataNode();
        ILinkerLeaveContent.Companion.getClass();
        return ((Integer) dataNode.get(C263070ACo.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerLeaveContent, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public List<IAnchorLinkUser> getLinkUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkerLeaveContent.Companion.getClass();
        return (List) dataNode.get(C263070ACo.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerLeaveContent, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public Map<Long, IRoomLinkerContent> getLinkerContentMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkerLeaveContent.Companion.getClass();
        return (Map) dataNode.get(C263070ACo.LIZLLL, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerLeaveContent, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        ILinkerLeaveContent.Companion.getClass();
        return ((Long) dataNode.get(C263070ACo.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkerLeaveContentExtensionImpl(ILinkerLeaveContentBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkerLeaveContent.Companion.getClass();
        this.multiChannelInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C263070ACo.LJFF, null);
        this.preRtcInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C263070ACo.LJI, null);
    }
}
