package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IOpenGameConfigExtensionImpl extends ModelExtensionBase<IOpenGameConfigBridge, IOpenGameConfig> implements IOpenGameConfig, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IOpenGameConfigExtensionImpl(IOpenGameConfigBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge
    public final String getGameAppId() {
        return getFlexInstance().getGameAppId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge
    public final String getGameExtra() {
        return getFlexInstance().getGameExtra();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge
    public final String getGameTitle() {
        return getFlexInstance().getGameTitle();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge
    public final IImageModel getIconImage() {
        return getFlexInstance().getIconImage();
    }

    public IOpenGameConfigExtensionImpl() {
        this((IOpenGameConfigBridge) ((FlexModel) C21248617yr.LIZLLL(IOpenGameConfigBridge.class)));
    }
}
