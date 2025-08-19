package com.bytedance.android.live.base.model.message;

import X.C07WH;
import X.C2446509bY;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LinkmicEnlargeGuestTurnOffContentFlexImpl extends FlexModelBase<LinkmicEnlargeGuestTurnOffContent> implements LinkmicEnlargeGuestTurnOffContent, C07WH {
    public final int source;

    public LinkmicEnlargeGuestTurnOffContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkmicEnlargeGuestTurnOffContent.class));
    }

    @Override // com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestTurnOffContent
    public int getSource() {
        FlexDataNode dataNode = getDataNode();
        LinkmicEnlargeGuestTurnOffContent.Companion.getClass();
        return ((Integer) dataNode.get(C2446509bY.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicEnlargeGuestTurnOffContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        LinkmicEnlargeGuestTurnOffContent.Companion.getClass();
        dataNode.initWith(reader, C2446509bY.LIZJ);
    }
}
