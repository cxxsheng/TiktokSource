package com.bytedance.android.live.profit.format.voicechat.model;

import X.C07WH;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatCloseData;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IVoiceChatCloseDataFlexImpl extends FlexModelBase<IVoiceChatCloseData> implements IVoiceChatCloseData, C07WH {
    public final IVoiceChatStartButton startButton;
    public CachedModelProperty<IVoiceChatStartButton> startButtonDelegate;

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatCloseData
    public IVoiceChatStartButton getStartButton() {
        return this.startButtonDelegate.getValue();
    }

    public IVoiceChatCloseDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IVoiceChatCloseData.class));
        IVoiceChatCloseData.Companion.getClass();
        this.startButtonDelegate = new CachedModelProperty<>(getDataNode(), IVoiceChatCloseData.Companion.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IVoiceChatCloseDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IVoiceChatCloseData.Companion.getClass();
        this.startButtonDelegate = new CachedModelProperty<>(getDataNode(), IVoiceChatCloseData.Companion.LIZIZ, null);
        getDataNode().initWith(reader, IVoiceChatCloseData.Companion.LIZJ);
    }
}
