package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AKI;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class DIYGiftToolbarInfoFlexImpl extends FlexModelBase<DIYGiftToolbarInfo> implements DIYGiftToolbarInfo, C07WH {
    public final DIYPageEnterButton button;
    public NullableCachedModelProperty<DIYPageEnterButton> buttonDelegate;
    public final List<DIYGiftCardInfo> cards;
    public long configId;
    public final IImageModel defaultGiftDescribeImg;
    public NullableCachedModelProperty<IImageModel> defaultGiftDescribeImgDelegate;
    public final List<DIYGiftCardInfo> forceIndexCards;
    public final String giftShowName;
    public final int maxLocalCardNumber;
    public final int maxTotalCardNumber;

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo
    public DIYPageEnterButton getButton() {
        return this.buttonDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo
    public IImageModel getDefaultGiftDescribeImg() {
        return this.defaultGiftDescribeImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo
    public List<DIYGiftCardInfo> getCards() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        DIYGiftToolbarInfo.Companion.getClass();
        return (List) dataNode.get(C0AKI.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo
    public long getConfigId() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftToolbarInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AKI.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo
    public List<DIYGiftCardInfo> getForceIndexCards() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        DIYGiftToolbarInfo.Companion.getClass();
        return (List) dataNode.get(C0AKI.LJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo
    public String getGiftShowName() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftToolbarInfo.Companion.getClass();
        return (String) dataNode.get(C0AKI.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo
    public int getMaxLocalCardNumber() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftToolbarInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AKI.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo
    public int getMaxTotalCardNumber() {
        FlexDataNode dataNode = getDataNode();
        DIYGiftToolbarInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AKI.LJFF, 0)).intValue();
    }

    public DIYGiftToolbarInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DIYGiftToolbarInfo.class));
        DIYGiftToolbarInfo.Companion.getClass();
        this.buttonDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKI.LIZIZ, null);
        this.defaultGiftDescribeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKI.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo
    public void setConfigId(long j) {
        FlexDataNode dataNode = getDataNode();
        DIYGiftToolbarInfo.Companion.getClass();
        dataNode.set(C0AKI.LJII, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DIYGiftToolbarInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        DIYGiftToolbarInfo.Companion.getClass();
        this.buttonDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKI.LIZIZ, null);
        this.defaultGiftDescribeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKI.LIZJ, null);
        getDataNode().initWith(reader, C0AKI.LJIIIZ);
    }
}
