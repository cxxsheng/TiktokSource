package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267590ATy;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerSwitchSceneContentFlexImpl extends FlexModelBase<ILinkerSwitchSceneContent> implements ILinkerSwitchSceneContent, C07WH {
    public final ISwitchSceneData switchSceneData;
    public NullableCachedModelProperty<ISwitchSceneData> switchSceneDataDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSwitchSceneContent
    public ISwitchSceneData getSwitchSceneData() {
        return this.switchSceneDataDelegate.getValue();
    }

    public ILinkerSwitchSceneContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerSwitchSceneContent.class));
        ILinkerSwitchSceneContent.Companion.getClass();
        this.switchSceneDataDelegate = new NullableCachedModelProperty<>(getDataNode(), C267590ATy.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerSwitchSceneContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkerSwitchSceneContent.Companion.getClass();
        this.switchSceneDataDelegate = new NullableCachedModelProperty<>(getDataNode(), C267590ATy.LIZIZ, null);
        getDataNode().initWith(reader, C267590ATy.LIZJ);
    }
}
