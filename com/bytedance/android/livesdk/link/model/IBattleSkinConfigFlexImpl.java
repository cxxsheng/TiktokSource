package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWV;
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
public class IBattleSkinConfigFlexImpl extends FlexModelBase<IBattleSkinConfig> implements IBattleSkinConfig, C07WH {
    public final String drawAnimationUrl;
    public Long enterShowTimeMs;
    public Long enterUserInfoPosition;
    public final boolean isShowEnterUserInfo;
    public final String loseAnimationUrl;
    public final IImageModel roomBgBottomImage;
    public NullableCachedModelProperty<IImageModel> roomBgBottomImageDelegate;
    public final IImageModel roomBgTopImage;
    public NullableCachedModelProperty<IImageModel> roomBgTopImageDelegate;
    public final String startAnimationUrl;
    public final String winAnimationUrl;

    @Override // com.bytedance.android.livesdk.link.model.IBattleSkinConfig
    public IImageModel getRoomBgBottomImage() {
        return this.roomBgBottomImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSkinConfig
    public IImageModel getRoomBgTopImage() {
        return this.roomBgTopImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSkinConfig
    public String getDrawAnimationUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleSkinConfig.Companion.getClass();
        return (String) dataNode.get(C0AWV.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSkinConfig
    public Long getEnterShowTimeMs() {
        FlexDataNode dataNode = getDataNode();
        IBattleSkinConfig.Companion.getClass();
        return (Long) dataNode.get(C0AWV.LJIIIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSkinConfig
    public Long getEnterUserInfoPosition() {
        FlexDataNode dataNode = getDataNode();
        IBattleSkinConfig.Companion.getClass();
        return (Long) dataNode.get(C0AWV.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSkinConfig
    public String getLoseAnimationUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleSkinConfig.Companion.getClass();
        return (String) dataNode.get(C0AWV.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSkinConfig
    public String getStartAnimationUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleSkinConfig.Companion.getClass();
        return (String) dataNode.get(C0AWV.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSkinConfig
    public String getWinAnimationUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleSkinConfig.Companion.getClass();
        return (String) dataNode.get(C0AWV.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSkinConfig
    public boolean isShowEnterUserInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleSkinConfig.Companion.getClass();
        return ((Boolean) dataNode.get(C0AWV.LJFF, Boolean.FALSE)).booleanValue();
    }

    public IBattleSkinConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleSkinConfig.class));
        IBattleSkinConfig.Companion.getClass();
        this.roomBgTopImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWV.LJI, null);
        this.roomBgBottomImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWV.LJII, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSkinConfig
    public void setEnterShowTimeMs(Long l) {
        FlexDataNode dataNode = getDataNode();
        IBattleSkinConfig.Companion.getClass();
        dataNode.set(C0AWV.LJIIIZ, l);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSkinConfig
    public void setEnterUserInfoPosition(Long l) {
        FlexDataNode dataNode = getDataNode();
        IBattleSkinConfig.Companion.getClass();
        dataNode.set(C0AWV.LJIIIIZZ, l);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleSkinConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleSkinConfig.Companion.getClass();
        this.roomBgTopImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWV.LJI, null);
        this.roomBgBottomImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWV.LJII, null);
        getDataNode().initWith(reader, C0AWV.LJIIJ);
    }
}
