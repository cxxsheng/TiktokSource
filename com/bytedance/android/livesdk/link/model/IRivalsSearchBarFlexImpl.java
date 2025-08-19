package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267770AUq;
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
public class IRivalsSearchBarFlexImpl extends FlexModelBase<IRivalsSearchBar> implements IRivalsSearchBar, C07WH {
    public final IImageModel backgroundImage;
    public NullableCachedModelProperty<IImageModel> backgroundImageDelegate;
    public final String content;

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchBar
    public IImageModel getBackgroundImage() {
        return this.backgroundImageDelegate.getValue();
    }

    public IRivalsSearchBarFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalsSearchBar.class));
        IRivalsSearchBar.Companion.getClass();
        this.backgroundImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C267770AUq.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchBar
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchBar.Companion.getClass();
        return (String) dataNode.get(C267770AUq.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalsSearchBarFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRivalsSearchBar.Companion.getClass();
        this.backgroundImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C267770AUq.LIZIZ, null);
        getDataNode().initWith(reader, C267770AUq.LIZLLL);
    }
}
