package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AX6;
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
public class IBattleTitleConfigFlexImpl extends FlexModelBase<IBattleTitleConfig> implements IBattleTitleConfig, C07WH {
    public final String content;
    public final IImageModel iconBackImg;
    public NullableCachedModelProperty<IImageModel> iconBackImgDelegate;
    public final IImageModel newIcon;
    public NullableCachedModelProperty<IImageModel> newIconDelegate;
    public final IImageModel preIcon;
    public NullableCachedModelProperty<IImageModel> preIconDelegate;
    public final String scheme;
    public final String schemeHotsoon;
    public final String schemeSaas;

    @Override // com.bytedance.android.livesdk.link.model.IBattleTitleConfig
    public IImageModel getIconBackImg() {
        return this.iconBackImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleTitleConfig
    public IImageModel getNewIcon() {
        return this.newIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleTitleConfig
    public IImageModel getPreIcon() {
        return this.preIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleTitleConfig
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        IBattleTitleConfig.Companion.getClass();
        return (String) dataNode.get(C0AX6.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleTitleConfig
    public String getScheme() {
        FlexDataNode dataNode = getDataNode();
        IBattleTitleConfig.Companion.getClass();
        return (String) dataNode.get(C0AX6.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleTitleConfig
    public String getSchemeHotsoon() {
        FlexDataNode dataNode = getDataNode();
        IBattleTitleConfig.Companion.getClass();
        return (String) dataNode.get(C0AX6.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleTitleConfig
    public String getSchemeSaas() {
        FlexDataNode dataNode = getDataNode();
        IBattleTitleConfig.Companion.getClass();
        return (String) dataNode.get(C0AX6.LJFF, "");
    }

    public IBattleTitleConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleTitleConfig.class));
        IBattleTitleConfig.Companion.getClass();
        this.newIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX6.LIZIZ, null);
        this.preIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX6.LJI, null);
        this.iconBackImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX6.LJII, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleTitleConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleTitleConfig.Companion.getClass();
        this.newIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX6.LIZIZ, null);
        this.preIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX6.LJI, null);
        this.iconBackImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AX6.LJII, null);
        getDataNode().initWith(reader, C0AX6.LJIIIIZZ);
    }
}
