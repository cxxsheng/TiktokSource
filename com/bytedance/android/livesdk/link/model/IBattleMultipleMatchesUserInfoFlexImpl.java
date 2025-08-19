package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2578809wt;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleMultipleMatchesUserInfoFlexImpl extends FlexModelBase<IBattleMultipleMatchesUserInfo> implements IBattleMultipleMatchesUserInfo, C07WH {
    public final long winCount;

    public IBattleMultipleMatchesUserInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleMultipleMatchesUserInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultipleMatchesUserInfo
    public long getWinCount() {
        FlexDataNode dataNode = getDataNode();
        IBattleMultipleMatchesUserInfo.Companion.getClass();
        return ((Long) dataNode.get(C2578809wt.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleMultipleMatchesUserInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleMultipleMatchesUserInfo.Companion.getClass();
        dataNode.initWith(reader, C2578809wt.LIZJ);
    }
}
