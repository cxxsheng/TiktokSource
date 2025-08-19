package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVO;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleLargeMatchUserFlexImpl extends FlexModelBase<IBattleLargeMatchUser> implements IBattleLargeMatchUser, C07WH {
    public final Long roomID;
    public final Long userID;

    public IBattleLargeMatchUserFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleLargeMatchUser.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLargeMatchUser
    public Long getRoomID() {
        FlexDataNode dataNode = getDataNode();
        IBattleLargeMatchUser.Companion.getClass();
        return (Long) dataNode.get(C0AVO.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLargeMatchUser
    public Long getUserID() {
        FlexDataNode dataNode = getDataNode();
        IBattleLargeMatchUser.Companion.getClass();
        return (Long) dataNode.get(C0AVO.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleLargeMatchUserFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleLargeMatchUser.Companion.getClass();
        dataNode.initWith(reader, C0AVO.LIZLLL);
    }
}
