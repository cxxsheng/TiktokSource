package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267780AUr;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAutoMatchBannerFlexImpl extends FlexModelBase<IAutoMatchBanner> implements IAutoMatchBanner, C07WH {
    public final IText buttonText;
    public NullableCachedModelProperty<IText> buttonTextDelegate;
    public final IText mainText;
    public NullableCachedModelProperty<IText> mainTextDelegate;
    public final IText subText;
    public NullableCachedModelProperty<IText> subTextDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchBanner
    public IText getButtonText() {
        return this.buttonTextDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchBanner
    public IText getMainText() {
        return this.mainTextDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchBanner
    public IText getSubText() {
        return this.subTextDelegate.getValue();
    }

    public IAutoMatchBannerFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAutoMatchBanner.class));
        IAutoMatchBanner.Companion.getClass();
        this.mainTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C267780AUr.LIZIZ, null);
        this.subTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C267780AUr.LIZJ, null);
        this.buttonTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C267780AUr.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAutoMatchBannerFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAutoMatchBanner.Companion.getClass();
        this.mainTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C267780AUr.LIZIZ, null);
        this.subTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C267780AUr.LIZJ, null);
        this.buttonTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C267780AUr.LIZLLL, null);
        getDataNode().initWith(reader, C267780AUr.LJ);
    }
}
