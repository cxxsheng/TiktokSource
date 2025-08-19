package com.bytedance.android.live.revenue.model.extension.main;

import X.C07WH;
import X.C21248617yr;
import X.C2488609iL;
import X.C2530509p6;
import X.C2584109xk;
import X.C261820A7t;
import X.C261840A7v;
import com.bytedance.android.livesdkapi.depend.model.live.IAnchorBottomToolbar;
import com.bytedance.android.livesdkapi.depend.model.live.IAppointmentData;
import com.bytedance.android.livesdkapi.depend.model.live.IDecorationDetail;
import com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveMatrixData;
import com.bytedance.android.livesdkapi.depend.model.live.IMorePanelData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainRoomOthersDataExtensionImpl extends ModelExtensionBase<IRoomOthersData, IMainRoomOthersData> implements IMainRoomOthersData, C07WH {
    public final C261820A7t enterGiftAnimation;
    public NullableCachedModelProperty<C261820A7t> enterGiftAnimationDelegate;
    public final C2488609iL giftPanelTopperTray;
    public NullableCachedModelProperty<C2488609iL> giftPanelTopperTrayDelegate;
    public final IGroupLiveData groupLiveData;
    public NullableCachedModelProperty<IGroupLiveData> groupLiveDataDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final IAnchorBottomToolbar getAnchorBottomToolbar() {
        return getFlexInstance().getAnchorBottomToolbar();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final C2584109xk getAnchorTogetherLive() {
        return getFlexInstance().getAnchorTogetherLive();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final IAppointmentData getAppointmentInfo() {
        return getFlexInstance().getAppointmentInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final C2530509p6 getCloudCollaborateData() {
        return getFlexInstance().getCloudCollaborateData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final IDecorationDetail getDecoDetail() {
        return getFlexInstance().getDecoDetail();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData
    public C261820A7t getEnterGiftAnimation() {
        return this.enterGiftAnimationDelegate.getValue();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData
    public C2488609iL getGiftPanelTopperTray() {
        return this.giftPanelTopperTrayDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final IGroupLiveData getGroupData() {
        return getFlexInstance().getGroupData();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData
    public IGroupLiveData getGroupLiveData() {
        return this.groupLiveDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final ILiveMatrixData getLiveMatrixData() {
        return getFlexInstance().getLiveMatrixData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final Long getMV() {
        return getFlexInstance().getMV();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final IMorePanelData getMorePanelInfo() {
        return getFlexInstance().getMorePanelInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final void setAnchorTogetherLive(C2584109xk c2584109xk) {
        getFlexInstance().setAnchorTogetherLive(c2584109xk);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final void setCloudCollaborateData(C2530509p6 c2530509p6) {
        getFlexInstance().setCloudCollaborateData(c2530509p6);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public final void setMV(Long l) {
        getFlexInstance().setMV(l);
    }

    public IMainRoomOthersDataExtensionImpl() {
        this((IRoomOthersData) ((FlexModel) C21248617yr.LIZLLL(IRoomOthersData.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainRoomOthersDataExtensionImpl(IRoomOthersData flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainRoomOthersData.Companion.getClass();
        this.giftPanelTopperTrayDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C261840A7v.LIZIZ, null);
        this.enterGiftAnimationDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C261840A7v.LIZJ, null);
        this.groupLiveDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C261840A7v.LIZLLL, null);
    }
}
