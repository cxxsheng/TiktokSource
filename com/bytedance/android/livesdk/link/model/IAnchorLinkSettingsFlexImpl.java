package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267730AUm;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorLinkSettingsFlexImpl extends FlexModelBase<IAnchorLinkSettings> implements IAnchorLinkSettings, C07WH {
    public final IAnchorLinkmicUserSettings anchorLinkmicUserSettings;
    public NullableCachedModelProperty<IAnchorLinkmicUserSettings> anchorLinkmicUserSettingsDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkSettings
    public IAnchorLinkmicUserSettings getAnchorLinkmicUserSettings() {
        return this.anchorLinkmicUserSettingsDelegate.getValue();
    }

    public IAnchorLinkSettingsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorLinkSettings.class));
        IAnchorLinkSettings.Companion.getClass();
        this.anchorLinkmicUserSettingsDelegate = new NullableCachedModelProperty<>(getDataNode(), C267730AUm.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorLinkSettingsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAnchorLinkSettings.Companion.getClass();
        this.anchorLinkmicUserSettingsDelegate = new NullableCachedModelProperty<>(getDataNode(), C267730AUm.LIZIZ, null);
        getDataNode().initWith(reader, C267730AUm.LIZJ);
    }
}
