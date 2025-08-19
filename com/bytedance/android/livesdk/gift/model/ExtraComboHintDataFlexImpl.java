package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C264800AJf;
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
public class ExtraComboHintDataFlexImpl extends FlexModelBase<ExtraComboHintData> implements ExtraComboHintData, C07WH {
    public final int comboHintType;
    public final long count;
    public final IImageModel hintImg;
    public NullableCachedModelProperty<IImageModel> hintImgDelegate;
    public final String name;

    @Override // com.bytedance.android.livesdk.gift.model.ExtraComboHintData
    public IImageModel getHintImg() {
        return this.hintImgDelegate.getValue();
    }

    public ExtraComboHintDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ExtraComboHintData.class));
        ExtraComboHintData.Companion.getClass();
        this.hintImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C264800AJf.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.ExtraComboHintData
    public int getComboHintType() {
        FlexDataNode dataNode = getDataNode();
        ExtraComboHintData.Companion.getClass();
        return ((Integer) dataNode.get(C264800AJf.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ExtraComboHintData
    public long getCount() {
        FlexDataNode dataNode = getDataNode();
        ExtraComboHintData.Companion.getClass();
        return ((Long) dataNode.get(C264800AJf.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.ExtraComboHintData
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        ExtraComboHintData.Companion.getClass();
        return (String) dataNode.get(C264800AJf.LJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtraComboHintDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ExtraComboHintData.Companion.getClass();
        this.hintImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C264800AJf.LIZJ, null);
        getDataNode().initWith(reader, C264800AJf.LJFF);
    }
}
