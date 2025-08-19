package com.bytedance.android.live.profit.privilege.model.danmu;

import X.C07WH;
import X.C1635970sZ6;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class ITabItemFlexImpl extends FlexModelBase<ITabItem> implements ITabItem, C07WH {
    public String commentToast;
    public final long diamondCount;
    public final IImageModel entranceImg;
    public NullableCachedModelProperty<IImageModel> entranceImgDelegate;
    public final IImageModel img;
    public NullableCachedModelProperty<IImageModel> imgDelegate;
    public final IImageModel imgV2;
    public NullableCachedModelProperty<IImageModel> imgV2Delegate;
    public final IImageModel landscapeImg;
    public NullableCachedModelProperty<IImageModel> landscapeImgDelegate;
    public final IImageModel landscapeImgV2;
    public NullableCachedModelProperty<IImageModel> landscapeImgV2Delegate;
    public int status;
    public int style;
    public final String toast;

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public IImageModel getEntranceImg() {
        return this.entranceImgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public IImageModel getImg() {
        return this.imgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public IImageModel getImgV2() {
        return this.imgV2Delegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public IImageModel getLandscapeImg() {
        return this.landscapeImgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public IImageModel getLandscapeImgV2() {
        return this.landscapeImgV2Delegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public String getCommentToast() {
        FlexDataNode dataNode = getDataNode();
        ITabItem.Companion.getClass();
        return (String) dataNode.get(C1635970sZ6.LJII, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public long getDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        ITabItem.Companion.getClass();
        return ((Long) dataNode.get(C1635970sZ6.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public int getStatus() {
        FlexDataNode dataNode = getDataNode();
        ITabItem.Companion.getClass();
        return ((Integer) dataNode.get(C1635970sZ6.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public int getStyle() {
        FlexDataNode dataNode = getDataNode();
        ITabItem.Companion.getClass();
        return ((Integer) dataNode.get(C1635970sZ6.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        ITabItem.Companion.getClass();
        return (String) dataNode.get(C1635970sZ6.LJI, null);
    }

    public ITabItemFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITabItem.class));
        ITabItem.Companion.getClass();
        this.imgDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635970sZ6.LJ, null);
        this.landscapeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635970sZ6.LJFF, null);
        this.entranceImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635970sZ6.LJIIIIZZ, null);
        this.imgV2Delegate = new NullableCachedModelProperty<>(getDataNode(), C1635970sZ6.LJIIIZ, null);
        this.landscapeImgV2Delegate = new NullableCachedModelProperty<>(getDataNode(), C1635970sZ6.LJIIJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public void setCommentToast(String str) {
        FlexDataNode dataNode = getDataNode();
        ITabItem.Companion.getClass();
        dataNode.set(C1635970sZ6.LJII, str);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public void setStatus(int i) {
        FlexDataNode dataNode = getDataNode();
        ITabItem.Companion.getClass();
        dataNode.set(C1635970sZ6.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ITabItem
    public void setStyle(int i) {
        FlexDataNode dataNode = getDataNode();
        ITabItem.Companion.getClass();
        dataNode.set(C1635970sZ6.LIZJ, Integer.valueOf(i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITabItemFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ITabItem.Companion.getClass();
        this.imgDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635970sZ6.LJ, null);
        this.landscapeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635970sZ6.LJFF, null);
        this.entranceImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635970sZ6.LJIIIIZZ, null);
        this.imgV2Delegate = new NullableCachedModelProperty<>(getDataNode(), C1635970sZ6.LJIIIZ, null);
        this.landscapeImgV2Delegate = new NullableCachedModelProperty<>(getDataNode(), C1635970sZ6.LJIIJ, null);
        getDataNode().initWith(reader, C1635970sZ6.LJIIJJI);
    }
}
