package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268080AVv;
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
public class IPanelBannerFlexImpl extends FlexModelBase<IPanelBanner> implements IPanelBanner, C07WH {
    public final IImageModel bgImage;
    public NullableCachedModelProperty<IImageModel> bgImageDelegate;
    public final String schemeUrl;

    @Override // com.bytedance.android.livesdk.link.model.IPanelBanner
    public IImageModel getBgImage() {
        return this.bgImageDelegate.getValue();
    }

    public IPanelBannerFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPanelBanner.class));
        IPanelBanner.Companion.getClass();
        this.bgImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C268080AVv.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelBanner
    public String getSchemeUrl() {
        FlexDataNode dataNode = getDataNode();
        IPanelBanner.Companion.getClass();
        return (String) dataNode.get(C268080AVv.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPanelBannerFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPanelBanner.Companion.getClass();
        this.bgImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C268080AVv.LIZIZ, null);
        getDataNode().initWith(reader, C268080AVv.LIZLLL);
    }
}
