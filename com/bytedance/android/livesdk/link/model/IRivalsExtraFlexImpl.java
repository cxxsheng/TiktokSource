package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268030AVq;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRivalsExtraFlexImpl extends FlexModelBase<IRivalsExtra> implements IRivalsExtra, C07WH {
    public final boolean isHitPunish;
    public final String punishTip;

    public IRivalsExtraFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalsExtra.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsExtra
    public String getPunishTip() {
        FlexDataNode dataNode = getDataNode();
        IRivalsExtra.Companion.getClass();
        return (String) dataNode.get(C268030AVq.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsExtra
    public boolean isHitPunish() {
        FlexDataNode dataNode = getDataNode();
        IRivalsExtra.Companion.getClass();
        return ((Boolean) dataNode.get(C268030AVq.LIZJ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalsExtraFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IRivalsExtra.Companion.getClass();
        dataNode.initWith(reader, C268030AVq.LIZLLL);
    }
}
