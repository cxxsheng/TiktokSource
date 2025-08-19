package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0A7K;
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
public class ILeadInfoFlexImpl extends FlexModelBase<ILeadInfo> implements ILeadInfo, C07WH {
    public final int bubblePanel;
    public final String bubbleText;
    public final IImageModel leadImage;
    public NullableCachedModelProperty<IImageModel> leadImageDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILeadInfo
    public IImageModel getLeadImage() {
        return this.leadImageDelegate.getValue();
    }

    public ILeadInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILeadInfo.class));
        ILeadInfo.Companion.getClass();
        this.leadImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A7K.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILeadInfo
    public int getBubblePanel() {
        FlexDataNode dataNode = getDataNode();
        ILeadInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0A7K.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILeadInfo
    public String getBubbleText() {
        FlexDataNode dataNode = getDataNode();
        ILeadInfo.Companion.getClass();
        return (String) dataNode.get(C0A7K.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILeadInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILeadInfo.Companion.getClass();
        this.leadImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A7K.LIZIZ, null);
        getDataNode().initWith(reader, C0A7K.LJ);
    }
}
