package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import com.bytedance.android.live.profit.scoreboard.dto.LinkmicInfo;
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
/* loaded from: classes39.dex */
public class LinkmicInfoFlexImpl extends FlexModelBase<LinkmicInfo> implements LinkmicInfo, C07WH {
    public final List<LinkmicUser> users;

    public LinkmicInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkmicInfo.class));
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.LinkmicInfo
    public List<LinkmicUser> getUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        LinkmicInfo.Companion.getClass();
        return (List) dataNode.get(LinkmicInfo.Companion.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        LinkmicInfo.Companion.getClass();
        dataNode.initWith(reader, LinkmicInfo.Companion.LIZJ);
    }
}
