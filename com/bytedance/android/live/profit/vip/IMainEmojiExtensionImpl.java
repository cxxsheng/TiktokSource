package com.bytedance.android.live.profit.vip;

import X.C07WH;
import X.C0AY9;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainEmojiExtensionImpl extends ModelExtensionBase<IEmoji, IMainEmoji> implements IMainEmoji, C07WH {
    public final long canDelTime;
    public final String rejectReason;
    public final int status;
    public final long type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainEmojiExtensionImpl(IEmoji flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public final long getEmojiScaleType() {
        return getFlexInstance().getEmojiScaleType();
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public final long getId() {
        return getFlexInstance().getId();
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public final IImageModel getImg() {
        return getFlexInstance().getImg();
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public final IEmojiLabel getLabel() {
        return getFlexInstance().getLabel();
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public final boolean isLock() {
        return getFlexInstance().isLock();
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public final boolean isNew() {
        return getFlexInstance().isNew();
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public final void setLock(boolean z) {
        getFlexInstance().setLock(z);
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public final void setNew(boolean z) {
        getFlexInstance().setNew(z);
    }

    public IMainEmojiExtensionImpl() {
        this((IEmoji) ((FlexModel) C21248617yr.LIZLLL(IEmoji.class)));
    }

    @Override // com.bytedance.android.live.profit.vip.IMainEmoji
    public long getCanDelTime() {
        FlexDataNode dataNode = getDataNode();
        IMainEmoji.Companion.getClass();
        return ((Long) dataNode.get(C0AY9.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vip.IMainEmoji
    public String getRejectReason() {
        FlexDataNode dataNode = getDataNode();
        IMainEmoji.Companion.getClass();
        return (String) dataNode.get(C0AY9.LJ, "");
    }

    @Override // com.bytedance.android.live.profit.vip.IMainEmoji
    public int getStatus() {
        FlexDataNode dataNode = getDataNode();
        IMainEmoji.Companion.getClass();
        return ((Integer) dataNode.get(C0AY9.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.vip.IMainEmoji
    public long getType() {
        FlexDataNode dataNode = getDataNode();
        IMainEmoji.Companion.getClass();
        return ((Long) dataNode.get(C0AY9.LIZIZ, 0L)).longValue();
    }
}
