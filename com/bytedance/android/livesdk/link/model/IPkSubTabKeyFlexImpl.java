package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267910AVe;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPkSubTabKeyFlexImpl extends FlexModelBase<IPkSubTabKey> implements IPkSubTabKey, C07WH {
    public final String activityId;
    public final long flexActivityId;
    public final int groupRivalsType;
    public final int inviteType;
    public final int type;

    public IPkSubTabKeyFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPkSubTabKey.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkSubTabKey
    public String getActivityId() {
        FlexDataNode dataNode = getDataNode();
        IPkSubTabKey.Companion.getClass();
        return (String) dataNode.get(C267910AVe.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkSubTabKey
    public long getFlexActivityId() {
        FlexDataNode dataNode = getDataNode();
        IPkSubTabKey.Companion.getClass();
        return ((Long) dataNode.get(C267910AVe.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkSubTabKey
    public int getGroupRivalsType() {
        FlexDataNode dataNode = getDataNode();
        IPkSubTabKey.Companion.getClass();
        return ((Integer) dataNode.get(C267910AVe.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkSubTabKey
    public int getInviteType() {
        FlexDataNode dataNode = getDataNode();
        IPkSubTabKey.Companion.getClass();
        return ((Integer) dataNode.get(C267910AVe.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkSubTabKey
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        IPkSubTabKey.Companion.getClass();
        return ((Integer) dataNode.get(C267910AVe.LJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPkSubTabKeyFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPkSubTabKey.Companion.getClass();
        dataNode.initWith(reader, C267910AVe.LJI);
    }
}
