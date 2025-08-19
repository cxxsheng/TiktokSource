package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C264630AIo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class GameInviteInfoFlexImpl extends FlexModelBase<GameInviteInfo> implements GameInviteInfo, C07WH {
    public final int inviteSource;

    public GameInviteInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GameInviteInfo.class));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.GameInviteInfo
    public boolean isGameInvite() {
        if (getInviteSource() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.GameInviteInfo
    public int getInviteSource() {
        FlexDataNode dataNode = getDataNode();
        GameInviteInfo.Companion.getClass();
        return ((Integer) dataNode.get(C264630AIo.LIZIZ, 1)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameInviteInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        GameInviteInfo.Companion.getClass();
        dataNode.initWith(reader, C264630AIo.LIZJ);
    }
}
