package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AKU;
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
/* loaded from: classes51.dex */
public class IScrollPageNameInfoFlexImpl extends FlexModelBase<IScrollPageNameInfo> implements IScrollPageNameInfo, C07WH {
    public String name;
    public final IImageModel nameImage;
    public NullableCachedModelProperty<IImageModel> nameImageDelegate;
    public long relatedTopicId;

    @Override // com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo
    public IImageModel getNameImage() {
        return this.nameImageDelegate.getValue();
    }

    public IScrollPageNameInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IScrollPageNameInfo.class));
        IScrollPageNameInfo.Companion.getClass();
        this.nameImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKU.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IScrollPageNameInfo.Companion.getClass();
        return (String) dataNode.get(C0AKU.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo
    public long getRelatedTopicId() {
        FlexDataNode dataNode = getDataNode();
        IScrollPageNameInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AKU.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo
    public void setName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IScrollPageNameInfo.Companion.getClass();
        dataNode.set(C0AKU.LIZIZ, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo
    public void setRelatedTopicId(long j) {
        FlexDataNode dataNode = getDataNode();
        IScrollPageNameInfo.Companion.getClass();
        dataNode.set(C0AKU.LIZJ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IScrollPageNameInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IScrollPageNameInfo.Companion.getClass();
        this.nameImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKU.LIZLLL, null);
        getDataNode().initWith(reader, C0AKU.LJ);
    }
}
