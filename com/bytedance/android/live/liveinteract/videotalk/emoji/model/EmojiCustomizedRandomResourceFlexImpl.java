package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C07WH;
import X.C0AK8;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class EmojiCustomizedRandomResourceFlexImpl extends FlexModelBase<EmojiCustomizedRandomResource> implements EmojiCustomizedRandomResource, C07WH {
    public long randomNum;
    public int status;
    public int type;

    public EmojiCustomizedRandomResourceFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(EmojiCustomizedRandomResource.class));
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource
    public boolean isRandomEmoji() {
        if (getType() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource
    public long getRandomNum() {
        FlexDataNode dataNode = getDataNode();
        EmojiCustomizedRandomResource.Companion.getClass();
        return ((Long) dataNode.get(C0AK8.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource
    public int getStatus() {
        FlexDataNode dataNode = getDataNode();
        EmojiCustomizedRandomResource.Companion.getClass();
        return ((Integer) dataNode.get(C0AK8.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        EmojiCustomizedRandomResource.Companion.getClass();
        return ((Integer) dataNode.get(C0AK8.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiCustomizedRandomResourceFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        EmojiCustomizedRandomResource.Companion.getClass();
        dataNode.initWith(reader, C0AK8.LJ);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource
    public void setRandomNum(long j) {
        FlexDataNode dataNode = getDataNode();
        EmojiCustomizedRandomResource.Companion.getClass();
        dataNode.set(C0AK8.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource
    public void setStatus(int i) {
        FlexDataNode dataNode = getDataNode();
        EmojiCustomizedRandomResource.Companion.getClass();
        dataNode.set(C0AK8.LIZJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource
    public void setType(int i) {
        FlexDataNode dataNode = getDataNode();
        EmojiCustomizedRandomResource.Companion.getClass();
        dataNode.set(C0AK8.LIZIZ, Integer.valueOf(i));
    }
}
