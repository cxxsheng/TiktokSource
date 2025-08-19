package com.bytedance.android.live.base.model.data.activityemoji;

import X.C07WH;
import X.C2592909zA;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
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
public class IActivityEmojiFlexImpl extends FlexModelBase<IActivityEmoji> implements IActivityEmoji, C07WH {
    public C2592909zA __com_bytedance_android_live_base_model_data_activityemoji_IActivityEmojiGroupDelegate;
    public IImageModel emoji;
    public NullableCachedModelProperty<IImageModel> emojiDelegate;
    public long id;
    public String idStr;
    public String name;

    @Override // com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji
    public IImageModel getEmoji() {
        return this.emojiDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji
    public void setEmoji(IImageModel iImageModel) {
        this.emojiDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.base.model.data.activityemoji.IActivityEmojiGroupDelegate
    public final long getActivityEmojiGroupId() {
        return this.__com_bytedance_android_live_base_model_data_activityemoji_IActivityEmojiGroupDelegate.a;
    }

    @Override // com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji
    public long getId() {
        FlexDataNode dataNode = getDataNode();
        IActivityEmoji.Companion.getClass();
        return ((Long) dataNode.get(IActivityEmoji.Companion.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji
    public String getIdStr() {
        FlexDataNode dataNode = getDataNode();
        IActivityEmoji.Companion.getClass();
        return (String) dataNode.get(IActivityEmoji.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IActivityEmoji.Companion.getClass();
        return (String) dataNode.get(IActivityEmoji.Companion.LIZLLL, null);
    }

    public IActivityEmojiFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IActivityEmoji.class));
        this.__com_bytedance_android_live_base_model_data_activityemoji_IActivityEmojiGroupDelegate = new C2592909zA();
        IActivityEmoji.Companion.getClass();
        this.emojiDelegate = new NullableCachedModelProperty<>(getDataNode(), IActivityEmoji.Companion.LJ, null);
    }

    @Override // com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji
    public final void setActivityEmojiGroupId(long j) {
        this.__com_bytedance_android_live_base_model_data_activityemoji_IActivityEmojiGroupDelegate.a = j;
    }

    @Override // com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji
    public void setIdStr(String str) {
        FlexDataNode dataNode = getDataNode();
        IActivityEmoji.Companion.getClass();
        dataNode.set(IActivityEmoji.Companion.LIZJ, str);
    }

    @Override // com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji
    public void setName(String str) {
        FlexDataNode dataNode = getDataNode();
        IActivityEmoji.Companion.getClass();
        dataNode.set(IActivityEmoji.Companion.LIZLLL, str);
    }

    @Override // com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji
    public void setId(long j) {
        FlexDataNode dataNode = getDataNode();
        IActivityEmoji.Companion.getClass();
        dataNode.set(IActivityEmoji.Companion.LIZIZ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IActivityEmojiFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.__com_bytedance_android_live_base_model_data_activityemoji_IActivityEmojiGroupDelegate = new C2592909zA();
        IActivityEmoji.Companion.getClass();
        this.emojiDelegate = new NullableCachedModelProperty<>(getDataNode(), IActivityEmoji.Companion.LJ, null);
        getDataNode().initWith(reader, IActivityEmoji.Companion.LJFF);
    }
}
