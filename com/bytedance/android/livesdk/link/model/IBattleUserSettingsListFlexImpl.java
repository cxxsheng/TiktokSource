package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267840AUx;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleUserSettingsListFlexImpl extends FlexModelBase<IBattleUserSettingsList> implements IBattleUserSettingsList, C07WH {
    public final List<IBattleBanUserInfo> list;
    public final String nextCursor;

    public IBattleUserSettingsListFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleUserSettingsList.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserSettingsList
    public List<IBattleBanUserInfo> getList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleUserSettingsList.Companion.getClass();
        return (List) dataNode.get(C267840AUx.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserSettingsList
    public String getNextCursor() {
        FlexDataNode dataNode = getDataNode();
        IBattleUserSettingsList.Companion.getClass();
        return (String) dataNode.get(C267840AUx.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleUserSettingsListFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleUserSettingsList.Companion.getClass();
        dataNode.initWith(reader, C267840AUx.LIZLLL);
    }
}
