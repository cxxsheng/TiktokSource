package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268340AWv;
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
public class IBattleRivalTagFlexImpl extends FlexModelBase<IBattleRivalTag> implements IBattleRivalTag, C07WH {
    public final IImageModel backgroundImage;
    public NullableCachedModelProperty<IImageModel> backgroundImageDelegate;
    public final String content;
    public final String fontColor;
    public final IImageModel iconImage;
    public NullableCachedModelProperty<IImageModel> iconImageDelegate;
    public final String tagDesc;
    public final int tagType;

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalTag
    public IImageModel getBackgroundImage() {
        return this.backgroundImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalTag
    public IImageModel getIconImage() {
        return this.iconImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalTag
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalTag.Companion.getClass();
        return (String) dataNode.get(C268340AWv.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalTag
    public String getFontColor() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalTag.Companion.getClass();
        return (String) dataNode.get(C268340AWv.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalTag
    public String getTagDesc() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalTag.Companion.getClass();
        return (String) dataNode.get(C268340AWv.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalTag
    public int getTagType() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalTag.Companion.getClass();
        return ((Integer) dataNode.get(C268340AWv.LJFF, 0)).intValue();
    }

    public IBattleRivalTagFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleRivalTag.class));
        IBattleRivalTag.Companion.getClass();
        this.backgroundImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C268340AWv.LIZIZ, null);
        this.iconImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C268340AWv.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleRivalTagFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleRivalTag.Companion.getClass();
        this.backgroundImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C268340AWv.LIZIZ, null);
        this.iconImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C268340AWv.LIZJ, null);
        getDataNode().initWith(reader, C268340AWv.LJII);
    }
}
