package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.IBattleShellConfigBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleShellConfigExtensionImpl extends ModelExtensionBase<IBattleShellConfigBridge, IBattleShellConfig> implements IBattleShellConfig, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleShellConfigExtensionImpl(IBattleShellConfigBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleShellConfigBridge
    public final String getName() {
        return getFlexInstance().getName();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleShellConfigBridge
    public final long getType() {
        return getFlexInstance().getType();
    }

    public IBattleShellConfigExtensionImpl() {
        this((IBattleShellConfigBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleShellConfigBridge.class)));
    }
}
