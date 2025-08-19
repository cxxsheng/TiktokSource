package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AOI;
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
public class TrayPreEffectFlexImpl extends FlexModelBase<TrayPreEffect> implements TrayPreEffect, C07WH {
    public String extra;
    public long preDuration;
    public IImageModel preEffectImg;
    public NullableCachedModelProperty<IImageModel> preEffectImgDelegate;
    public int preEffectSource;
    public String preSchema;
    public IImageModel trayRipple;
    public NullableCachedModelProperty<IImageModel> trayRippleDelegate;
    public long trayStartTime;

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public IImageModel getPreEffectImg() {
        return this.preEffectImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public IImageModel getTrayRipple() {
        return this.trayRippleDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public void setPreEffectImg(IImageModel iImageModel) {
        this.preEffectImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public void setTrayRipple(IImageModel iImageModel) {
        this.trayRippleDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public String getExtra() {
        FlexDataNode dataNode = getDataNode();
        TrayPreEffect.Companion.getClass();
        return (String) dataNode.get(C0AOI.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public long getPreDuration() {
        FlexDataNode dataNode = getDataNode();
        TrayPreEffect.Companion.getClass();
        return ((Long) dataNode.get(C0AOI.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public int getPreEffectSource() {
        FlexDataNode dataNode = getDataNode();
        TrayPreEffect.Companion.getClass();
        return ((Integer) dataNode.get(C0AOI.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public String getPreSchema() {
        FlexDataNode dataNode = getDataNode();
        TrayPreEffect.Companion.getClass();
        return (String) dataNode.get(C0AOI.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public long getTrayStartTime() {
        FlexDataNode dataNode = getDataNode();
        TrayPreEffect.Companion.getClass();
        return ((Long) dataNode.get(C0AOI.LIZJ, 0L)).longValue();
    }

    public TrayPreEffectFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(TrayPreEffect.class));
        TrayPreEffect.Companion.getClass();
        this.preEffectImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AOI.LIZIZ, null);
        this.trayRippleDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AOI.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public void setExtra(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        TrayPreEffect.Companion.getClass();
        dataNode.set(C0AOI.LJII, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public void setPreDuration(long j) {
        FlexDataNode dataNode = getDataNode();
        TrayPreEffect.Companion.getClass();
        dataNode.set(C0AOI.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public void setPreEffectSource(int i) {
        FlexDataNode dataNode = getDataNode();
        TrayPreEffect.Companion.getClass();
        dataNode.set(C0AOI.LJI, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public void setPreSchema(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        TrayPreEffect.Companion.getClass();
        dataNode.set(C0AOI.LJ, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPreEffect
    public void setTrayStartTime(long j) {
        FlexDataNode dataNode = getDataNode();
        TrayPreEffect.Companion.getClass();
        dataNode.set(C0AOI.LIZJ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrayPreEffectFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        TrayPreEffect.Companion.getClass();
        this.preEffectImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AOI.LIZIZ, null);
        this.trayRippleDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AOI.LIZLLL, null);
        getDataNode().initWith(reader, C0AOI.LJIIIIZZ);
    }
}
