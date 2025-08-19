package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267830AUw;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleUserSettingsListResponseFlexImpl extends FlexModelBase<IBattleUserSettingsListResponse> implements IBattleUserSettingsListResponse, C07WH {
    public final IBattleUserSettingsList list;
    public NullableCachedModelProperty<IBattleUserSettingsList> listDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserSettingsListResponse
    public IBattleUserSettingsList getList() {
        return this.listDelegate.getValue();
    }

    public IBattleUserSettingsListResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleUserSettingsListResponse.class));
        IBattleUserSettingsListResponse.Companion.getClass();
        this.listDelegate = new NullableCachedModelProperty<>(getDataNode(), C267830AUw.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleUserSettingsListResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleUserSettingsListResponse.Companion.getClass();
        this.listDelegate = new NullableCachedModelProperty<>(getDataNode(), C267830AUw.LIZIZ, null);
        getDataNode().initWith(reader, C267830AUw.LIZJ);
    }
}
