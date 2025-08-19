package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C0AXS;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class InteractEmojiAnim extends C0AXS implements FlexModel.Delegated<IInteractEmojiAnim>, IInteractEmojiAnim {

    @SerializedName("interact_emoji")
    public IImageModel dynamicImage;

    @SerializedName("own_emoji")
    public IImageModel extraDynamicImage;
    public transient FlexModelDelegate<IInteractEmojiAnim> modelDefaultDelegate = new FlexModelDelegate<>(IInteractEmojiAnim.class, this);

    @IgnoreProtoFieldCheck
    @SerializedName("interact_emojis")
    public List<IImageModel> resources;

    @Override // X.C0AXS, com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public IImageModel dynamicImage() {
        return this.dynamicImage;
    }

    @Override // X.C0AXS, com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public IImageModel extraDynamicImage() {
        return this.extraDynamicImage;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IInteractEmojiAnim> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public long getDuration() {
        return this.duration;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public IImageModel getDynamicImage() {
        return this.dynamicImage;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public long getExtraDuration() {
        return this.extraDuration;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public IImageModel getExtraDynamicImage() {
        return this.extraDynamicImage;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public int getLevel() {
        return this.level;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public long getOffset() {
        return this.offset;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public int getOffsetStart() {
        return this.offsetStart;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public boolean getReshape() {
        return this.reshape;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public Long getReshapeStart() {
        return this.reshapeStart;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public List<IImageModel> getResources() {
        return this.resources;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public long getSizeScale() {
        return this.sizeScale;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public String getSoundUrl() {
        return this.soundUrl;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public long getStart() {
        return this.start;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public int getTimeOffset() {
        return this.timeOffset;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public int getType() {
        return this.type;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public int getX() {
        return this.x;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public int getY() {
        return this.y;
    }

    public boolean isReshape() {
        return this.reshape;
    }

    @Override // X.C0AXS, com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public List<? extends IImageModel> resources() {
        return this.resources;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setDuration(long j) {
        this.duration = j;
    }

    public void setDynamicImage(IImageModel iImageModel) {
        this.dynamicImage = iImageModel;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setExtraDuration(long j) {
        this.extraDuration = j;
    }

    public void setExtraDynamicImage(IImageModel iImageModel) {
        this.extraDynamicImage = iImageModel;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setLevel(int i) {
        this.level = i;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setOffset(long j) {
        this.offset = j;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setOffsetStart(int i) {
        this.offsetStart = i;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setReshape(boolean z) {
        this.reshape = z;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setReshapeStart(Long l) {
        this.reshapeStart = l;
    }

    public void setResources(List<IImageModel> list) {
        this.resources = list;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setSizeScale(long j) {
        this.sizeScale = j;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setSoundUrl(String str) {
        this.soundUrl = str;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setStart(long j) {
        this.start = j;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setTimeOffset(int i) {
        this.timeOffset = i;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setType(int i) {
        this.type = i;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setX(int i) {
        this.x = i;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim
    public void setY(int i) {
        this.y = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IInteractEmojiAnim>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IInteractEmojiAnim>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
