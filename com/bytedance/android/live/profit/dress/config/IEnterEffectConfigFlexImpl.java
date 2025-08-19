package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21233317wO;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IEnterEffectConfigFlexImpl extends FlexModelBase<IEnterEffectConfig> implements IEnterEffectConfig, C07WH {
    public final long alignment;
    public final long alignmentOffset;
    public final long animAssetId;
    public final IImageModel animatedBadge;
    public NullableCachedModelProperty<IImageModel> animatedBadgeDelegate;
    public final String avatarBorderDressId;
    public final long avatarPos;
    public final IImageModel badge;
    public NullableCachedModelProperty<IImageModel> badgeDelegate;
    public final long centerAnimAssetId;
    public final String dressId;
    public final IImageModel dynamicImage;
    public NullableCachedModelProperty<IImageModel> dynamicImageDelegate;
    public final Map<String, String> extra;
    public final boolean hasSweepLight;
    public final IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;
    public final long mp4AnimAssetId;
    public final IDressProfilePreviewConfig profilePreviewConfig;
    public NullableCachedModelProperty<IDressProfilePreviewConfig> profilePreviewConfigDelegate;
    public final int stayTime;
    public final IText template;
    public NullableCachedModelProperty<IText> templateDelegate;
    public final IText text;
    public NullableCachedModelProperty<IText> textDelegate;
    public final IImageModel textIcon;
    public NullableCachedModelProperty<IImageModel> textIconDelegate;
    public final IImageModel textIconOverlay;
    public NullableCachedModelProperty<IImageModel> textIconOverlayDelegate;
    public final long type;

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public IImageModel getAnimatedBadge() {
        return this.animatedBadgeDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public IImageModel getBadge() {
        return this.badgeDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public IImageModel getDynamicImage() {
        return this.dynamicImageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public IDressProfilePreviewConfig getProfilePreviewConfig() {
        return this.profilePreviewConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public IText getTemplate() {
        return this.templateDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public IText getText() {
        return this.textDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public IImageModel getTextIcon() {
        return this.textIconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public IImageModel getTextIconOverlay() {
        return this.textIconOverlayDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public long getAlignment() {
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return ((Long) dataNode.get(C21233317wO.LJIIZILJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public long getAlignmentOffset() {
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return ((Long) dataNode.get(C21233317wO.LJIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public long getAnimAssetId() {
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return ((Long) dataNode.get(C21233317wO.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public String getAvatarBorderDressId() {
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return (String) dataNode.get(C21233317wO.LJIJJLI, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public long getAvatarPos() {
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return ((Long) dataNode.get(C21233317wO.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public long getCenterAnimAssetId() {
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return ((Long) dataNode.get(C21233317wO.LJIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public String getDressId() {
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return (String) dataNode.get(C21233317wO.LJIILLIIL, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public Map<String, String> getExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return (Map) dataNode.get(C21233317wO.LJIILJJIL, linkedHashMap);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public boolean getHasSweepLight() {
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return ((Boolean) dataNode.get(C21233317wO.LJIIJJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public long getMp4AnimAssetId() {
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return ((Long) dataNode.get(C21233317wO.LJIILL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public int getStayTime() {
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return ((Integer) dataNode.get(C21233317wO.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IEnterEffectConfig
    public long getType() {
        FlexDataNode dataNode = getDataNode();
        IEnterEffectConfig.Companion.getClass();
        return ((Long) dataNode.get(C21233317wO.LIZIZ, 0L)).longValue();
    }

    public IEnterEffectConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IEnterEffectConfig.class));
        IEnterEffectConfig.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LIZJ, null);
        this.textDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJ, null);
        this.textIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJFF, null);
        this.badgeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIIIIZZ, null);
        this.textIconOverlayDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIIIZ, null);
        this.animatedBadgeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIIJ, null);
        this.dynamicImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIILIIL, null);
        this.templateDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIJI, null);
        this.profilePreviewConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIJJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IEnterEffectConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IEnterEffectConfig.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LIZJ, null);
        this.textDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJ, null);
        this.textIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJFF, null);
        this.badgeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIIIIZZ, null);
        this.textIconOverlayDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIIIZ, null);
        this.animatedBadgeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIIJ, null);
        this.dynamicImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIILIIL, null);
        this.templateDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIJI, null);
        this.profilePreviewConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21233317wO.LJIJJ, null);
        getDataNode().initWith(reader, C21233317wO.LJIL);
    }
}
