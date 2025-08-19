package com.bytedance.android.live.profit.format.voicechat.model;

import X.C07WH;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IVoiceChatBootConfigFlexImpl extends FlexModelBase<IVoiceChatBootConfig> implements IVoiceChatBootConfig, C07WH {
    public final String authorAvatarUrl;
    public final String authorName;
    public final long effectId;
    public final long giftDiamond;
    public final long giftId;
    public final IVoiceChatStartButton startButton;
    public CachedModelProperty<IVoiceChatStartButton> startButtonDelegate;

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig
    public IVoiceChatStartButton getStartButton() {
        return this.startButtonDelegate.getValue();
    }

    public IVoiceChatBootConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IVoiceChatBootConfig.class));
        IVoiceChatBootConfig.Companion.getClass();
        this.startButtonDelegate = new CachedModelProperty<>(getDataNode(), IVoiceChatBootConfig.Companion.LJFF, null);
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig
    public String getAuthorAvatarUrl() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatBootConfig.Companion.getClass();
        return (String) dataNode.get(IVoiceChatBootConfig.Companion.LJ, "");
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig
    public String getAuthorName() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatBootConfig.Companion.getClass();
        return (String) dataNode.get(IVoiceChatBootConfig.Companion.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig
    public long getEffectId() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatBootConfig.Companion.getClass();
        return ((Long) dataNode.get(IVoiceChatBootConfig.Companion.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig
    public long getGiftDiamond() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatBootConfig.Companion.getClass();
        return ((Long) dataNode.get(IVoiceChatBootConfig.Companion.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatBootConfig.Companion.getClass();
        return ((Long) dataNode.get(IVoiceChatBootConfig.Companion.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IVoiceChatBootConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IVoiceChatBootConfig.Companion.getClass();
        this.startButtonDelegate = new CachedModelProperty<>(getDataNode(), IVoiceChatBootConfig.Companion.LJFF, null);
        getDataNode().initWith(reader, IVoiceChatBootConfig.Companion.LJII);
    }
}
