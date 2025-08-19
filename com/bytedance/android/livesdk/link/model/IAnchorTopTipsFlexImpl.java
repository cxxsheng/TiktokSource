package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267800AUt;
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
public class IAnchorTopTipsFlexImpl extends FlexModelBase<IAnchorTopTips> implements IAnchorTopTips, C07WH {
    public final String schemeUrl;
    public final String topContent;
    public final IImageModel topImg;
    public NullableCachedModelProperty<IImageModel> topImgDelegate;
    public final int topTipsType;

    @Override // com.bytedance.android.livesdk.link.model.IAnchorTopTips
    public IImageModel getTopImg() {
        return this.topImgDelegate.getValue();
    }

    public IAnchorTopTipsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorTopTips.class));
        IAnchorTopTips.Companion.getClass();
        this.topImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C267800AUt.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorTopTips
    public String getSchemeUrl() {
        FlexDataNode dataNode = getDataNode();
        IAnchorTopTips.Companion.getClass();
        return (String) dataNode.get(C267800AUt.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorTopTips
    public String getTopContent() {
        FlexDataNode dataNode = getDataNode();
        IAnchorTopTips.Companion.getClass();
        return (String) dataNode.get(C267800AUt.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorTopTips
    public int getTopTipsType() {
        FlexDataNode dataNode = getDataNode();
        IAnchorTopTips.Companion.getClass();
        return ((Integer) dataNode.get(C267800AUt.LIZLLL, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorTopTipsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAnchorTopTips.Companion.getClass();
        this.topImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C267800AUt.LIZJ, null);
        getDataNode().initWith(reader, C267800AUt.LJFF);
    }
}
