package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268170AWe;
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
public class ITitleAreaFlexImpl extends FlexModelBase<ITitleArea> implements ITitleArea, C07WH {
    public final IButtonArea button;
    public NullableCachedModelProperty<IButtonArea> buttonDelegate;
    public final ICountDown countDown;
    public NullableCachedModelProperty<ICountDown> countDownDelegate;
    public final String desc;
    public final String ruleUrl;
    public final String title;

    @Override // com.bytedance.android.livesdk.link.model.ITitleArea
    public IButtonArea getButton() {
        return this.buttonDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITitleArea
    public ICountDown getCountDown() {
        return this.countDownDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITitleArea
    public String getDesc() {
        FlexDataNode dataNode = getDataNode();
        ITitleArea.Companion.getClass();
        return (String) dataNode.get(C268170AWe.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ITitleArea
    public String getRuleUrl() {
        FlexDataNode dataNode = getDataNode();
        ITitleArea.Companion.getClass();
        return (String) dataNode.get(C268170AWe.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ITitleArea
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        ITitleArea.Companion.getClass();
        return (String) dataNode.get(C268170AWe.LIZIZ, null);
    }

    public ITitleAreaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITitleArea.class));
        ITitleArea.Companion.getClass();
        this.buttonDelegate = new NullableCachedModelProperty<>(getDataNode(), C268170AWe.LJ, null);
        this.countDownDelegate = new NullableCachedModelProperty<>(getDataNode(), C268170AWe.LJFF, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITitleAreaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ITitleArea.Companion.getClass();
        this.buttonDelegate = new NullableCachedModelProperty<>(getDataNode(), C268170AWe.LJ, null);
        this.countDownDelegate = new NullableCachedModelProperty<>(getDataNode(), C268170AWe.LJFF, null);
        getDataNode().initWith(reader, C268170AWe.LJI);
    }
}
