package com.bytedance.android.live.revenue.model.extension;

import X.C07WH;
import X.C21248617yr;
import X.C261480A6l;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomGameData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainRoomDef_IRoomGameDataExtExtensionImpl extends ModelExtensionBase<IRoomGameData, IMainRoomDef$IRoomGameDataExt> implements IMainRoomDef$IRoomGameDataExt, C07WH {
    public final IRoomGameDataChannelConfigExt roomGameDataChannelConfig;
    public NullableCachedModelProperty<IRoomGameDataChannelConfigExt> roomGameDataChannelConfigDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomGameData
    public IRoomGameDataChannelConfigExt getRoomGameDataChannelConfig() {
        return this.roomGameDataChannelConfigDelegate.getValue();
    }

    public IMainRoomDef_IRoomGameDataExtExtensionImpl() {
        this((IRoomGameData) ((FlexModel) C21248617yr.LIZLLL(IRoomGameData.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainRoomDef_IRoomGameDataExtExtensionImpl(IRoomGameData flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainRoomDef$IRoomGameDataExt.Companion.getClass();
        this.roomGameDataChannelConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C261480A6l.LIZIZ, null);
    }
}
