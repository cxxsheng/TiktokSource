package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVN;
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
public class IBattleLargeMatchBizExtraFlexImpl extends FlexModelBase<IBattleLargeMatchBizExtra> implements IBattleLargeMatchBizExtra, C07WH {
    public final List<IBattleLargeMatchUser> inviteUsers;
    public final long matchType;

    public IBattleLargeMatchBizExtraFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleLargeMatchBizExtra.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLargeMatchBizExtra
    public List<IBattleLargeMatchUser> getInviteUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleLargeMatchBizExtra.Companion.getClass();
        return (List) dataNode.get(C0AVN.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLargeMatchBizExtra
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        IBattleLargeMatchBizExtra.Companion.getClass();
        return ((Long) dataNode.get(C0AVN.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleLargeMatchBizExtraFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleLargeMatchBizExtra.Companion.getClass();
        dataNode.initWith(reader, C0AVN.LIZLLL);
    }
}
