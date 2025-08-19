package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267100ASb;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorBattleSettingsFlexImpl extends FlexModelBase<IAnchorBattleSettings> implements IAnchorBattleSettings, C07WH {
    public final IAnchorBattleUserSettings anchorBattleUserSettings;
    public NullableCachedModelProperty<IAnchorBattleUserSettings> anchorBattleUserSettingsDelegate;
    public final IAnchorPrecisionMatchSettings anchorPrecisionMatchSettings;
    public NullableCachedModelProperty<IAnchorPrecisionMatchSettings> anchorPrecisionMatchSettingsDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleSettings
    public IAnchorBattleUserSettings getAnchorBattleUserSettings() {
        return this.anchorBattleUserSettingsDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBattleSettings
    public IAnchorPrecisionMatchSettings getAnchorPrecisionMatchSettings() {
        return this.anchorPrecisionMatchSettingsDelegate.getValue();
    }

    public IAnchorBattleSettingsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorBattleSettings.class));
        IAnchorBattleSettings.Companion.getClass();
        this.anchorBattleUserSettingsDelegate = new NullableCachedModelProperty<>(getDataNode(), C267100ASb.LIZIZ, null);
        this.anchorPrecisionMatchSettingsDelegate = new NullableCachedModelProperty<>(getDataNode(), C267100ASb.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorBattleSettingsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAnchorBattleSettings.Companion.getClass();
        this.anchorBattleUserSettingsDelegate = new NullableCachedModelProperty<>(getDataNode(), C267100ASb.LIZIZ, null);
        this.anchorPrecisionMatchSettingsDelegate = new NullableCachedModelProperty<>(getDataNode(), C267100ASb.LIZJ, null);
        getDataNode().initWith(reader, C267100ASb.LIZLLL);
    }
}
