package com.bytedance.android.live.revenue.model.extension;

import X.C07WH;
import X.C21248617yr;
import X.C261470A6k;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomGameDataChannelConfig;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRoomGameDataChannelConfigExtExtensionImpl extends ModelExtensionBase<IRoomGameDataChannelConfig, IRoomGameDataChannelConfigExt> implements IRoomGameDataChannelConfigExt, C07WH {
    public final String fusionTagId;
    public final String gameId;
    public final long liveStayLimit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IRoomGameDataChannelConfigExtExtensionImpl(IRoomGameDataChannelConfig flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    public IRoomGameDataChannelConfigExtExtensionImpl() {
        this((IRoomGameDataChannelConfig) ((FlexModel) C21248617yr.LIZLLL(IRoomGameDataChannelConfig.class)));
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IRoomGameDataChannelConfigExt
    public String getFusionTagId() {
        FlexDataNode dataNode = getDataNode();
        IRoomGameDataChannelConfigExt.Companion.getClass();
        return (String) dataNode.get(C261470A6k.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IRoomGameDataChannelConfigExt
    public String getGameId() {
        FlexDataNode dataNode = getDataNode();
        IRoomGameDataChannelConfigExt.Companion.getClass();
        return (String) dataNode.get(C261470A6k.LIZJ, "");
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IRoomGameDataChannelConfigExt
    public long getLiveStayLimit() {
        FlexDataNode dataNode = getDataNode();
        IRoomGameDataChannelConfigExt.Companion.getClass();
        return ((Long) dataNode.get(C261470A6k.LIZLLL, 0L)).longValue();
    }
}
