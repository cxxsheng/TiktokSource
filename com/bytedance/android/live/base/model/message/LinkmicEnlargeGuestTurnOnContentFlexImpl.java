package com.bytedance.android.live.base.model.message;

import X.C07WH;
import com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestTurnOnContent;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LinkmicEnlargeGuestTurnOnContentFlexImpl extends FlexModelBase<LinkmicEnlargeGuestTurnOnContent> implements LinkmicEnlargeGuestTurnOnContent, C07WH {
    public final String _enlargedOpenId;
    public final long _enlargedUserId;
    public EnlargeGuestInfo enlargeGuestInfo;
    public NullableCachedModelProperty<EnlargeGuestInfo> enlargeGuestInfoDelegate;
    public final int source;

    @Override // com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestTurnOnContent
    public EnlargeGuestInfo getEnlargeGuestInfo() {
        return this.enlargeGuestInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestTurnOnContent
    public void setEnlargeGuestInfo(EnlargeGuestInfo enlargeGuestInfo) {
        this.enlargeGuestInfoDelegate.setValue(enlargeGuestInfo);
    }

    public LinkmicEnlargeGuestTurnOnContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkmicEnlargeGuestTurnOnContent.class));
        LinkmicEnlargeGuestTurnOnContent.Companion.getClass();
        this.enlargeGuestInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkmicEnlargeGuestTurnOnContent.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestTurnOnContent
    public int getSource() {
        FlexDataNode dataNode = getDataNode();
        LinkmicEnlargeGuestTurnOnContent.Companion.getClass();
        return ((Integer) dataNode.get(LinkmicEnlargeGuestTurnOnContent.Companion.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestTurnOnContent
    public String get_enlargedOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkmicEnlargeGuestTurnOnContent.Companion.getClass();
        return (String) dataNode.get(LinkmicEnlargeGuestTurnOnContent.Companion.LJ, "");
    }

    @Override // com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestTurnOnContent
    public long get_enlargedUserId() {
        FlexDataNode dataNode = getDataNode();
        LinkmicEnlargeGuestTurnOnContent.Companion.getClass();
        return ((Long) dataNode.get(LinkmicEnlargeGuestTurnOnContent.Companion.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicEnlargeGuestTurnOnContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        LinkmicEnlargeGuestTurnOnContent.Companion.getClass();
        this.enlargeGuestInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkmicEnlargeGuestTurnOnContent.Companion.LIZJ, null);
        getDataNode().initWith(reader, LinkmicEnlargeGuestTurnOnContent.Companion.LJFF);
    }
}
