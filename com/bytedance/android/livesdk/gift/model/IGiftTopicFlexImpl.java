package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C266100AOf;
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
public class IGiftTopicFlexImpl extends FlexModelBase<IGiftTopic> implements IGiftTopic, C07WH {
    public final long id;
    public final String name;
    public final IImageModel nameImage;
    public NullableCachedModelProperty<IImageModel> nameImageDelegate;
    public final PageInfo pageInfo;
    public NullableCachedModelProperty<PageInfo> pageInfoDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTopic
    public IImageModel getNameImage() {
        return this.nameImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTopic
    public PageInfo getPageInfo() {
        return this.pageInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTopic
    public long getId() {
        FlexDataNode dataNode = getDataNode();
        IGiftTopic.Companion.getClass();
        return ((Long) dataNode.get(C266100AOf.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTopic
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IGiftTopic.Companion.getClass();
        return (String) dataNode.get(C266100AOf.LIZJ, "");
    }

    public IGiftTopicFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftTopic.class));
        IGiftTopic.Companion.getClass();
        this.nameImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C266100AOf.LIZLLL, null);
        this.pageInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C266100AOf.LJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftTopicFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftTopic.Companion.getClass();
        this.nameImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C266100AOf.LIZLLL, null);
        this.pageInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C266100AOf.LJ, null);
        getDataNode().initWith(reader, C266100AOf.LJFF);
    }
}
