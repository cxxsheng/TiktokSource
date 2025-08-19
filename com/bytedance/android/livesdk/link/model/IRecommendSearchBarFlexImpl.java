package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268110AVy;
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
public class IRecommendSearchBarFlexImpl extends FlexModelBase<IRecommendSearchBar> implements IRecommendSearchBar, C07WH {
    public final IImageModel backgroundImage;
    public NullableCachedModelProperty<IImageModel> backgroundImageDelegate;
    public final String content;
    public final String tabName;

    @Override // com.bytedance.android.livesdk.link.model.IRecommendSearchBar
    public IImageModel getBackgroundImage() {
        return this.backgroundImageDelegate.getValue();
    }

    public IRecommendSearchBarFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRecommendSearchBar.class));
        IRecommendSearchBar.Companion.getClass();
        this.backgroundImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C268110AVy.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendSearchBar
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        IRecommendSearchBar.Companion.getClass();
        return (String) dataNode.get(C268110AVy.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendSearchBar
    public String getTabName() {
        FlexDataNode dataNode = getDataNode();
        IRecommendSearchBar.Companion.getClass();
        return (String) dataNode.get(C268110AVy.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRecommendSearchBarFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRecommendSearchBar.Companion.getClass();
        this.backgroundImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C268110AVy.LIZJ, null);
        getDataNode().initWith(reader, C268110AVy.LJ);
    }
}
