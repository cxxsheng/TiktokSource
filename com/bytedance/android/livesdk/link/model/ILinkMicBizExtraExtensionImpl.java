package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C262230A9i;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizExtraBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicBizExtraExtensionImpl extends ModelExtensionBase<ILinkMicBizExtraBridge, ILinkMicBizExtra> implements ILinkMicBizExtra, C07WH {
    public final IOpenGameConfig openGameConfig;
    public NullableCachedModelProperty<IOpenGameConfig> openGameConfigDelegate;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizExtraBridge
    public IOpenGameConfig getOpenGameConfig() {
        return this.openGameConfigDelegate.getValue();
    }

    public ILinkMicBizExtraExtensionImpl() {
        this((ILinkMicBizExtraBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicBizExtraBridge.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicBizExtraExtensionImpl(ILinkMicBizExtraBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicBizExtra.Companion.getClass();
        this.openGameConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C262230A9i.LIZIZ, null);
    }
}
