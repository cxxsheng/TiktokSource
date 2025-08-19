package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import X.C21086917Xc;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LinkmicUserFlexImpl extends FlexModelBase<LinkmicUser> implements LinkmicUser, C07WH {
    public final long roomId;

    public LinkmicUserFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkmicUser.class));
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.LinkmicUser
    public long getRoomId() {
        FlexDataNode dataNode = getDataNode();
        LinkmicUser.Companion.getClass();
        return ((Long) dataNode.get(C21086917Xc.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicUserFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        LinkmicUser.Companion.getClass();
        dataNode.initWith(reader, C21086917Xc.LIZJ);
    }
}
