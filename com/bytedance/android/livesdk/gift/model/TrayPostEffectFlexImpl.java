package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0ADQ;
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
/* loaded from: classes51.dex */
public class TrayPostEffectFlexImpl extends FlexModelBase<TrayPostEffect> implements TrayPostEffect, C07WH {
    public final Map<String, String> eventTrackingMap;
    public final long postDuration;
    public final IImageModel postEffectImg;
    public NullableCachedModelProperty<IImageModel> postEffectImgDelegate;
    public final int postEffectSource;
    public final IText postEffectSubtitle;
    public NullableCachedModelProperty<IText> postEffectSubtitleDelegate;
    public final String postSchema;

    @Override // com.bytedance.android.livesdk.gift.model.TrayPostEffect
    public IImageModel getPostEffectImg() {
        return this.postEffectImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPostEffect
    public IText getPostEffectSubtitle() {
        return this.postEffectSubtitleDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPostEffect
    public Map<String, String> getEventTrackingMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        TrayPostEffect.Companion.getClass();
        return (Map) dataNode.get(C0ADQ.LJFF, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPostEffect
    public long getPostDuration() {
        FlexDataNode dataNode = getDataNode();
        TrayPostEffect.Companion.getClass();
        return ((Long) dataNode.get(C0ADQ.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPostEffect
    public int getPostEffectSource() {
        FlexDataNode dataNode = getDataNode();
        TrayPostEffect.Companion.getClass();
        return ((Integer) dataNode.get(C0ADQ.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.TrayPostEffect
    public String getPostSchema() {
        FlexDataNode dataNode = getDataNode();
        TrayPostEffect.Companion.getClass();
        return (String) dataNode.get(C0ADQ.LIZJ, "");
    }

    public TrayPostEffectFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(TrayPostEffect.class));
        TrayPostEffect.Companion.getClass();
        this.postEffectImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ADQ.LIZIZ, null);
        this.postEffectSubtitleDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ADQ.LJI, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrayPostEffectFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        TrayPostEffect.Companion.getClass();
        this.postEffectImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ADQ.LIZIZ, null);
        this.postEffectSubtitleDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ADQ.LJI, null);
        getDataNode().initWith(reader, C0ADQ.LJII);
    }
}
