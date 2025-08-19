package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0A8X;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicUIConfigFlexImpl extends FlexModelBase<ILinkmicUIConfig> implements ILinkmicUIConfig, C07WH {
    public final IImageModel roomBgBottomImage;
    public NullableCachedModelProperty<IImageModel> roomBgBottomImageDelegate;
    public final IImageModel roomBgFullImage;
    public NullableCachedModelProperty<IImageModel> roomBgFullImageDelegate;
    public final IImageModel roomBgTopImage;
    public NullableCachedModelProperty<IImageModel> roomBgTopImageDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkmicUIConfig
    public IImageModel getRoomBgBottomImage() {
        return this.roomBgBottomImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkmicUIConfig
    public IImageModel getRoomBgFullImage() {
        return this.roomBgFullImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkmicUIConfig
    public IImageModel getRoomBgTopImage() {
        return this.roomBgTopImageDelegate.getValue();
    }

    public ILinkmicUIConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicUIConfig.class));
        ILinkmicUIConfig.Companion.getClass();
        this.roomBgFullImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A8X.LIZIZ, null);
        this.roomBgTopImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A8X.LIZJ, null);
        this.roomBgBottomImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A8X.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicUIConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkmicUIConfig.Companion.getClass();
        this.roomBgFullImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A8X.LIZIZ, null);
        this.roomBgTopImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A8X.LIZJ, null);
        this.roomBgBottomImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A8X.LIZLLL, null);
        getDataNode().initWith(reader, C0A8X.LJ);
    }
}
