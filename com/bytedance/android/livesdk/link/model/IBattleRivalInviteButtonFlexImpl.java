package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWP;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleRivalInviteButtonFlexImpl extends FlexModelBase<IBattleRivalInviteButton> implements IBattleRivalInviteButton, C07WH {
    public final String description;
    public final boolean forbidden;
    public final long type;

    public IBattleRivalInviteButtonFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleRivalInviteButton.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalInviteButton
    public String getDescription() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalInviteButton.Companion.getClass();
        return (String) dataNode.get(C0AWP.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalInviteButton
    public boolean getForbidden() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalInviteButton.Companion.getClass();
        return ((Boolean) dataNode.get(C0AWP.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalInviteButton
    public long getType() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalInviteButton.Companion.getClass();
        return ((Long) dataNode.get(C0AWP.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleRivalInviteButtonFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleRivalInviteButton.Companion.getClass();
        dataNode.initWith(reader, C0AWP.LJ);
    }
}
