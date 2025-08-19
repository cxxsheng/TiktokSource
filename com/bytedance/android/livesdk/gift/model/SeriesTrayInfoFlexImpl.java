package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C1638010scO;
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
public class SeriesTrayInfoFlexImpl extends FlexModelBase<SeriesTrayInfo> implements SeriesTrayInfo, C07WH {
    public final long duration;
    public final IImageModel dynamicImage;
    public NullableCachedModelProperty<IImageModel> dynamicImageDelegate;
    public final IImageModel staticImage;
    public NullableCachedModelProperty<IImageModel> staticImageDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.SeriesTrayInfo
    public IImageModel getDynamicImage() {
        return this.dynamicImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SeriesTrayInfo
    public IImageModel getStaticImage() {
        return this.staticImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SeriesTrayInfo
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        SeriesTrayInfo.Companion.getClass();
        return ((Long) dataNode.get(C1638010scO.LIZIZ, 0L)).longValue();
    }

    public SeriesTrayInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(SeriesTrayInfo.class));
        SeriesTrayInfo.Companion.getClass();
        this.staticImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C1638010scO.LIZJ, null);
        this.dynamicImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C1638010scO.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeriesTrayInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        SeriesTrayInfo.Companion.getClass();
        this.staticImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C1638010scO.LIZJ, null);
        this.dynamicImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C1638010scO.LIZLLL, null);
        getDataNode().initWith(reader, C1638010scO.LJ);
    }
}
