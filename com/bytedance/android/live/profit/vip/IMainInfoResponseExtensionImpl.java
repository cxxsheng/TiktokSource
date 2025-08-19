package com.bytedance.android.live.profit.vip;

import X.C07WH;
import X.C0AY5;
import X.C0AY7;
import X.C21248617yr;
import X.C2474309g2;
import X.C2553709sq;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainInfoResponseExtensionImpl extends ModelExtensionBase<IInfoResponse, IMainInfoResponse> implements IMainInfoResponse, C07WH {
    public final C2474309g2 anchorData;
    public NullableCachedModelProperty<C2474309g2> anchorDataDelegate;
    public final boolean entrance;
    public final boolean entranceTab;
    public final boolean isMember;
    public final int memberType;
    public final C2553709sq userData;
    public NullableCachedModelProperty<C2553709sq> userDataDelegate;

    @Override // com.bytedance.android.live.profit.vip.IMainInfoResponse
    public C2474309g2 getAnchorData() {
        return this.anchorDataDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.vip.IInfoResponse
    public final List<IEmoji> getEmojiList() {
        return getFlexInstance().getEmojiList();
    }

    @Override // com.bytedance.android.live.profit.vip.IInfoResponse
    public final long getEmojiStatus() {
        return getFlexInstance().getEmojiStatus();
    }

    @Override // com.bytedance.android.live.profit.vip.IInfoResponse
    public final C0AY7 getEmojiTabInfo() {
        return getFlexInstance().getEmojiTabInfo();
    }

    @Override // com.bytedance.android.live.profit.vip.IMainInfoResponse
    public C2553709sq getUserData() {
        return this.userDataDelegate.getValue();
    }

    public IMainInfoResponseExtensionImpl() {
        this((IInfoResponse) ((FlexModel) C21248617yr.LIZLLL(IInfoResponse.class)));
    }

    @Override // com.bytedance.android.live.profit.vip.IMainInfoResponse
    public boolean getEntrance() {
        FlexDataNode dataNode = getDataNode();
        IMainInfoResponse.Companion.getClass();
        return ((Boolean) dataNode.get(C0AY5.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.vip.IMainInfoResponse
    public boolean getEntranceTab() {
        FlexDataNode dataNode = getDataNode();
        IMainInfoResponse.Companion.getClass();
        return ((Boolean) dataNode.get(C0AY5.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.vip.IMainInfoResponse
    public int getMemberType() {
        FlexDataNode dataNode = getDataNode();
        IMainInfoResponse.Companion.getClass();
        return ((Integer) dataNode.get(C0AY5.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.vip.IMainInfoResponse
    public boolean isMember() {
        FlexDataNode dataNode = getDataNode();
        IMainInfoResponse.Companion.getClass();
        return ((Boolean) dataNode.get(C0AY5.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainInfoResponseExtensionImpl(IInfoResponse flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainInfoResponse.Companion.getClass();
        this.userDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AY5.LJFF, null);
        this.anchorDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AY5.LJI, null);
    }
}
