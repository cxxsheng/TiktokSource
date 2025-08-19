package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268100AVx;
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
public class ITopTipFlexImpl extends FlexModelBase<ITopTip> implements ITopTip, C07WH {
    public final String schemeUrl;
    public final String topContent;
    public final IImageModel topImg;
    public NullableCachedModelProperty<IImageModel> topImgDelegate;
    public final int topTipType;

    @Override // com.bytedance.android.livesdk.link.model.ITopTip
    public IImageModel getTopImg() {
        return this.topImgDelegate.getValue();
    }

    public ITopTipFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITopTip.class));
        ITopTip.Companion.getClass();
        this.topImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C268100AVx.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ITopTip
    public String getSchemeUrl() {
        FlexDataNode dataNode = getDataNode();
        ITopTip.Companion.getClass();
        return (String) dataNode.get(C268100AVx.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ITopTip
    public String getTopContent() {
        FlexDataNode dataNode = getDataNode();
        ITopTip.Companion.getClass();
        return (String) dataNode.get(C268100AVx.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ITopTip
    public int getTopTipType() {
        FlexDataNode dataNode = getDataNode();
        ITopTip.Companion.getClass();
        return ((Integer) dataNode.get(C268100AVx.LIZLLL, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITopTipFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ITopTip.Companion.getClass();
        this.topImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C268100AVx.LIZJ, null);
        getDataNode().initWith(reader, C268100AVx.LJFF);
    }
}
