package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267860AUz;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleInviteResultFlexImpl extends FlexModelBase<IBattleInviteResult> implements IBattleInviteResult, C07WH {
    public final String eventTrackingInfo;
    public final String notInviteReason;
    public final String toast;

    public IBattleInviteResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleInviteResult.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleInviteResult
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleInviteResult.Companion.getClass();
        return (String) dataNode.get(C267860AUz.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleInviteResult
    public String getNotInviteReason() {
        FlexDataNode dataNode = getDataNode();
        IBattleInviteResult.Companion.getClass();
        return (String) dataNode.get(C267860AUz.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleInviteResult
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        IBattleInviteResult.Companion.getClass();
        return (String) dataNode.get(C267860AUz.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleInviteResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleInviteResult.Companion.getClass();
        dataNode.initWith(reader, C267860AUz.LJ);
    }
}
