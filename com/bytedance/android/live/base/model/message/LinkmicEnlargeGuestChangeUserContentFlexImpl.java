package com.bytedance.android.live.base.model.message;

import X.C07WH;
import com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestChangeUserContent;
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
public class LinkmicEnlargeGuestChangeUserContentFlexImpl extends FlexModelBase<LinkmicEnlargeGuestChangeUserContent> implements LinkmicEnlargeGuestChangeUserContent, C07WH {
    public final String _enlargedOpenId;
    public final long _enlargedUserId;
    public EnlargeGuestInfo enlargeGuestInfo;
    public NullableCachedModelProperty<EnlargeGuestInfo> enlargeGuestInfoDelegate;

    @Override // com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestChangeUserContent
    public EnlargeGuestInfo getEnlargeGuestInfo() {
        return this.enlargeGuestInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestChangeUserContent
    public void setEnlargeGuestInfo(EnlargeGuestInfo enlargeGuestInfo) {
        this.enlargeGuestInfoDelegate.setValue(enlargeGuestInfo);
    }

    public LinkmicEnlargeGuestChangeUserContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkmicEnlargeGuestChangeUserContent.class));
        LinkmicEnlargeGuestChangeUserContent.Companion.getClass();
        this.enlargeGuestInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkmicEnlargeGuestChangeUserContent.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestChangeUserContent
    public String get_enlargedOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkmicEnlargeGuestChangeUserContent.Companion.getClass();
        return (String) dataNode.get(LinkmicEnlargeGuestChangeUserContent.Companion.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestChangeUserContent
    public long get_enlargedUserId() {
        FlexDataNode dataNode = getDataNode();
        LinkmicEnlargeGuestChangeUserContent.Companion.getClass();
        return ((Long) dataNode.get(LinkmicEnlargeGuestChangeUserContent.Companion.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicEnlargeGuestChangeUserContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        LinkmicEnlargeGuestChangeUserContent.Companion.getClass();
        this.enlargeGuestInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), LinkmicEnlargeGuestChangeUserContent.Companion.LIZIZ, null);
        getDataNode().initWith(reader, LinkmicEnlargeGuestChangeUserContent.Companion.LJ);
    }
}
