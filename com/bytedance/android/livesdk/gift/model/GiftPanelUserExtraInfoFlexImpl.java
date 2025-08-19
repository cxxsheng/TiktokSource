package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C2510809lv;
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
public class GiftPanelUserExtraInfoFlexImpl extends FlexModelBase<GiftPanelUserExtraInfo> implements GiftPanelUserExtraInfo, C07WH {
    public final IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;
    public final String label;

    @Override // com.bytedance.android.livesdk.gift.model.GiftPanelUserExtraInfo
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    public GiftPanelUserExtraInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GiftPanelUserExtraInfo.class));
        GiftPanelUserExtraInfo.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C2510809lv.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftPanelUserExtraInfo
    public String getLabel() {
        FlexDataNode dataNode = getDataNode();
        GiftPanelUserExtraInfo.Companion.getClass();
        return (String) dataNode.get(C2510809lv.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftPanelUserExtraInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        GiftPanelUserExtraInfo.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C2510809lv.LIZJ, null);
        getDataNode().initWith(reader, C2510809lv.LIZLLL);
    }
}
