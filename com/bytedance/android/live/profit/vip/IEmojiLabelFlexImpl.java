package com.bytedance.android.live.profit.vip;

import X.C07WH;
import X.C0AYB;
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
public class IEmojiLabelFlexImpl extends FlexModelBase<IEmojiLabel> implements IEmojiLabel, C07WH {
    public final IImageModel img;
    public NullableCachedModelProperty<IImageModel> imgDelegate;

    @Override // com.bytedance.android.live.profit.vip.IEmojiLabel
    public IImageModel getImg() {
        return this.imgDelegate.getValue();
    }

    public IEmojiLabelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IEmojiLabel.class));
        IEmojiLabel.Companion.getClass();
        this.imgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AYB.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IEmojiLabelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IEmojiLabel.Companion.getClass();
        this.imgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AYB.LIZIZ, null);
        getDataNode().initWith(reader, C0AYB.LIZJ);
    }
}
