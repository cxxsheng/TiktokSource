package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267690AUi;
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
public class IPkBarActionFlexImpl extends FlexModelBase<IPkBarAction> implements IPkBarAction, C07WH {
    public final String actionContent;
    public final IImageModel actionImg;
    public NullableCachedModelProperty<IImageModel> actionImgDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IPkBarAction
    public IImageModel getActionImg() {
        return this.actionImgDelegate.getValue();
    }

    public IPkBarActionFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPkBarAction.class));
        IPkBarAction.Companion.getClass();
        this.actionImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C267690AUi.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkBarAction
    public String getActionContent() {
        FlexDataNode dataNode = getDataNode();
        IPkBarAction.Companion.getClass();
        return (String) dataNode.get(C267690AUi.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPkBarActionFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPkBarAction.Companion.getClass();
        this.actionImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C267690AUi.LIZJ, null);
        getDataNode().initWith(reader, C267690AUi.LIZLLL);
    }
}
