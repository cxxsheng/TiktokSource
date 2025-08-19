package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUA;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRivalExtraInfo_IGameInfoFlexImpl extends FlexModelBase<IRivalExtraInfo.IGameInfo> implements IRivalExtraInfo.IGameInfo, C07WH {
    public final String gameName;
    public final String gameText;

    public IRivalExtraInfo_IGameInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalExtraInfo.IGameInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo.IGameInfo
    public String getGameName() {
        FlexDataNode dataNode = getDataNode();
        IRivalExtraInfo.IGameInfo.Companion.getClass();
        return (String) dataNode.get(C0AUA.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalExtraInfo.IGameInfo
    public String getGameText() {
        FlexDataNode dataNode = getDataNode();
        IRivalExtraInfo.IGameInfo.Companion.getClass();
        return (String) dataNode.get(C0AUA.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalExtraInfo_IGameInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IRivalExtraInfo.IGameInfo.Companion.getClass();
        dataNode.initWith(reader, C0AUA.LIZLLL);
    }
}
